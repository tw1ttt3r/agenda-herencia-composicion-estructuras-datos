package modelos;

import interfaces.TarjetaContacto;

public class Amigo extends Contacto{

    private String apodo;
    private String fecha_amistad;

    public Amigo(String nombre, String fec_nac, String email, String telefono, String apodo, String fech_amistad) {
        super(nombre, fec_nac, email, telefono); // new Contacto(params);
        this.apodo = apodo;
        this.fecha_amistad = fech_amistad;
    }

    public String getApodo() {
        return this.apodo;
    }

    public String getFechaAmistad() {
        return this.fecha_amistad;
    }

    @Override
    public String verTarjeta() {
        return """
                *******************************
                * Nombre: %s                  
                * Apodo: %s                   
                * Creado: %s                  
                ******************************* 
                """.formatted(this.getNombre(), this.apodo, this.getCreacion());
    }

    @Override
    public String toString() {
        return """
                """;
    }
}