package clasesabstractas;

import java.util.ArrayList;

public abstract class TarjetaContacto {

    Boolean activo = false;

    public String verTarjeta() {
        return "";
    }

    public ArrayList<String> obtenerContactosSimilares(ArrayList<String> contactos, String valor) {
        ArrayList<String> similares = new ArrayList<String>();
        for (String contacto : contactos) {
            if (contacto.equals(valor)) {
                similares.add(contacto);
            }
        }
        return similares;
    }
}
