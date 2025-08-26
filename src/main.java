/*  
 * Julia Moreira Soares e Lara Vitória Souza Silva
 * Classe principal
 */

import java.util.InputMismatchException;
import java.util.Scanner;
public class main {
    public static void main(String[] args) throws Exception {
        int p1 = -1, p2 = -1;
        try(Scanner sc = new Scanner(System.in)){
            try{
                System.out.println("Escolha o primeiro personagem:");
                personagens();
                p1 = sc.nextInt();
                if(p1 == 0) return;
                do{
                    System.out.println("Escolha o segundo personagem:");
                    personagens();
                    p2 = sc.nextInt();
                }while (p2 == p1);
                if(p2 == 0) return;

                Personagem player1 = criaPersonagem(p1);
                Personagem player2 = criaPersonagem(p2);

                player1.exibirDados();
                player2.exibirDados();
            }catch(InputMismatchException ime){
                sc.next();
            }

        }
    }

    public static void personagens(){
        System.out.println("[0] - Sair\n[1] - Mario\n[2] - Peach\n[3] - Yoshi\n[4] - Bowser\n[5] - Luigi\n[6] - Donkey Kong");
    }

    public static Personagem criaPersonagem(int p){
        if(p ==1)
            return new Personagem("Mario", 4, 3, 3);
        else if (p == 2)
            return new Personagem("Peach", 5, 4, 2);
        else if (p == 3)
            return new Personagem("Yoshi", 2, 4, 3);
        else if (p == 4)
            return new Personagem("Bowser", 5, 2, 5 );
        else if (p ==5)
            return new Personagem("Luigi", 3, 4, 4);
        else if (p == 6)
            return new Personagem("Donkey Kong", 2, 2, 5);
        else
            return null;

    }
}
