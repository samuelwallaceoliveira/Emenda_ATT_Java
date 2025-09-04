public class Main{
    public static void main(String[] args){
         // Beneficiários
        Beneficiario b1 = new Beneficiario("Prefeitura de Recife", "11.123.456/0001-00", "Recife");
        Beneficiario b2 = new Beneficiario("Prefeitura de Olinda", "22.987.654/0001-11", "Olinda");
        Beneficiario b3 = new Beneficiario("Hospital das Clínicas UFPE", "33.111.222/0001-55", "Recife");

        // Parlamentares
        Parlamentar p1 = new Parlamentar("André de Paula", "PSD", "PE", 1234);
        Parlamentar p2 = new Parlamentar("Marília Arraes", "SD", "PE", 5678);
        Parlamentar p3 = new Parlamentar("Fernando Filho", "UNIÃO", "PE", 9101);

        // Emendas
        Emendas e1 = new Emendas("202320070001", 2023, 500000, "Saúde", "Atenção Básica",
                               "Programa Saúde", "Ação 2015", "Transferência Especial", b1);

        Emendas e2 = new Emendas("202320070045", 2023, 300000, "Educação", "Ensino Básico",
                               "Programa Educação Básica", "Ação 2020", "Convênio", b2);

        Emendas e3 = new Emendas("202320070099", 2023, 700000, "Saúde", "Assistência Hospitalar",
                               "Apoio Hospitais", "Ação 2030", "Convênio", b3);

        // Relacionando emendas aos parlamentares
        p1.setEmenda(e1);
        p2.setEmenda(e2);
        p3.setEmenda(e3);

        // Exibindo
        p1.imprimirEmenda();
        p2.imprimirEmenda();
        p3.imprimirEmenda();
    }
}