package clasesabstractas;

import modelos.Amigo;
import modelos.Colaborador;
import modelos.Pariente;

import java.util.*;

public abstract class Estructuras {
    private static Map<String, Amigo> amigos = new HashMap<String, Amigo>();
    private static Map<String, Pariente> parientes = new HashMap<String, Pariente>();
    private static Map<String, Colaborador> colaboradores = new HashMap<String, Colaborador>();

    public static int getTotAmigos() {
        return amigos.size();
    }

    public static int getTotParientes() {
        return parientes.size();
    }

    public static int getTotColaboradores() {
        return colaboradores.size();
    }

    public static String agregarNuevoAmigo(Amigo a) {
        String resultado = "";
        try {
            amigos.put("amigo-%s".formatted(amigos.size() + 1), a);
            resultado = "Amigo agregado";
        } catch (Exception e) {
            resultado = e.getMessage();
            return null;
        }

        return resultado;
    }

    public static String agregarNuevoPariente(Pariente p) {
        String resultado = "";
        try {
            parientes.put("amigo-%s".formatted(parientes.size() + 1), p);
            resultado = "Pariente agregado";
        } catch (Exception e) {
            resultado = e.getMessage();
            return null;
        }

        return resultado;
    }

    public static String agregarNuevoColaborador(Colaborador c) {
        String resultado = "";
        try {
            colaboradores.put("amigo-%s".formatted(colaboradores.size() + 1), c);
            resultado = "Colaborador agregado";
        } catch (Exception e) {
            resultado = e.getMessage();
            return null;
        }

        return resultado;
    }

}