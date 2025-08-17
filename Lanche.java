public interface Lanche {
    void preparar();
}

class Hamburguer implements Lanche {
    @Override
    public void preparar() {
        System.out.println("Preparando um Hamburguer...");
    }
}

class Pizza implements Lanche {
    @Override
    public void preparar() {
        System.out.println("Preparando uma Pizza...");
    }
}

class LancheFactory {
    public static Lanche criarLanche(String tipo) {
        switch(tipo.toLowerCase()) {
            case "hamburguer": return new Hamburguer();
            case "pizza": return new Pizza();
            default: throw new IllegalArgumentException("Lanche não disponível!");
        }
    }
}
