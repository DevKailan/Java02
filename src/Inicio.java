import java.util.ArrayList;
import java.util.Scanner;

public class Inicio {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 – Adicionar");
            System.out.println("2 – Listar");
            System.out.println("3 – Atualizar");
            System.out.println("4 – Remover");
            System.out.println("0 – Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // consome o ENTER

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    String nome = sc.nextLine();
                    nomes.add(nome);
                    System.out.println("-> Adicionado!");
                    break;

                case 2:
                    if (nomes.isEmpty()) {
                        System.out.println("Nenhum nome cadastrado.");
                    } else {
                        System.out.println("Lista de nomes:");
                        for (String n : nomes) {
                            System.out.println("- " + n);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nome antigo: ");
                    String antigo = sc.nextLine();
                    System.out.print("Nome novo: ");
                    String novo = sc.nextLine();
                    int idx = nomes.indexOf(antigo);
                    if (idx >= 0) {
                        nomes.set(idx, novo);
                        System.out.println("-> Atualizado!");
                    } else {
                        System.out.println("Nome não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Nome para remover: ");
                    String rem = sc.nextLine();
                    if (nomes.remove(rem)) {
                        System.out.println("-> Removido!");
                    } else {
                        System.out.println("Nome não existe.");
                    }
                    break;

                case 0:
                    System.out.println("Tchau!");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}