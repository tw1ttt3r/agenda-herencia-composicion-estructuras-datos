package composicion;

import clasesabstractas.TarjetaContacto;
import modelos.AmigoSimplificado;
import modelos.Contacto;

/**
 * Clase ejemplo del proceso de Composición
 */
public class AmigoColaborador extends TarjetaContacto {

    private Contacto dataContacto;
    private AmigoSimplificado dataAmigo;

    public AmigoColaborador(Contacto contacto, AmigoSimplificado amigo) {
        this.dataContacto = contacto;
        this.dataAmigo = amigo;
    }

    public String getNombre() {
        return this.dataContacto.getNombre();
    }

    @Override
    public String verTarjeta() {
        return """
                *******************************
                * Nombre: %s                  
                * Apodo: %s                   
                * Creado: %s              
                ******************************* 
                """.formatted(this.getNombre(), this.dataAmigo.getApodo(), this.dataContacto.getCreacion());
    }

}
