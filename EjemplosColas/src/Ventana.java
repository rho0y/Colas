import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel1;
    private JTextField txtCodigo;
    private JComboBox cboPlato;
    private JButton btnEncolar;
    private JButton btnDesencolar;
    private JTextArea txtPedidos;
    private JTextArea txtPedidosCompletados;
    private JTextField txtNumeroPlatos;
    private JButton btnAumentar;
    private Cola pedidos=new Cola();
    private Cola completados=new Cola ();
    int codigo=1;

    public Ventana() {
        txtCodigo.setText("PED-"+codigo);
        btnEncolar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String numero= txtCodigo.getText();
                String descripcion=cboPlato.getSelectedItem().toString();
                pedidos.encolar(new Pedido(numero, descripcion));
                txtPedidos.setText(pedidos.pedidosPendientes());
                JOptionPane.showMessageDialog(null,
                        "Se agregó el pedido");
                txtCodigo.setText("PED-"+(++codigo));
            }
        });
        btnDesencolar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Pedido finalizado= pedidos.desencolar();
                    completados.encolar(finalizado);
                    txtPedidosCompletados.setText(completados.pedidosPendientes());
                    txtPedidos.setText(pedidos.pedidosPendientes());

                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }

            }
        });
        btnAumentar.addActionListener(new ActionListener() {
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
