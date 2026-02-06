import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static String system;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);



        boolean estudaBem;
        boolean linkedinAtualizado;
        boolean curriculoPronto;

        int pontuacao = 0;





        do {
            System.out.println("Você tem estudado bem? (Seja na faculdade ou por fora)");
            System.out.println("Opção True - Sim");
            System.out.println("Opção False - Não");
            estudaBem = scanner.nextBoolean();
            if (estudaBem) {
                pontuacao += 50;
                System.out.println("Você tem o seu linkedIn atualizado?");
                System.out.println("Opção True - Sim");
                System.out.println("Opção False - Não");
                linkedinAtualizado = scanner.nextBoolean();

                if (linkedinAtualizado) {
                    System.out.println("Parabéns, próxima pergunta.");
                    System.out.println("Você tá com o seu curriculo pronto?");
                    System.out.println("Opção True - Sim");
                    System.out.println("Opção False - Não");
                    curriculoPronto = scanner.nextBoolean();
                    pontuacao += 25;

                } else {
                    System.out.println("Tudo bem, mas você tem que atualizar seu linkedIn");
                    System.out.println("Você tá com o seu curriculo pronto?");
                    System.out.println("Opção True - Sim");
                    System.out.println("Opção False - Não");

                    curriculoPronto = scanner.nextBoolean();

                }

                    if (curriculoPronto) {
                        pontuacao += 25;
                        System.out.println("Parabéns, você tá muito perto da sua vaga!");
                        System.out.println("Tem " + pontuacao + " de chance de conseguir sua vaga!");


                    } else {
                        System.out.println("Ok... Mas atualize seu curriculo, ele é importante!");
                        System.out.println("Você tem o total de " + pontuacao + "passar em uma vaga.");

                    }
                }else {
                System.out.println("Ótimo, continue estudando para melhorar ainda mais!");
                break;
            }


        } while (!estudaBem);




        scanner.close();


    }}
