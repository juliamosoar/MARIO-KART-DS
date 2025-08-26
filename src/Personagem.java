/*  
 * Julia Moreira Soares e Lara Vitória Souza Silva
 * TAD de personagem
 */
public class Personagem{    
    private String nome;
    private int velocidade;
    private int manobrabilidade;
    private int poder;

    public Personagem(String nome, int velocidade, int manobrabilidade, int poder){
        this.nome = nome;
        this.velocidade = velocidade;
        this.manobrabilidade = manobrabilidade;
        this.poder = poder;
    }

    public void exibirDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Velocidade: " + velocidade);
        System.out.println("Manobrabilidade: " + manobrabilidade);
        System.out.println("Poder: " + poder);
    
    }

}