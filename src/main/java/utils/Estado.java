package utils;

import modelos.Amigo;
import modelos.Colaborador;
import modelos.Pariente;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Estado {

    private final String rutaAgenda = "agenda";
    private String archivoAmigos = "amigos";
    private String archivoColaboradores = "colaboradores";
    private String archivoFamilia = "familia";
    private final String extension = ".txt";
    private String rutaAbsoluta = "";
    private Path existeruta;
    private boolean archivoAmigosCreado = false;
    private boolean archivoFamiliaCreado = false;
    private boolean archivoColaboradoresCreado = false;

    public Estado() {
        System.out.printf("Ruta de validacion: %s", System.getProperty("user.dir"));
    }

    public boolean validaRutaAgenda() {
        existeruta = Paths.get("/", "Users", System.getProperty("user.name"), rutaAgenda); //  / -> Unix   c:/ -> windows
        // sistemas Unix -> /Users/tw1ttt3r/agenda
        // sistema windows -> C:/Users/tw1ttt3r/agenda
        rutaAbsoluta = existeruta.toAbsolutePath().toString();
        return Files.exists(existeruta);
    }

    public boolean validaArchivosAgenda() {
        // validación de archivo amigos
        Path p = Paths.get("/","Users", System.getProperty("user.name"), rutaAgenda, archivoAmigos+extension);
        if (!Files.exists(p)) {
            archivoAmigosCreado = crearArchivo(p);
        }

        Path pc = Paths.get("/","Users", System.getProperty("user.name"), rutaAgenda, archivoColaboradores+extension);
        if (!Files.exists(pc)) {
            archivoColaboradoresCreado = crearArchivo(pc);
        }

        Path pf = Paths.get("/","Users", System.getProperty("user.name"), rutaAgenda, archivoFamilia+extension);
        if (!Files.exists(pf)) {
            archivoFamiliaCreado = crearArchivo(pf);
        }

        return archivoAmigosCreado && archivoColaboradoresCreado && archivoFamiliaCreado;
    }

    private boolean crearArchivo(Path nombreArchivo) {
        try {
            Files.createFile(nombreArchivo);
            return true;
        } catch (Exception e) {
            System.out.println("No se puedo crear el archivo, " + e.getMessage());
            return false;
        }
    }

    public String getRutaAbsoluta() {
        return rutaAbsoluta;
    }

    public boolean creaRuta() {
        boolean exito = false;
        try {
            Files.createDirectories(existeruta);
            exito = true;
        } catch (Exception e) {
            System.out.println("No se puedo crear el directorio, " + e.getMessage());
            System.out.println("Usuario actual: " + System.getProperty("user.name"));
            System.out.println("Se puede leer: , " + Files.isReadable(existeruta));
            System.out.println("Se puede escribir, " + Files.isWritable(existeruta));
            System.out.println("Se puede ejecutar, " + Files.isExecutable(existeruta));
        }
        return exito;
    }

    public boolean registraContacto(Amigo a) {
        boolean exito = false;
        Path p = Paths.get("/","Users", System.getProperty("user.name"), rutaAgenda, archivoAmigos+extension);
        System.out.println("Comenzando registro de contacto");
        exito = true;
        try {
            Files.writeString(p, a.verTarjeta());
        } catch (IOException e) {
            System.out.println("Encontramos un problema al guardar: " + e.getMessage());
            exito = false;
        } catch (Exception e) {
            System.out.println("Encontramos un problema generico al guardar: " + e.getMessage());
            exito = false;
        }
        return exito;
    }

    public boolean registraContacto(Colaborador a) {
        return true;
    }

    public boolean registraContacto(Pariente a) {
        return true;
    }

    public boolean cargaContactosAgenda() {
        // TODO leer los archivos y crear las instancias de cada contacto
        return true;
    }


}
