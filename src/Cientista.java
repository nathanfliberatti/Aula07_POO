public abstract class Cientista {

    private String nome;
    private String area;

    public static int nTotal = 0;

    public Cientista(String nome, String area) {
        this.nome = nome;
        this.area = area;
        nTotal++;
    }

    public static Cientista criaCientista(String nome, String especialidade) {
        switch (especialidade) {
            case "Botanico" -> {
                return new Biologo(nome,Biologos.botanico);
            }
            case "Paleontologo" -> {
                return new Biologo(nome, Biologos.paleontologo);
            }
            case "Micologista" -> {
                return new Biologo(nome, Biologos.micologista);
            }
            case "FisicoTeorico" -> {
                return new FisicoTeorico(nome);
            }
            case "FisicoExperimental" -> {
                return new FisicoExperimental(nome);
            }
            default -> {
                return new FisicoExperimental("Sem nome");
            }
        }
    }

    public abstract void descricao();

    public abstract void descricaoDetalhada();
}
