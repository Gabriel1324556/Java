import java.util.Scanner;

public class celular{
    public static void main(String[] args) {
    // Inicializa o objeto Scanner para leitura de entrada
    Scanner scanner = new Scanner(System.in);

    // DeclaraÃ§Ã£o de variÃ¡veis locais
    boolean celular = false; 
    String modelo;
    String marca;
    short ano_lancamento;
    int bateria;
    float tamanho_tela;
    int resolucao_da_tela;
    int resolucao_da_tela2;

    System.out.println("--- Cadastro de Celular ---");

    // Pergunta e lÃª a marca e o modelo
    System.out.print("Digite a marca do celular: ");
    marca = scanner.nextLine(); // Usa nextLine para permitir espaÃ§os

    System.out.print("Digite o modelo do celular: ");
    modelo = scanner.nextLine(); 

    // Exemplo de leitura de outros tipos de dados
    System.out.print("Digite o ano de lançamento (ex: 2023): ");
    ano_lancamento = scanner.nextShort(); // LÃª um short

    System.out.print("Digite a capacidade da bateria em mAh (ex: 5000): ");
    bateria = scanner.nextInt(); // LÃª um int

    System.out.print("Digite o tamanho da tela em polegadas (ex: 6.5): ");
    tamanho_tela = scanner.nextFloat(); // LÃª um float
    System.out.print("Digite a resolução da tela em pixels altura (ex: 1080): ");
    resolucao_da_tela = scanner.nextInt();
    System.out.print("Digite a resolução da tela em pixels largura (ex: 1920):");
    resolucao_da_tela2 = scanner.nextInt();// LÃª um int
    celular = true; // Define o celular como cadastrado

    // Exibe os dados coletados
    System.out.println("\n--- Dados Salvos ---");
    System.out.println("Celular Cadastrado: " + (celular ? "Sim" : "NÃ£o"));
    System.out.println("Marca: " + marca);
    System.out.println("Modelo: " + modelo);
    System.out.println("Ano de Lançamento: " + ano_lancamento);System.out.println("Bateria: " + bateria + " mAh");
    System.out.println("Tamanho da Tela: " + tamanho_tela + " polegadas");
    System.out.println("Resolução da Tela: " + resolucao_da_tela + "por" + resolucao_da_tela2 + " pixels");
    // Fecha o objeto Scanner para liberar recursos (boa prÃ¡tica)
    scanner.close();
}
}

                                                                                                                                                                                                                                                                                                                        