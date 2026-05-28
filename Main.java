import java.util.Scanner;

// Interface para ações personalizadas
interface acaoexecutar {
    void executar();
}

// Classe básica
class Marciano {

    public String responda(String frase) {

        frase = frase.trim();

        if (frase.isEmpty()) {
            return "Não me incomode";
        }

        if (frase.toLowerCase().contains("eu")) {
            return "A responsabilidade é sua";
        }

        boolean pergunta = frase.endsWith("?");

        boolean grito = false;

        String[] palavras = frase.split(" ");

        for (String palavra : palavras) {

            String limpa = palavra.replaceAll("[^a-zA-ZÀ-ÿ]", "");

            if (limpa.length() > 1 &&
                    limpa.equals(limpa.toUpperCase())) {

                grito = true;
                break;
            }
        }

        if (pergunta && grito) {
            return "Relaxa, eu sei o que estou fazendo!";
        }

        if (grito) {
            return "Opa! Calma aí!";
        }

        if (pergunta) {
            return "Certamente";
        }

        return "Tudo bem, como quiser";
    }
}

// Classe avançada
class MarcianoAvancado extends Marciano {

    public String responda(String operacao, double a, double b) {

        double resultado;

        switch (operacao.toLowerCase()) {

            case "some":
                resultado = a + b;
                break;

            case "subtraia":
                resultado = a - b;
                break;

            case "multiplique":
                resultado = a * b;
                break;

            case "divida":

                if (b == 0) {
                    return "Erro: divisão por zero";
                }

                resultado = a / b;
                break;

            default:
                return "Operação inválida";
        }

        return "Essa eu sei: " + resultado;
    }
}

// Classe premium
class MarcianoPremium extends MarcianoAvancado {

    private acaoexecutar acao;

    public MarcianoPremium(acaoexecutar acao) {
        this.acao = acao;
    }

    @Override
    public String responda(String frase) {

        if (frase.toLowerCase().contains("agir")) {

            System.out.println("Marciano: É pra já!");

            acao.executar();

            return "Ação executada!";
        }

        return super.responda(frase);
    }
}

// Classe principal
public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        acaoexecutar minhaAcao = new acaoexecutar() {

            @Override
            public void executar() {

                System.out.println("===========");
                System.out.println("Modo turbo ativado!");
                System.out.println("Sistema processado.");
                System.out.println("===========");
            }
        };

        MarcianoPremium robo =
                new MarcianoPremium(minhaAcao);

        System.out.println("=== ROBÔ MARCIANO PREMIUM ===");
        System.out.println("Digite FIM para sair.");

        while (true) {

            System.out.print("\nVocê: ");
            String frase = entrada.nextLine();

            if (frase.equalsIgnoreCase("FIM")) {
                System.out.println("Marciano: Até mais!");
                break;
            }

            // Operações matemáticas
            if (frase.equalsIgnoreCase("some") ||
                frase.equalsIgnoreCase("subtraia") ||
                frase.equalsIgnoreCase("multiplique") ||
                frase.equalsIgnoreCase("divida")) {

                System.out.print("Primeiro número: ");
                double n1 = entrada.nextDouble();

                System.out.print("Segundo número: ");
                double n2 = entrada.nextDouble();

                entrada.nextLine();

                System.out.println(
                    "Marciano: " +
                    robo.responda(frase, n1, n2)
                );

            } else {

                System.out.println(
                    "Marciano: " +
                    robo.responda(frase)
                );
            }
        }

        entrada.close();
    }
}