public interface ClienteObserver {
    void atualizar(String mensagem);
}

class Cliente implements ClienteObserver {
    private String nome;

    public Cliente(String nome) { this.nome = nome; }

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Cliente " + nome + " recebeu notificação: " + mensagem);
    }
}
