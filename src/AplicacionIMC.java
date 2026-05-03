
import java.awt.*;
import java.awt.event.*;

public class AplicacionIMC extends Frame implements ActionListener {

    private Label lblTitulo, lblPeso, lblAltura, lblResultado;
    private TextField txtPeso, txtAltura;
    private Button btnCalcular;

    public AplicacionIMC() {
        setTitle("Calculadora de Masa Corporal");
        setSize(350, 300);
        setLayout(new FlowLayout());
        setResizable(false);

        lblTitulo = new Label("--- FORMULARIO DE SALUD ---");
        add(lblTitulo);

        lblPeso = new Label("Ingrese su Peso (kg):");
        add(lblPeso);
        txtPeso = new TextField(20);
        add(txtPeso);

        lblAltura = new Label("Ingrese su Altura (m):");
        add(lblAltura);
        txtAltura = new TextField(20);
        add(txtAltura);

        btnCalcular = new Button("Calcular");
        add(btnCalcular);
        btnCalcular.addActionListener(this);

        lblResultado = new Label("Resultado: Esperando datos...");
        add(lblResultado);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            try {
                double peso = Double.parseDouble(txtPeso.getText());
                double altura = Double.parseDouble(txtAltura.getText());

                double imc = peso / (altura * altura);

                if (imc < 18.5) {
                    lblResultado.setText("IMC: " + String.format("%.2f", imc) + " (Bajo peso)");
                } else if (imc >= 18.5 && imc <= 24.9) {
                    lblResultado.setText("IMC: " + String.format("%.2f", imc) + " (Normal)");
                } else {
                    lblResultado.setText("IMC: " + String.format("%.2f", imc) + " (Sobrepeso)");
                }

            } catch (NumberFormatException ex) {
                lblResultado.setText("Error: Ingrese valores numéricos");
            }
        }
    }

    public static void main(String[] args) {
        new AplicacionIMC();
    }
}