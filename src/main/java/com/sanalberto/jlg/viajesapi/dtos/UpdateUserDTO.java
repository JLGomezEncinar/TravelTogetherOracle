package com.sanalberto.jlg.viajesapi.dtos;

public class UpdateUserDTO {
    private String pass;
    private String correo;
    private String tabaco;
    private String mascota;

    public UpdateUserDTO() {
    }

    public UpdateUserDTO(String pass, String correo, String tabaco, String mascota) {
        this.pass = pass;
        this.correo = correo;
        this.tabaco = tabaco;
        this.mascota = mascota;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTabaco() {
        return tabaco;
    }

    public void setTabaco(String tabaco) {
        this.tabaco = tabaco;
    }

    public String getMascota() {
        return mascota;
    }

    public void setMascota(String mascota) {
        this.mascota = mascota;
    }
}
