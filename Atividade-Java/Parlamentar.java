import java.util.HashMap;

public class Parlamentar {
    private String nome; 
    private String partido; 
    private String estado;
    private int IdAutor;
    private HashMap<String, Emendas> emendas;

    public Parlamentar(String nome,String estado, String partido, int IdAutor){
        this.nome = nome;
        this.partido = partido;
        this.IdAutor = IdAutor;
        this.estado = estado;
        this.emendas = new HashMap<>();
    }


    public void setEmenda(Emendas emenda){
       emendas.put(emenda.getIdEmenda(), emenda);
    }
    public String getNome(){
        return nome;
    }

    
    public String getPartido(){
        return partido;
    }

    
    public int getIdAutor(){
        return IdAutor;
    }


    public void imprimirEmenda(){
        System.out.println("Parlamentear: " + nome + "-" + partido);
        for(Emendas e : emendas.values()){
            System.out.println("Emenda: " + e.getIdEmenda() + "valor: " + e.getValor() + "Função: " + e.getFuncao() + "Beneficiario: " + e.getFavorecido().getNome());
        }
    }
}



