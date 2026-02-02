import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    private static ArrayList<String>  lista = new ArrayList<>();
    public static void main(String[] args) {
        String nome = "Lucas";
        String nome2 = "Vinicius";
        String nome3 = "Vitor";
        System.out.println("Hello, "+ nome +"!");
        System.out.printf("Hello, %s, %s and %s!\n",nome,nome2,nome3);

        int numero = 1;
        float numero2 = 2.5F;
        double numero3 = 2.9;
        long numero4 = 89_898_989L;

        System.out.printf("%.0f\n",numero3*numero4);

        boolean teste=true;

        if(teste){
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        if(numero>17){
            System.out.println("Maior de idade");
        } else if (numero>=12) {
            System.out.println("Adolescente");
        } else{
            System.out.println("Quiança");
        }

        switch (numero){
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            default:
                System.out.println("Opção inválida");
        }

        while(teste){
            System.out.println("Loop");
            break;
        }

        for(int i=0;i<=10;i++){
            System.out.println(i);
        }

        ArrayList<String>  lista = new ArrayList<>();
        lista.add(nome);
        lista.add(nome2);
        lista.add(nome3);
        lista.remove("Wendell");

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
//        String input = sc.nextLine();
//        lista.add(input);

        lista.add(sc.nextLine());

        imprimir(lista);

//        for(int i=0;i<= lista.size()-1;i++){
//            System.out.println(lista.get(i));
//        }


    }

    public static void imprimir(ArrayList<String> lista){
        for(String nomeLista : lista) {
            System.out.println(nomeLista);
        }
    }
}