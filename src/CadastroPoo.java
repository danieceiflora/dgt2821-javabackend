import java.util.Scanner;
import model.*;

public class CadastroPoo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
            PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
            int opcao;
            
            do {
                System.out.println("\n===============================");
                System.out.println("1 - Incluir Pessoa");
                System.out.println("2 - Alterar Pessoa");
                System.out.println("3 - Excluir Pessoa");
                System.out.println("4 - Buscar pelo Id");
                System.out.println("5 - Exibir Todos");
                System.out.println("6 - Persistir Dados");
                System.out.println("7 - Recuperar Dados");
                System.out.println("0 - Finalizar Programa");
                System.out.println("===============================");
                System.out.print("Opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa o buffer do teclado
                
                switch (opcao) {
                    case 1: // Incluir
                        System.out.print("Tipo (F - Física / J - Jurídica): ");
                        String tipo = scanner.nextLine().toUpperCase();
                        if (tipo.equals("F")) {
                            System.out.print("Digite o ID: ");
                            int id = scanner.nextInt(); scanner.nextLine();
                            System.out.print("Nome: ");
                            String nome = scanner.nextLine();
                            System.out.print("CPF: ");
                            String cpf = scanner.nextLine();
                            System.out.print("Idade: ");
                            int idade = scanner.nextInt();
                            repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
                        } else if (tipo.equals("J")) {
                            // Implementar fluxo análogo para Pessoa Jurídica
                        }
                        break;
                        
                    case 2: // Alterar
                        // Solicita ID, busca no repo correspondente, exibe atual, pede novos dados e atualiza.
                        break;
                        
                    case 3: // Excluir
                        // Pede tipo, ID e chama o método .excluir(id)
                        break;
                        
                    case 4: // Exibir por ID
                        // Busca pelo ID e invoca o método .exibir() se encontrar
                        break;
                        
                    case 5: // Exibir Todos
                        // Roda um foreach na lista obtida por obterTodos() chamando .exibir()
                        break;
                        
                    case 6: // Salvar (Tratar Exceções aqui)
                        System.out.print("Digite o prefixo do arquivo: ");
                        String prefixoSalvar = scanner.nextLine();
                        try {
                            repoFisica.persistir(prefixoSalvar + ".fisica.bin");
                            repoJuridica.persistir(prefixoSalvar + ".juridica.bin");
                            System.out.println("Dados salvos com sucesso.");
                        } catch (Exception e) {
                            System.out.println("Erro ao salvar: " + e.getMessage());
                        }
                        break;
                        
                    case 7: // Recuperar (Tratar Exceções aqui)
                        System.out.print("Digite o prefixo do arquivo: ");
                        String prefixoLer = scanner.nextLine();
                        try {
                            repoFisica.recuperar(prefixoLer + ".fisica.bin");
                            repoJuridica.recuperar(prefixoLer + ".juridica.bin");
                            System.out.println("Dados recuperados com sucesso.");
                        } catch (Exception e) {
                            System.out.println("Erro ao recuperar: " + e.getMessage());
                        }
                        break;
                        
                    case 0:
                        System.out.println("Sistema finalizado.");
                        break;
                        
                    default:
                        System.out.println("Opção inválida.");
                }
            } while (opcao != 0);
        }
    }
}