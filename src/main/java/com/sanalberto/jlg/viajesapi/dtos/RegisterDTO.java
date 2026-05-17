package com.sanalberto.jlg.viajesapi.dtos;

public class RegisterDTO {
    private String nombre;
    private String alias;
    private String correo;
    private String password;
    private int tabaco;
    private int mascota;

    public RegisterDTO() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getMascota() {
        return mascota;
    }

    public void setMascota(int mascota) {
        this.mascota = mascota;
    }

    public int getTabaco() {
        return tabaco;
    }

    public void setTabaco(int tabaco) {
        this.tabaco = tabaco;
    }
}
