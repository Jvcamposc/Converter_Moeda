import java.util.Scanner;
import java.text.DecimalFormat;

public class ConversorDeMoedas {

    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Define um formato para os números decimais (duas casas)
        DecimalFormat df = new DecimalFormat("#.##");

        // --- Taxas de Câmbio Fictícias (Hardcoded) ---
        // Usamos valores baseados no seu exemplo para a lógica funcionar.
        // Ex: 100 USD = 486.65 BRL => 1 USD = 4.8665 BRL
        // Ex: 100 BRL = 20.54 USD => 1 BRL = 0.2054 USD
        double taxaUsdParaBrl = 4.8665;
        double taxaBrlParaUsd = 0.2054;
        double taxaEurParaBrl = 5.30;   // Valor fictício
        double taxaBrlParaEur = 0.188;  // Valor fictício
        double taxaUsdParaEur = 0.917;  // Valor fictício
        double taxaEurParaUsd = 1.09;   // Valor fictício
        // ----------------------------------------------

        // Loop principal do programa (continua até o usuário escolher "Sair")
        while (true) {
            // Exibe o menu de opções
            String menu = """
                    *************************************************
                    Seja bem-vindo(a) ao Conversor de Moedas!

                    Escolha uma das opções abaixo:
                    1) Dólar (USD) => Real (BRL)
                    2) Real (BRL) => Dólar (USD)
                    3) Euro (EUR) => Real (BRL)
                    4) Real (BRL) => Euro (EUR)
                    5) Dólar (USD) => Euro (EUR)
                    6) Euro (EUR) => Dólar (USD)
                    7) Sair

                    Digite a opção desejada:
                    *************************************************
                    """;
            System.out.println(menu);

            // Lê a opção do usuário
            int opcao;
            // Validação simples para garantir que é um número
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Opção inválida! Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
                continue;       // Volta ao início do loop
            }

            // Opção 7: Sair
            if (opcao == 7) {
                System.out.println("Obrigado por usar o conversor. Encerrando o programa...");
                break; // Encerra o loop while(true)
            }

            // Verifica se a opção é válida (entre 1 e 6)
            if (opcao < 1 || opcao > 6) {
                System.out.println("Opção inválida! Escolha um número entre 1 e 7.");
                continue; // Volta ao início do loop
            }

            // Pede o valor a ser convertido
            System.out.print("Digite o valor que deseja converter: ");
            double valorParaConverter;
            
            // Validação simples para garantir que é um número
            if (scanner.hasNextDouble()) {
                valorParaConverter = scanner.nextDouble();
            } else {
                System.out.println("Valor inválido! Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
                continue;       // Volta ao início do loop
            }


            double valorConvertido = 0;
            String moedaOrigem = "";
            String moedaDestino = "";

            // Executa a conversão baseada na opção escolhida
            switch (opcao) {
                case 1: // USD -> BRL
                    valorConvertido = valorParaConverter * taxaUsdParaBrl;
                    moedaOrigem = "USD";
                    moedaDestino = "BRL";
                    break;
                case 2: // BRL -> USD
                    valorConvertido = valorParaConverter * taxaBrlParaUsd;
                    moedaOrigem = "BRL";
                    moedaDestino = "USD";
                    break;
                case 3: // EUR -> BRL
                    valorConvertido = valorParaConverter * taxaEurParaBrl;
                    moedaOrigem = "EUR";
                    moedaDestino = "BRL";
                    break;
                case 4: // BRL -> EUR
                    valorConvertido = valorParaConverter * taxaBrlParaEur;
                    moedaOrigem = "BRL";
                    moedaDestino = "EUR";
                    break;
                case 5: // USD -> EUR
                    valorConvertido = valorParaConverter * taxaUsdParaEur;
                    moedaOrigem = "USD";
                    moedaDestino = "EUR";
                    break;
                case 6: // EUR -> USD
                    valorConvertido = valorParaConverter * taxaEurParaUsd;
                    moedaOrigem = "EUR";
                    moedaDestino = "USD";
                    break;
            }

            // Exibe o resultado formatado, assim como no exemplo
            System.out.println("-------------------------------------------------");
            System.out.println("Valor a converter: " + df.format(valorParaConverter) + " " + moedaOrigem);
            System.out.println("Valor convertido:  " + df.format(valorConvertido) + " " + moedaDestino);
            System.out.println("-------------------------------------------------");
            
            // Pausa para o usuário ver o resultado antes de voltar ao menu
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine(); // Consome a nova linha pendente do nextDouble()
            scanner.nextLine(); // Aguarda o usuário pressionar Enter
        }

        // Fecha o scanner ao sair do programa
        scanner.close();
    }
}