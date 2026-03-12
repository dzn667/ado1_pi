import java.util.*;

public class ex2 {
    public static void main(String[] args){
    Scanner leia = new Scanner(System.in);

    int ano;

    System.out.println("Digite um ano: ");
    ano = leia.nextInt();

    if(ano % 4 == 0){
        System.out.println("O ano escolhido é bissexto!");
    } else {
        System.out.println("O ano escolhido não é bissexto");
}
}
}
