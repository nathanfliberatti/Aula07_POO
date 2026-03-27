public final class FisicoExperimental extends Fisico{

    public FisicoExperimental(String nome) {
        super(nome);
    }

    @Override
    public void descricaoDetalhada() {
        System.out.println("O físico experimental trabalha em laboratório");
    }
}
