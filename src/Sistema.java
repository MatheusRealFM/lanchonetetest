import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Sistema {
    private static List<Lanche> listaProdutos = new ArrayList<>();
    private static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int escolha;
        do {
            System.out.println("1 - Cadastrar produto\n"
                    + "2 - Editar\n"
                    + "3 - Excluir\n"
                    + "4 - Listar\n"
                    + "5 - Vender\n"
                    + "0 - Sair");
            escolha = entrada.nextInt();
            entrada.nextLine();

            switch (escolha) {
                case 1:
                    Lanche produto = new Lanche();
                    System.out.println("Digite o ID do produto: ");
                    int id = entrada.nextInt();
                    entrada.nextLine();

                    produto.setIdProduto(id);
                    System.out.println("Digite o nome do produto: ");
                    String nome = entrada.nextLine();
                    produto.setNomeProduto(nome);
                    System.out.println("Digite o valor do produto: ");
                    float valor = entrada.nextFloat();
                    entrada.nextLine();

                    produto.setValorProduto(valor);
                    System.out.println("Digite o caminho da imagem: ");
                    String origemArquivo = entrada.nextLine();

                    String pastaImagens = System.getProperty("user.home") + File.separator + "Documents" + File.separator + "ProdutosImagens" + File.separator;
                    File diretorio = new File(pastaImagens);
                    if (!diretorio.exists()) {
                        diretorio.mkdirs();
                    }

                    try {
                        Path origem = Path.of(origemArquivo);
                        String nomeArquivo = origem.getFileName().toString();
                        Path destino = Path.of(pastaImagens + nomeArquivo);

                        Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);

                        produto.setCaminhoImagem(destino.toString());

                        System.out.println("Imagem copiada para: " + destino);
                    } catch (IOException e) {
                        System.out.println("Erro ao copiar a imagem: " + e.getMessage());
                    }

                    listaProdutos.add(produto);
                    break;

                case 2:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para editar.");
                        break;
                    }

                    for (int i = 0; i < listaProdutos.size(); i++) {
                        Lanche p = listaProdutos.get(i);
                        System.out.println((i + 1) + " - " + p.getNomeProduto() + " (ID: " + p.getIdProduto() + ")");
                    }

                    System.out.println("Escolha o número do produto que deseja editar: ");
                    int indiceEdicao = entrada.nextInt() - 1;
                    entrada.nextLine();

                    if (indiceEdicao < 0 || indiceEdicao >= listaProdutos.size()) {
                        System.out.println("Opção inválida!");
                        break;
                    }

                    Lanche produtoEdicao = listaProdutos.get(indiceEdicao);

                    System.out.println("Digite o novo ID do produto: ");
                    int novoId = entrada.nextInt();
                    produtoEdicao.setIdProduto(novoId);
                    entrada.nextLine();

                    System.out.println("Digite o novo nome do produto: ");
                    String novoNome = entrada.nextLine();
                    produtoEdicao.setNomeProduto(novoNome);

                    System.out.println("Digite o novo valor do produto: ");
                    float novoValor = entrada.nextFloat();
                    produtoEdicao.setValorProduto(novoValor);
                    entrada.nextLine();

                    System.out.println("Produto atualizado com sucesso!");
                    break;

                case 3:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para excluir.");
                        break;
                    }

                    for (int i = 0; i < listaProdutos.size(); i++) {
                        Lanche p = listaProdutos.get(i);
                        System.out.println((i + 1) + " - " + p.getNomeProduto() + " (ID: " + p.getIdProduto() + ")");
                    }
                    System.out.println("Escolha o número do produto que deseja excluir: ");
                    int indiceExclusao = entrada.nextInt() - 1;
                    entrada.nextLine();

                    if (indiceExclusao < 0 || indiceExclusao >= listaProdutos.size()) {
                        System.out.println("Opção inválida!");
                        break;
                    }

                    Lanche removido = listaProdutos.remove(indiceExclusao);
                    System.out.println("Produto \"" + removido.getNomeProduto() + "\" removido com sucesso!");
                    break;

                case 4:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                        break;
                    }
                    for (int i = 0; i < listaProdutos.size(); i++) {
                        Lanche p = listaProdutos.get(i);
                        System.out.println((i + 1) + " - " + p.getNomeProduto() + " (ID: " + p.getIdProduto() + ")");
                    }
                    System.out.println("-------------------");
                    break;

                case 5:
                    if (listaProdutos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado para vender.");
                        break;
                    }

                    for (int i = 0; i < listaProdutos.size(); i++) {
                        Lanche p = listaProdutos.get(i);
                        System.out.printf("%d - %s (ID: %d) - R$ %.2f%n", (i + 1), p.getNomeProduto(), p.getIdProduto(), p.getValorProduto());
                    }

                    System.out.println("Escolha o número do produto que deseja vender: ");
                    int indiceVenda = entrada.nextInt() - 1;
                    entrada.nextLine();

                    if (indiceVenda < 0 || indiceVenda >= listaProdutos.size()) {
                        System.out.println("Opção inválida!");
                        break;
                    }

                    Lanche produtoVenda = listaProdutos.get(indiceVenda);
                    System.out.println("Quantas unidades deseja vender? ");
                    int quantidade = entrada.nextInt();
                    entrada.nextLine();

                    float totalVenda = produtoVenda.getValorProduto() * quantidade;
                    System.out.printf("Total: R$ %.2f%n", totalVenda);
                    System.out.println("-------------------");
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (escolha != 0);
    }
}