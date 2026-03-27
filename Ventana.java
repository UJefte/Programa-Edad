import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Ventana extends JFrame implements ActionListener {
    
    JTextField txtEdad;
    JButton btnAceptar;
    JLabel lblTitulo, lblEdad;
    JPanel panel;

    public Ventana() {
        setTitle("Verificador de Edad");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana

        panel = new JPanel();

        lblTitulo = new JLabel("Ingrese su edad:");
        lblEdad = new JLabel("Edad:");

        txtEdad = new JTextField(5);

        btnAceptar = new JButton("Verificar");
        btnAceptar.addActionListener(this);

        panel.add(lblTitulo);
        panel.add(lblEdad);
        panel.add(txtEdad);
        panel.add(btnAceptar);

        add(panel);
    }

    public static void main(String[] args) {
        Ventana v = new Ventana();
        v.setVisible(true);
    }  

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String texto = txtEdad.getText();

            // Validar campo vacío
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingresa una edad");
                return;
            }

            int edad = Integer.parseInt(texto);

            // Validar edad negativa
            if (edad < 0) {
                JOptionPane.showMessageDialog(null, "La edad no puede ser negativa");
            } 
            else if (edad >= 18) {
                JOptionPane.showMessageDialog(null, 
                    "Eres mayor de edad\nEdad: " + edad);
            } 
            else {
                JOptionPane.showMessageDialog(null, 
                    "Eres menor de edad\nEdad: " + edad);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Solo se permiten números");
        }
    }
}