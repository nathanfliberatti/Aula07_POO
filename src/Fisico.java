public abstract class Fisico extends Cientista {

    public Fisico(String nome) {
        super(nome, "Física");
    }

    @Override
    public final void descricao() {
        System.out.println("O físico estuda os fundamentos da natureza");
    }
}
