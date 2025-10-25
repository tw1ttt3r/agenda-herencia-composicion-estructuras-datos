package composicion;

import modelos.AmigoSimplificado;
import modelos.Contacto;

/**
 * Clase ejemplo del proceso de Composición
 */
public class AmigoColaborador {

    private Contacto dataContacto;
    private AmigoSimplificado dataAmigo;

    public AmigoColaborador(Contacto contacto, AmigoSimplificado amigo) {
        this.dataContacto = contacto;
        this.dataAmigo = amigo;
    }

    public String getNombre() {
        return this.dataContacto.getNombre();
    }

}
