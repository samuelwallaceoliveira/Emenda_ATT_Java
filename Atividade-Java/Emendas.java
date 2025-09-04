public class Emendas {
    private String IdEmenda;
    private double ano;
    private double valor;
    private String funcao;
    private String subFuncao;
    private String programa;
    private String acao;
    private String modalidade;
    private Beneficiario favorecido;

    public Emendas(String IdEmenda, double ano, double valor,String funcao,String subFuncao,String programa,String acao,String modalidade,
     Beneficiario favorecido){
        this.ano = ano;
        this.IdEmenda = IdEmenda;
        this.valor = valor;
        this.funcao = funcao;
        this.subFuncao = subFuncao;
        this.modalidade = modalidade;
        this.programa = programa;
        this.acao = acao;
        this.favorecido = favorecido;
     }

     public String getIdEmenda(){return IdEmenda;}
     public double getValor(){return valor;}
     public String getFuncao(){return funcao;}
     public Beneficiario getFavorecido(){return favorecido;}
}
