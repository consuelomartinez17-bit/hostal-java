
package hostal;

import javax.swing.*;// Componentes visuales de la interfaz gráfica, es el pte completo
import java.awt.*;
import java.io.*;//Este es el que ve los input y los ouput
import java.util.Scanner;
/**
 *
 * @author consu
 */
public class VentanaPrincipal extends JFrame{
    //Se declara para poder llamar a los metodos
    private GestorHostal gestor;
  
    
    // 1. Los botones declarados como atributos
    private JButton btnRegistrar;
    private JButton btnVerReservas;
    private JButton btnEstadisticas;
    private JButton btnSalir;
    
    // 2. El constructor arma la ventana
    public VentanaPrincipal() {
        gestor = new GestorHostal();
        
        setTitle("Gestor de reservas Hostal del sur");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1)); // 4 filas, 1 columna
        
        // 3. Crear los botones
        btnRegistrar    = new JButton("Registrar reserva");
        btnVerReservas = new JButton("Ver reserva");
        btnEstadisticas = new JButton("Ver estadísticas");
        btnSalir        = new JButton("Salir");
        
        // 4. Conectar cada botón con su método
        btnRegistrar.addActionListener(e -> gestor.guardarReserva());
        btnVerReservas.addActionListener(e -> gestor.mostrarReservas());
        btnEstadisticas.addActionListener(e -> gestor.mostrarEstadisticas());
        btnSalir.addActionListener(e -> System.exit(0));
        
        // 5. Agregar botones a la ventana
        add(btnRegistrar);
        add(btnVerReservas);
        add(btnEstadisticas);
        add(btnSalir);

        setVisible(true); // ← mostrar la ventana
    }}

