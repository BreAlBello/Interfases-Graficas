import javax.swing.*;

public class Triqui {

    private JPanel panelPrincipal;
    private JButton reiniciar;
    private JButton salir;
    private JButton siguiente;
    private JTextField textField1;
    private JPanel panelCentral;
    private JButton Anterior;
    private JButton Boton1;
    private JButton boton2;
    private JButton boton3;
    private JButton boton4;
    private JButton boton5;
    private JButton boton6;
    private JButton boton7;
    private JButton boton8;
    private JButton boton9;
    private JPanel panelIzquierdo;
    private JPanel panelDerecho;
    private JPanel panelSuperior;
    private JPanel panelInferior;


    public static void main(String[] args){
        JFrame frame = new JFrame("Triqui");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new Triqui().panelPrincipal);
        frame.pack();
        frame.setVisible(true);

    }

}
