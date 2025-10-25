import composicion.AmigoColaborador;
import modelos.Amigo;
import modelos.AmigoSimplificado;
import modelos.Contacto;
import modelos.Pariente;

public class Main {

    public static void main(String[] args) {

        /*Contacto c = new Contacto("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789");
        AmigoSimplificado as = new AmigoSimplificado("pedrito", "02/09/2000");

        AmigoColaborador ac = new AmigoColaborador(c, as);

        System.out.println(ac.getNombre());

        Pariente p = new Pariente("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789", "primo", "Av Siempre viva 123");

        System.out.println(p.getNombre());*/

        Amigo a = new Amigo("Pedro Fragoso", "09/09/1980", "pedrito@email.com", "0312456789", "pedrito", "02/09/2000");

        System.out.println(a.verTarjeta());
    }
}
