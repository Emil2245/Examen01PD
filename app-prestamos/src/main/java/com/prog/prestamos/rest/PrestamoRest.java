package com.prog.prestamos.rest;

import com.prog.prestamos.db.Prestamo;
import com.prog.prestamos.dto.PagoDTO;
import com.prog.prestamos.dto.PrestamoDTO;
import com.prog.prestamos.repo.PagoRepo;
import com.prog.prestamos.repo.PrestamoRepo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.ConfigProvider;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;


@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/prestamos")
public class PrestamoRest {
    @Inject
    PrestamoRepo prestamoRepo;
    @Inject
    PagoRepo pagoRepo;

    @Inject
    @ConfigProperty(name = "quarkus.http.port")
    Integer httpPort;

    @GET
    public List<Prestamo> findAll() {
        return prestamoRepo.listAll();
    }

    @GET
    @Path("/find/{id}")
    public Response findByClienteId(@PathParam("id") Integer id) {

        List<PrestamoDTO> prestamos = prestamoRepo.findByClienteId(id)
                .stream()
                .map(prestamo -> {
                    PrestamoDTO dto = new PrestamoDTO();
                    dto.setId(prestamo.getId());
                    dto.setClienteId(prestamo.getClienteId());
                    dto.setMontoTotal(prestamo.getMontoTotal());
                    dto.setTasaInteres(prestamo.getTasaInteres());
                    var pagos = pagoRepo.findByPrestamoId(prestamo.getId()).stream().map(
                            pago -> {
                                var pagoDto = new PagoDTO();
                                pagoDto.setId(pago.getId());
                                pagoDto.setPrestamoId(pago.getPrestamoId());
                                pagoDto.setFechaPago(pago.getFechaPago());
                                pagoDto.setMontoPago(pago.getMontoPago());
                                return pagoDto;
                            }
                    ).toList(
                    );

                    dto.setPagos(pagos);
                    return dto;
                })
                .toList();

        if (prestamos.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(prestamos).build();
    }


//    @GET
//    @Path("/find/{isbn}")
//    public List<Author> findByBook(@PathParam("isbn") String isbn) {
//        return prestamoRepo.findByBook(isbn).stream()
//                .map(obj -> {
//                    var newName = String.format("%s - %s", obj.getName(), httpPort);
//                    obj.setName(newName);
//                    return obj;
//                }).toList();
//    }

    @GET
    @Path("/test")
    public String test() {
        Config config = ConfigProvider.getConfig();
        config.getConfigSources()
                .forEach(obj -> System.out.printf("%d ->s \n", obj.getOrdinal(), obj.getName()));

        return "ok";
    }
}
