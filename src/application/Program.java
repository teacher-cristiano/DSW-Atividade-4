package application;


import entities.Circulo;
import entities.Figura;
import entities.Retangulo;
import enums.Cor;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Figura> lista = new ArrayList<>();

        System.out.print("Entre com o número de figuras: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++){
            System.out.println("\nFigura #" + i + " dados:");
            System.out.print("Retângulo ou círculo (r/c)? ");
            char f = sc.next().charAt(0);


            if(f == 'r'){
                String nome = "Retângulo";
                System.out.println("Escolha a cor do " + nome + ": (PRETO, AZUL, VERMELHO): ");
                Cor cor = Cor.valueOf(sc.next());
                System.out.print("Digite o valor da largura do " + nome + ": ");
                double largura = sc.nextDouble();
                System.out.print("Digite o valor da altura do " + nome + ": ");
                double altura = sc.nextDouble();

                lista.add(new Retangulo(cor, nome, largura, altura));


            }else{
                String nome = "Círculo";
                System.out.println("Escolha a cor do " + nome + ": (PRETO, AZUL, VERMELHO): ");
                Cor cor = Cor.valueOf(sc.next());
                System.out.print("Digite o valor do raio do " + nome + ": " );
                double raio = sc.nextDouble();

                lista.add(new Circulo(cor, nome, raio));
            }
        }

        System.out.println("\nValores das figuras escolhidas: ");
        for (Figura figura : lista){
            System.out.println( figura.getNome() + " = " + String.format("%.2f", figura.area()));
        }

        sc.close();
    }
}
