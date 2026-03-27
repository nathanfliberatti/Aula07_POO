public class Main {

    public static void main(String[] args) {

        System.out.println(Matematica.PI);

        System.out.println("Número total: " + Cientista.nTotal);

//        Biologo b1 = new Biologo("Pirulla", Biologos.paleontologo);
//        b1.descricaoDetalhada();
//        Biologo b2 = new Biologo("Renata", Biologos.micologista);
//        b2.descricaoDetalhada();
//        Biologo b3 = new Biologo("João", Biologos.botanico);
//        b3.descricaoDetalhada();

        Cientista b1 = Cientista.criaCientista("Pirulla", "Paleontologo");
        b1.descricaoDetalhada();
        Cientista b2 = Cientista.criaCientista("Renata", "Micologista");
        b2.descricaoDetalhada();
        Cientista b3 = Cientista.criaCientista("João", "Botanico");
        b3.descricaoDetalhada();

        System.out.println("Número total: " + Cientista.nTotal);

//        Fisico f1 = new FisicoExperimental("César");
//        f1.descricaoDetalhada();
//        Fisico f2 = new FisicoTeorico("Albert");
//        f2.descricaoDetalhada();

        Cientista f1 = Cientista.criaCientista("César", "FisicoExperimental");
        f1.descricaoDetalhada();
        Cientista f2 = Cientista.criaCientista("Albert", "FisicoTeorico");
        f2.descricaoDetalhada();

        System.out.println("Número total: " + Cientista.nTotal);


    }

}
