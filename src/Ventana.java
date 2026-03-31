import javax.naming.ldap.PagedResultsControl;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JButton btnEliminar;
    private JButton btnCima;
    private JButton BTNm;
    private JButton btnInsertar;
    private JTextField txturl;
    private JTextArea txtlistar;
    private JPanel VENTANA;
    private Pila pila1=new Pila();

    public Ventana() {
        btnInsertar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String url=txturl.getText();
                Post obj=new Post(url);
                pila1.push(obj);
                txtlistar.setText(pila1.showAll());
            }
        });
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Post eliminar=pila1.pop();
                    txtlistar.setText(pila1.showAll());
                    JOptionPane.showMessageDialog(null,"Se elimino "+eliminar.toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }


            }
        });

        btnCima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Post cima=pila1.peek();
                    txtlistar.setText("La cima es:   "+cima.toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
        BTNm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtlistar.setText(pila1.showAll());
            }
        });

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().VENTANA);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
