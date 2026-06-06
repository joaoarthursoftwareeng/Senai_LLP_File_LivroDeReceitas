import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print(">>>>Receita: ");
        String nomeReceita = scanner.nextLine().trim();

        Receita receita = new Receita(nomeReceita);

        while (true) {
            System.out.print(">>>>Ingrediente: ");
            String descricao = scanner.nextLine().trim();

            if (descricao.isEmpty()) {
                break;
            }

            System.out.print(">>>>Quantidade: ");
            String quantidade = scanner.nextLine().trim();

            receita.adicionarIngrediente(new Ingrediente(descricao, quantidade));
        }

        int numeroPasso = 1;
        while (true) {
            System.out.print(">>>>Passo " + numeroPasso + ": ");
            String passo = scanner.nextLine().trim();

            if (passo.isEmpty()) {
                break;
            }

            receita.adicionarPasso(passo);
            numeroPasso++;
        }

        receita.imprimir();

        String nomeArquivo = nomeReceita.replaceAll("[^a-zA-Z0-9áéíóúãõâêîôûàèìòùç ]", "").trim() + ".txt";

        try (FileWriter fw = new FileWriter(nomeArquivo)) {
            fw.write(receita.gerarConteudoArquivo());
            System.out.println("Receita salva em: " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }

        scanner.close();
    }
}
