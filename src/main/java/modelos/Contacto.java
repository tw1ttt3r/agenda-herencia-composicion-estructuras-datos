package modelos;

import interfaces.TarjetaContacto;
import clasesabstractas.Utils;

import java.sql.Timestamp;

public class Contacto implements TarjetaContacto {

    private String nombre;
    private String fec_nac;
    private String email;
    private String telefono;
    private Timestamp creacion;

    public Contacto(String nombre, String fec_nac, String email, String telefono) {
        this.nombre = nombre;
        this.fec_nac = fec_nac;
        this.email = email;
        this.telefono = telefono;
        this.setCreacion();
    }

    public void setCreacion() {
        this.creacion = new Timestamp(System.currentTimeMillis());
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getFecNac() {
        return this.fec_nac;
    }

    public String getEmail() {
        return this.email;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getCreacion() {
        return Utils.convertirTimestampAFecha(this.creacion);
    }

    public String verTarjeta() {
        return "";
    }


}
