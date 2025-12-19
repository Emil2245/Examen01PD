package com.prog.clientes.clients;



import com.prog.clientes.dto.PrestamoDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;


@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/prestamos")
//@RegisterRestClient(configKey = "AuthorRestClient")
@RegisterRestClient(baseUri = "stork://prestamos-api")
public interface PrestamoRestClient {

    @GET
    @Path("/find/{id}")
    List<PrestamoDTO> findByClienteId(@PathParam("id") Integer id) ;
}
