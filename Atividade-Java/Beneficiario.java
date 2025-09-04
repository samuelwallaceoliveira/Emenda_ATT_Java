public class Beneficiario {
    private String nome;
    private String cnpj;
    private String municipio;

    public Beneficiario(String nome, String cnpj, String municipio){
        this.nome =nome;
        this.cnpj = cnpj;
        this.municipio = municipio;
    }

    public String getNome(){
        return this.nome;
    }

    public String getCnpj(){
        return this.cnpj;
    }

    public String getMunicipio(){
        return this.municipio;
    }
}
