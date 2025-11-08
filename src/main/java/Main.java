import clasesabstractas.Estructuras;
import clasesabstractas.TarjetaContacto;
import composicion.AmigoColaborador;
import modelos.*;
import utils.Estado;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        /*Contacto c = new Contacto("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789");
        AmigoSimplificado as = new AmigoSimplificado("pedrito", "02/09/2000");

        AmigoColaborador ac = new AmigoColaborador(c, as);

        System.out.println(ac.getNombre());
        System.out.println(ac.verTarjeta());
        ac.obtenerContactosSimilares(new ArrayList<String>(), "Pedro");

        Pariente p = new Pariente("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789", "primo", "Av Siempre viva 123");

        System.out.println(p.getNombre());

        Amigo a = new Amigo("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789", "pedrito", "02/09/2000");*/

        Estado estado = new Estado();

        if (estado.validaRutaAgenda()) {
            System.out.println("La ruta existe");
            System.out.println(estado.getRutaAbsoluta());
            boolean e = estado.validaArchivosAgenda();
            if (e) System.out.println("Archivos encontrados");
        } else {
            System.out.println("La ruta no existe");
            boolean exito = estado.creaRuta();
            if (exito) System.out.println("La ruta fue creada con exito");
        }

        Agenda agenda = new Agenda("Miguelo");

        Amigo a = new Amigo("antonio", "02/02/1990","antonio@email.com", "9865321452", "anotonelo", "03/05/2000");
        agenda.agregarContacto(a);
        estado.registraContacto(a);
        System.out.println(agenda.totalContactos());

    }
}
