package com.prog.clientes.rest;

import com.prog.clientes.clients.PrestamoRestClient;
import com.prog.clientes.dto.ClienteDTO;
import com.prog.clientes.repo.ClienteRepository;
import io.smallrye.mutiny.Multi;
import io.smallrye.stork.Stork;
import io.smallrye.stork.api.Service;
import io.smallrye.stork.api.ServiceInstance;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Path("/clientes")
@Consumes({MediaType.APPLICATION_JSON})
@Produces({MediaType.APPLICATION_JSON})
@Transactional
public class ClienteRest {
    @Inject
    ClienteRepository clienteRepository;

    @Inject
    ModelMapper mapper;

    @Inject
    @RestClient
    PrestamoRestClient prestamoRestClient;

    AtomicInteger index = new AtomicInteger(0);

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        return clienteRepository.findByIdOptional(id)
                .map(clienteDTO -> mapper.map(clienteDTO, ClienteDTO.class))
                .map(obj -> {
                    var prestamos = prestamoRestClient.findByClienteId(id);
                    obj.setPrestamos(prestamos);
                    return obj;
                })
                .map(obj -> Response.ok(obj))
                .orElse(Response.status(Response.Status.NOT_FOUND)).build();
    }

    @GET
    @Path("/")
    public List<ClienteDTO> findAll() {
        return clienteRepository.streamAll()
                .map(cliente -> {
                            ClienteDTO dto = new ClienteDTO();
                            mapper.map(cliente, dto);
                            return dto;
                        }
                ).toList();
    }

    @GET
    @Path("/test")
    public Response test() {
        Stork stork = Stork.getInstance();


        //--------------------- imprimir el contenido del registro:
        Map<String, Service> services = stork.getServices();

        services.entrySet().forEach(it -> {
            String key = it.getKey();
            Service service = it.getValue();
            System.out.println("--grupo: " + key);
            Multi<ServiceInstance> instances = service.getInstances()
                    .onItem()
                    .transformToMulti(items -> Multi.createFrom()
                            .iterable(items));

//            instances.subscribe().with(item -> {
//                System.out.println("   -> instancia: " + item.getHost() + ":" + item.getPort());
//            });

        });
        //--------------------- buscar un servico, seleccionar instancia, balancear:

        Service service = stork.getService("authors-api");
        List<ServiceInstance> instances = service.getInstances().await().indefinitely();

        int curlIndex = index.getAndIncrement() % instances.size();
        var instancia = instances.get(curlIndex);
        System.out.println("   -> instancia: " + instancia.getHost() + ":" + instancia.getPort());


        return Response.ok("ok").build();
    }

}
