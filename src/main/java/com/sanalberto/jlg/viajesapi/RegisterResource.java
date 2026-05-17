package com.sanalberto.jlg.viajesapi;

import com.sanalberto.jlg.viajesapi.dtos.RegisterDTO;
import com.sanalberto.jlg.viajesapi.services.RegisterServices;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;
@Path("/register")
public class RegisterResource {
    @OPTIONS
    @Path("{path: .*}")
    public Response options() {
        return Response.ok().build();
    }
    private RegisterServices registerServices = new RegisterServices();
    @POST


    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insert (RegisterDTO registerDTO) {
        String respuesta = registerServices.insert(registerDTO);
        return Response.ok(Map.of("respuesta", respuesta)).build();
    }
}
