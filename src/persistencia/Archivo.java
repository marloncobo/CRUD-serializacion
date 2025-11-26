package persistencia;

import modelo.Empleado;
import java.io.*;
import java.util.ArrayList;

public class Archivo {

    private static final String ARCHIVO = "empleados.dat";

    public static void guardar(ArrayList<Empleado> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Empleado> cargar() {
        ArrayList<Empleado> lista = new ArrayList<>();
        File file = new File(ARCHIVO);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                lista = (ArrayList<Empleado>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return lista;
    }
}
