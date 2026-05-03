package modelo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clase que representa una reserva de hotel con código, cliente,
 * número de habitación, fecha de entrada y fecha de salida.
 */
public class Reserva implements Comparable<Reserva> {
    private String codigo;
    private String nombreCliente;
    private int numHabitacion;
    private Date fechaEntrada;
    private Date fechaSalida;

    private static final SimpleDateFormat FORMATO = new SimpleDateFormat("dd/MM/yyyy");

    public Reserva(String codigo, String nombre, int habitacion, String entrada, String salida)
            throws FormatoFechaIncorrectoException {
        this.codigo = codigo;
        this.nombreCliente = nombre;
        this.numHabitacion = habitacion;
        try {
            this.fechaEntrada = FORMATO.parse(entrada);
            this.fechaSalida = FORMATO.parse(salida);
        } catch (ParseException e) {
            throw new FormatoFechaIncorrectoException("Formato de fecha incorrecto (usa dd/MM/yyyy)");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public String getFechaEntrada() {
        return FORMATO.format(fechaEntrada);
    }

    public String getFechaSalida() {
        return FORMATO.format(fechaSalida);
    }

    public Date getFechaEntradaDate() {
        return fechaEntrada;
    }

    public Date getFechaSalidaDate() {
        return fechaSalida;
    }

    public void setFechas(String nuevaEntrada, String nuevaSalida) throws FormatoFechaIncorrectoException {
        try {
            this.fechaEntrada = FORMATO.parse(nuevaEntrada);
            this.fechaSalida = FORMATO.parse(nuevaSalida);
        } catch (ParseException e) {
            throw new FormatoFechaIncorrectoException("Formato de fecha incorrecto (usa dd/MM/yyyy)");
        }
    }

    @Override
    public String toString() {
        return codigo + " - " + nombreCliente + " - " + numHabitacion + " - " +
               getFechaEntrada() + " - " + getFechaSalida();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Reserva)) return false;
        Reserva otra = (Reserva) obj;
        return this.codigo.equalsIgnoreCase(otra.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.toLowerCase().hashCode();
    }

    @Override
    public int compareTo(Reserva o) {
        if (this.numHabitacion != o.numHabitacion)
            return Integer.compare(this.numHabitacion, o.numHabitacion);
        return this.fechaEntrada.compareTo(o.fechaEntrada);
    }

    /** Devuelve una línea en formato fichero: código;nombre;habitacion;entrada;salida */
    public String toFichero() {
        return codigo + ";" + nombreCliente + ";" + numHabitacion + ";" +
               getFechaEntrada() + ";" + getFechaSalida();
    }
}
