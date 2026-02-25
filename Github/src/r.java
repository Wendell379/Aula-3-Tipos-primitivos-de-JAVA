import java.util.Scanner;

public class r {
    void main() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Seu Nome");
        String nome = sc.nextLine();

        System.out.print("Sua Idade");
        int Idade = sc.nextInt();

        System.out.println("Seu Nome é" + nome);

        System.out.print("Sua Idade é" + Idade);
    }

}
