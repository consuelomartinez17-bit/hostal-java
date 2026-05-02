
package hostal;

/**
 *
 * @author consu
 */
public class Reservas {
    
    private String nombreHuesped;
    private int numeroHabitacion;
    private int cantidadNoches;
    private double precioNoche;
    
    public Reservas(String nombreHuesped, int numeroHabitacion,
                         int cantidadNoches, double precioNoche) {
        
        this.nombreHuesped = nombreHuesped;
        this.numeroHabitacion = numeroHabitacion;
        this.cantidadNoches = cantidadNoches;
        this.precioNoche = precioNoche;
    }
    public String getNombreHuesped() {
        return nombreHuesped;
    }
    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }
    public int getCantidadNoches() {
        return cantidadNoches; 
    }
    public double getPrecioNoche() {
        return precioNoche; 
    }

}