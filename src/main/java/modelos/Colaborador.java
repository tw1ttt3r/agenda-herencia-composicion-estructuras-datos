package modelos;

public class Colaborador extends Contacto {

    private String cargo;
    private String fec_inicio_trabajo;
    private String horario;
    private String email_corporativo;

    public Colaborador(String nombre, String fec_nac, String email, String telefono, String cargo, String fec_inicio_trabajo, String horario, String email_corporativo) {
        super(nombre, fec_nac, email, telefono); // new Contacto(params);
        this.cargo = cargo;
        this.fec_inicio_trabajo = fec_inicio_trabajo;
        this.horario = horario;
        this.email_corporativo = email_corporativo;
    }

    public String getCargo() {
        return cargo;
    }

    public String getEmail_corporativo() {
        return email_corporativo;
    }

    public String getHorario() {
        return horario;
    }

    public String getFec_inicio_trabajo() {
        return fec_inicio_trabajo;
    }
}
