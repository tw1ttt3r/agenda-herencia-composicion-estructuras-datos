package modelos;

import clasesabstractas.Estructuras;
import clasesabstractas.Utils;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Agenda {

    private Timestamp ultima_conexion;
    private String dueno;
    private Timestamp primer_uso;

    public Agenda(String dueno) {
        this.dueno = dueno;
        this.primer_uso = new Timestamp(System.currentTimeMillis());
        this.ultima_conexion = new Timestamp(System.currentTimeMillis());
    }

    public void setLastConnection() {
        this.ultima_conexion = new Timestamp(System.currentTimeMillis());
    }

    public String getLastConnection() {
        return Utils.convertirTimestampAFecha(this.primer_uso);
    }

    public String getDueno() {
        return "Agenda de %s".formatted(this.dueno);
    }

    public String agregarContacto(Amigo a) {
        return Estructuras.agregarNuevoAmigo(a);
    }

    public String agregarContacto(Colaborador c) {
        return Estructuras.agregarNuevoColaborador(c);
    }

    public String agregarContacto(Pariente p) {
        return Estructuras.agregarNuevoPariente(p);
    }

    public String totalContactos() {
        return """
                Amigos: %s
                Parientes: %s
                Colaboradores: %s
                """.formatted(Estructuras.getTotAmigos(), Estructuras.getTotParientes(), Estructuras.getTotColaboradores());
    }

}
