import java.util.ArrayList;
import java.util.List;

public class PedidoManager {
    private static PedidoManager instance;
    private List<ClienteObserver> clientes = new ArrayList<>();

    private PedidoManager() {}

    public static PedidoManager getInstance() {
        if (instance == null) {
            instance = new PedidoManager();
        }
        return instance;
    }

    public void adicionarPedido(Lanche lanche) {
        System.out.println("Pedido adicionado: " + lanche.getClass().getSimpleName());
        notificarClientes("Pedido de " + lanche.getClass().getSimpleName() + " adicionado!");
    }

    public void registrarCliente(ClienteObserver cliente) {
        clientes.add(cliente);
    }

    private void notificarClientes(String mensagem) {
        for (ClienteObserver cliente : clientes) {
            cliente.atualizar(mensagem);
        }
    }
}
