public class Teste {
    public static void main(String[] args) {
        System.out.println("Welcome to the Number Guessing Game!\r\n" + //
                        "I'm thinking of a number between 1 and 100.\r\n" + //
                        "You have 5 chances to guess the correct number.\r\n" + //
                        "Good luck!");

         int SECRETNUMBER = (int)(Math.random() * 100) + 1;
         
         int Tentativas = 0;
         System.out.println("Escolha a dificuldade:");
        System.out.println("facil");
        System.out.println("medio");
        System.out.println("dificil");

         String dificuldade = System.console().readLine();

         if (dificuldade.equalsIgnoreCase("facil")) {
             Tentativas = 10;
         } else if (dificuldade.equalsIgnoreCase("medio")) {
             Tentativas = 5;
         } else if (dificuldade.equalsIgnoreCase("dificil")) {
             Tentativas = 3;
         } else {
             System.out.println("Dificuldade inválida. Definindo para médio por padrão.");
             Tentativas = 5;
         }

         while (Tentativas > 0) {
             System.out.println("Você tem " + Tentativas + " tentativas restantes. Digite seu palpite:");
             int palpite = Integer.parseInt(System.console().readLine());

             if (palpite == SECRETNUMBER) {
                 System.out.println("Parabéns! Você acertou o número secreto!");
                 break;
             } else if (palpite < SECRETNUMBER) {
                 System.out.println("O número secreto é maior do que " + palpite + ".");
             } else {
                 System.out.println("O número secreto é menor do que " + palpite + ".");
             }

             Tentativas--;
         }

         if (Tentativas == 0) {
             System.out.println("Game Over! O número secreto era: " + SECRETNUMBER);
         }

         System.err.println("Obrigado por jogar! gostaria de jogar novamente? (sim/não)");
            String resposta = System.console().readLine();
            if (resposta.equalsIgnoreCase("sim")) {
                main(args); // Reinicia o jogo
            } else {
                System.out.println("Até a próxima!");
            }


    }
    
}
