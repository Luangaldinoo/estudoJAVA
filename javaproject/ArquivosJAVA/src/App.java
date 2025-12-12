import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
      Locale.setDefault(Locale.US);
      Scanner novo = new Scanner(System.in);

      int codigo;
      double total;
      int qntd;
     double preco;

   System.out.println("-------------------------------------------------");      
 System.out.println("CODIGO   ESPECIFICACAO        PRECO");
    System.out.println("-------------------------------------------------");   
        System.out.println("1        Cachorro Quente      R$ 4.00");
        System.out.println("2        X-Salada             R$ 4.50");
        System.out.println("3        X-Bacon              R$ 5.00");
        System.out.println("4        Torrada simples      R$ 2.00");
        System.out.println("5        Refrigerante         R$ 1.50");
   System.out.println("-------------------------------------------------");   


   System.out.println("Digite o codigo do produto:   ");   
   codigo = novo.nextInt();

 System.out.println("Digite a quantidade que voce quer:   ");   
   qntd = novo.nextInt();


if(codigo == 1 ){
  preco = 4.00;
 total = preco * qntd;
 System.out.printf("Total: R$ %.2f\n", total);
} 

else if(codigo == 2){

  preco = 4.50;
 total = preco * qntd;
 System.out.printf("Total: R$ %.2f\n", total);

}

else if(codigo == 3){

  preco = 5.00;
 total = preco * qntd;
 System.out.printf("Total: R$ %.2f\n", total);

}

else if(codigo == 4){

  preco = 2.00;
 total = preco * qntd;
 System.out.printf("Total: R$ %.2f\n", total);

} else if(codigo == 5) {

  preco = 1.50;
 total = preco * qntd;
 System.out.printf("Total: R$ %.2f\n", total);

} else{

   System.out.println("VALOR INVALIDO! ");   
}

  novo.close();
    }
}
