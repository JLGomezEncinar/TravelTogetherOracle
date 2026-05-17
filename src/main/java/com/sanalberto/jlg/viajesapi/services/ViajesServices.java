package com.sanalberto.jlg.viajesapi.services;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.Entities.Viaje;
import com.sanalberto.jlg.viajesapi.dtos.ViajeDTO;
import com.sanalberto.jlg.viajesapi.repositories.GetIDCreadorRepo;
import com.sanalberto.jlg.viajesapi.repositories.ViajesRepo;

import java.util.ArrayList;
import java.util.List;

public class ViajesServices {
    private static ViajesRepo viajesRepo = new ViajesRepo();
    private static GetIDCreadorRepo getIDCreadorRepo = new GetIDCreadorRepo();
    public static ArrayList<ViajeDTO> mostrarViajes(){
        ArrayList<ViajeDTO> viajes = new ArrayList<>();
        ViajeDTO viajeDTO;
        List<Viaje> viajesDAO = viajesRepo.getViajes();
        for (Viaje viaje : viajesDAO) {
            viajeDTO = new ViajeDTO();
            viajeDTO.setNombre(viaje.getNombre());
            viajeDTO.setDescripcion(viaje.getDescripcion());
            viajes.add(viajeDTO);
        }
        return viajes;
    }
    public static ArrayList<ViajeDTO> mostrarViajesbyAlias(String alias){

        ArrayList<ViajeDTO> viajes = new ArrayList<>();
        Usuario usuario = getIDCreadorRepo.findByAlias(alias);
        ViajeDTO viajeDTO;
        List<Viaje> viajesDAO = viajesRepo.getViajesbyAlias(usuario);
        for (Viaje viaje : viajesDAO) {
            viajeDTO = new ViajeDTO();
            viajeDTO.setNombre(viaje.getNombre());
            viajeDTO.setDescripcion(viaje.getDescripcion());
            viajes.add(viajeDTO);
        }
        return viajes;
    }
}