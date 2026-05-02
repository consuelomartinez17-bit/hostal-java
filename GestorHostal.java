package hostal;// 1. A qué paquete pertenece

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*; // 2. Qué herramientas necesita
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author consu
 */
public class GestorHostal {

    // 4. Constantes y atributos
    private static final String ARCHIVO = "reservas.txt";

    public void guardarReserva() {

        // 1. Pedir datos al usuario
        String nombreHuesped = JOptionPane.showInputDialog("Ingrese su nombre:");
        String numeroHabitacionStr = JOptionPane.showInputDialog("Ingrese el numero de habitacion:");
        String cantidadNochesStr = JOptionPane.showInputDialog("Ingrese cantidad de noches:");
        String precioNocheStr = JOptionPane.showInputDialog("Ingrese el precio por noche:");

        // 2. Validar que no estén vacíos
        if (nombreHuesped == null || nombreHuesped.trim().isEmpty()
                || numeroHabitacionStr == null || numeroHabitacionStr.trim().isEmpty()
                || cantidadNochesStr == null || cantidadNochesStr.trim().isEmpty()
                || precioNocheStr == null || precioNocheStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
            return;
        }

        try {
            // 3. Convertir a números
            int numeroHabitacion = Integer.parseInt(numeroHabitacionStr);
            int cantidadNoches = Integer.parseInt(cantidadNochesStr);
            double precioNoche = Double.parseDouble(precioNocheStr);

            if (cantidadNoches <= 0 || precioNoche <= 0) {
                JOptionPane.showMessageDialog(null, "Cantidad de noches y precio por noche deben ser mayores a 0.");
                return;
            }

            // 4. Escribir en el archivo (true = modo append, no sobreescribe)
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true));
            bw.write(nombreHuesped + "," + numeroHabitacion + "," + cantidadNoches + "," + precioNoche);
            bw.newLine();
            bw.close();

            JOptionPane.showMessageDialog(null, "Reserva realizada con exito");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Cantidad de noches y precio por noche deben ser números válidos.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar en el archivo.");
        }
    }

    public void mostrarReservas() {
        // aquí irá el código después
        try {
            Scanner sc = new Scanner(new File(ARCHIVO));

            // Verificar si el archivo está vacío
            if (!sc.hasNextLine()) {
                JOptionPane.showMessageDialog(null, "No hay registros aún.");
                sc.close();
                return;
            }

            // Leer línea por línea
            StringBuilder sb = new StringBuilder();
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] partes = linea.split(",");

                // Validar que la línea tenga exactamente 4 datos
                if (partes.length == 4) {
                    double valorTotal = Double.parseDouble(partes[2]) * Double.parseDouble(partes[3]);
                    sb.append("Nombre del huesped: ").append(partes[0])
                            .append(" | Numero de Habitacion : ").append(partes[1])
                            .append(" | Cantidad de noches: ").append(partes[2])
                            .append(" | Valor por noche: $").append(partes[3])
                            .append("| Valor total a pagar: $").append(valorTotal)
                            .append("\n");
                }
            }
            sc.close();

            JOptionPane.showMessageDialog(null, sb.toString());

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "No existe archivo de reserva aún.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo.");
        }
    }

    public void mostrarEstadisticas() {
        try {
            Scanner sc = new Scanner(new File(ARCHIVO));

            if (!sc.hasNextLine()) {
                JOptionPane.showMessageDialog(null, "No hay registros aún.");
                sc.close();
                return;
            }

            // Variables para los cálculos
            int totalReservas = 0;
            int totalNoches = 0;
            double ingresoTotal = 0;
            double reservaMasCara = Double.MIN_VALUE;
            int reservasMas5Noches = 0;

            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                String[] partes = linea.split(",");

                if (partes.length == 4) {
                    try {
                        int cantidadNoches = Integer.parseInt(partes[2]);
                        double precioNoche = Double.parseDouble(partes[3]);

                        ingresoTotal += cantidadNoches * precioNoche;
                        totalNoches += cantidadNoches;
                        
                        double totalReserva   = cantidadNoches * precioNoche;
                        if (totalReserva > reservaMasCara) {
                            reservaMasCara = totalReserva;
                        }

                        if (cantidadNoches > 5) {
                            reservasMas5Noches++;
                        }
                        totalReservas++;    
                        

                    } catch (NumberFormatException e) {
                        // Si una línea tiene datos corruptos, la saltamos
                    }
                }
            }
            sc.close();



            String resultado = "Total reservas: "            + totalReservas +
                   "\nTotal noches ocupadas: "   + totalNoches +
                   "\nIngreso total: $"          + ingresoTotal +
                   "\nReserva más cara: $"       + reservaMasCara +
                   "\nReservas más de 5 noches: "+ reservasMas5Noches;
            JOptionPane.showMessageDialog(null, resultado);

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "No existe archivo de registros aún.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo.");
        }
    }
}
