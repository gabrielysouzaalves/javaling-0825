import java.util.Scanner;

public class man2 {
    public static void main(String[] args){
    //Calculo de IMC
        String nome;
        float peso, altura;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o nome para calcular o IMC: ");
        nome = entrada.next();
        System.out.println("Informe o peso: ");
        peso = entrada.nextFloat();
        System.out.println("Informe a altura: ");
        altura = entrada.nextFloat();

        float imc = peso/(altura*altura);
        String clas;
        if (imc < 18.5f ){
          clas = "o paciente esta abaixo do peso.";
        }
        else if(imc >= 18.5f && imc < 25.0f){
            clas = "o paciente esta com um  ótimo imc";
        }
        else if(imc >=25.0f &&  imc < 30.0f){
            clas = "o paciente esta acima do peso.";
        }
        else if(imc >= 30.0f){
           clas =  "o paciente esta com sobrepeso.";
        }
        else{
            clas = "não foi possível classificar.";
        }
        System.out.println("O paciente " + nome + " tem IMC = " + imc + " e está classificado como " + clas);
    }

}
