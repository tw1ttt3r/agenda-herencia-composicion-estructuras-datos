package modelos;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Agenda {

    private ArrayList<String> contactos;
    private Timestamp ultima_conexion;
    private String dueno;
    private Timestamp primer_uso;

    public Agenda(String dueno) {
        this.dueno = dueno;
        this.contactos = new ArrayList<String>();
        this.primer_uso = new Timestamp(System.currentTimeMillis());
        this.ultima_conexion = new Timestamp(System.currentTimeMillis());
    }

    public String getLastConnection() {
        return "";
    }

    public String getDueno() {
        return "Agenda de %s".formatted(this.dueno);
    }

}
