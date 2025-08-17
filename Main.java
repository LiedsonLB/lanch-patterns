public class Main {
    public static void main(String[] args) {
        Lanche lanche1 = LancheFactory.criarLanche("hamburguer");
        Lanche lanche2 = LancheFactory.criarLanche("pizza");

        PedidoManager manager = PedidoManager.getInstance();

        Cliente cliente1 = new Cliente("Liedson");
        Cliente cliente2 = new Cliente("Maria");

        manager.registrarCliente(cliente1);
        manager.registrarCliente(cliente2);

        manager.adicionarPedido(lanche1);
        manager.adicionarPedido(lanche2);
    }
}
