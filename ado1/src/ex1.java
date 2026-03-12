import java.util.*;
public class ex1 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        float compra, desconto20, desconto15;

        System.out.println("Digite o valor da compra: ");
        compra = leia.nextFloat();

        desconto20 = compra - (compra * 0.20f);
        desconto15 = compra - (compra * 0.15f);

        if(compra >= 300){
            System.out.println("O valor da compra foi" + desconto20 + "R$");
        }else{
            System.out.println("O valor da compra foi " + desconto15 + "R$");
        }
    }
}

// DUPLA : DANIEL HENRIQUE MONTEIRO DE TOLEDO ALVES E PEDRO HERNANDES AGUIAR