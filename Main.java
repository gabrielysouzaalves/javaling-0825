import java.util.Scanner;

//Todo programa Java começa definindo uma classe
public class Main {
    // definição da função main, executada quando o programa roda
    public static void main(String[] args){
   //comando de sáida - a função println pertence a classe System
        System.out.println("Hello world!");
        System.out.println("Bom dia Brasil!");

        // Java é fortemente tipado (float, char, int, double. boolean)
        //Declara variável e atribui um valor a ela
        char letra ='A';
        float nota = 6.5f;
        int idade = 19;
        boolean resposta = true;
        String nome = "Murilo";

       // exibe os dados das variáveis ao usuário.
        System.out.println("Letra: " + letra + "\nNota " + nota + "\nIdade: " + idade +"\nResposta: " + resposta + "\nNome: " + nome);

        // Comando de entrada
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma nota: ");
        float nota1 = entrada.nextFloat();
        System.out.println("Digite o valor da outra nota: ");
        float nota2 = entrada.nextFloat();
        System.out.println("Digite o nome do aluno: ");
        String nome1 = entrada.next();
        // calcula a soma das notas

        float soma = nota1 + nota2;
        float media = soma/2;
        System.out.println("A soma das notas do aluno "+ nome1 + " é de " + soma + " e a media das notas são " + media);


       // Exercicio
      System.out.println("Digite o nome do funcionário: ");
      String funcio = entrada.next();
      System.out.println("Digite a quantidade de horas trabalhadas pelo funcionario: ");
      float horas = entrada.nextFloat();
      System.out.println("Digite o valor que o funcionário ganha por hora: ");
      float valor = entrada.nextFloat();
      float salario = horas*valor;
        System.out.println("O funcionário "+funcio+ " trabalhou " + horas + " e receberá R$ " + salario + ".");
    }
}