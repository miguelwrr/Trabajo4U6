package crud;

import modelo.Reserva;
import modelo.FormatoFechaIncorrectoException;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Clase encargada de gestionar un conjunto de reservas de hotel.
 */
public class GestorReservas {
    private List<Reserva> reservas = new ArrayList<>();
    private static final String FICHERO = "src/crud/reservas.txt";
    private static final SimpleDateFormat FORMATO = new SimpleDateFormat("dd/MM/yyyy");

    /** Carga las reservas del fichero (si existe). */
    public void cargar() {
        File f = new File(FICHERO);
        if (!f.exists()) {
            System.out.println("(No hay fichero de reservas; comenzando vacío)");
            return;
        }
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (linea.isEmpty()) continue;

                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    try {
                        Reserva r = new Reserva(
                                partes[0], partes[1],
                                Integer.parseInt(partes[2]),
                                partes[3], partes[4]);
                        reservas.add(r);
                    } catch (FormatoFechaIncorrectoException ex) {
                        System.out.println("Error en línea: " + linea);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error al abrir el fichero");
        }
        Collections.sort(reservas);
    }

    /** Guarda todas las reservas actuales en el fichero. */
    public void guardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FICHERO))) {
            for (Reserva r : reservas) pw.println(r.toFichero());
            System.out.println("Reservas guardadas correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar las reservas.");
        }
    }

    public void listar() {
        if (reservas.isEmpty()) System.out.println("No hay reservas.");
        else reservas.forEach(r -> System.out.println(r));
    }

    public void buscar(String codigo) {
        for (Reserva r : reservas) {
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println(r);
                return;
            }
        }
        System.out.println("No se encontró la reserva.");
    }

    public void eliminar(String codigo) {
        boolean borrado = reservas.removeIf(r -> r.getCodigo().equalsIgnoreCase(codigo));
        if (borrado) System.out.println("Reserva eliminada.");
        else System.out.println("Reserva no encontrada.");
    }

    public void modificar(String codigo, String nuevaEntrada, String nuevaSalida)
            throws FormatoFechaIncorrectoException {
        for (Reserva r : reservas) {
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                r.setFechas(nuevaEntrada, nuevaSalida);
                System.out.println("Reserva actualizada correctamente.");
                Collections.sort(reservas);
                return;
            }
        }
        System.out.println("No se encontró la reserva.");
    }

    /**
     * Añadir una nueva reserva, comprobando que:
     *  - No duplique el código.
     *  - No haya solapamientos en la misma habitación.
     */
    public void anadirReserva(String codigo, String nombre, int habitacion, String entrada, String salida)
            throws FormatoFechaIncorrectoException {

        // Evitar códigos duplicados
        for (Reserva r : reservas) {
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                System.out.println("Ya existe una reserva con ese código.");
                return;
            }
        }

        Reserva nueva = new Reserva(codigo, nombre, habitacion, entrada, salida);

        // Comprobar solapamiento en mismas fechas y habitación
        for (Reserva r : reservas) {
            if (r.getNumHabitacion() == habitacion) {
                boolean solapa =
                        !(nueva.getFechaSalidaDate().before(r.getFechaEntradaDate()) ||
                          nueva.getFechaEntradaDate().after(r.getFechaSalidaDate()));
                if (solapa) {
                    System.out.println("Error: esa habitación ya está reservada en esas fechas.");
                    return;
                }
            }
        }

        reservas.add(nueva);
        Collections.sort(reservas);
        System.out.println("Reserva añadida correctamente.");
    }
}
