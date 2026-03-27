public class Biologo extends Cientista {

    private Biologos subArea;

    public Biologo(String nome, Biologos subArea) {
        super(nome, "Biologia");
        this.subArea = subArea;
    }

    @Override
    public void descricao() {
        System.out.println("O biólogo estuda a vida");
    }

    @Override
    public void descricaoDetalhada() {

        switch (this.subArea) {
            case micologista -> System.out.println("Estuda fungos");
            case botanico -> System.out.println("Estuda plantas");
            case paleontologo -> System.out.println("Estuda fósseis");
        }
    }
}
