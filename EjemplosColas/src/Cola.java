import java.util.LinkedList;
import java.util.Queue;

public class Cola
{
    private Queue <Pedido> colaOrdenes;

    public Cola(){
        colaOrdenes=new LinkedList();
    }
    public void encolar(Pedido dato){
        colaOrdenes.add(dato);
    }
    public Pedido desencolar() throws Exception {
        if (colaOrdenes.isEmpty()) {
            throw new Exception("No hay elementos en la cola");
        }
        return colaOrdenes.poll();
    }
    public String pedidosPendientes(){
        StringBuilder sb=new StringBuilder();

        for (Pedido aux:colaOrdenes){
            sb.append(aux.toString());
        }
        return sb.toString().length() !=0? sb.toString(): "No existen pedidos";
    }

}
