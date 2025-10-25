package modelos;

public class Pariente extends Contacto {

    private String parentesco;
    private String direccion;

    public Pariente(String nombre, String fec_nac, String email, String telefono, String parentesco, String direccion) {
        super(nombre, fec_nac, email, telefono); // new Contacto(params);
        this.parentesco = parentesco;
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getParentesco() {
        return parentesco;
    }

}
