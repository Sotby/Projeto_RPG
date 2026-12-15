import java.util.Scanner;

public class SistemaRPG {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Arena arena = new Arena();

        int opcao;

        do {
            System.out.println("\n===== ARENA RPG =====");
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Listar personagens na arena");
            System.out.println("3 - Buscar personagem pelo nome");
            System.out.println("4 - Atacar");
            System.out.println("5 - Relatório da batalha");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch(opcao){

                case 1:
                    System.out.println("\n=== CADASTRO ===");
                    System.out.println("1 - Arqueiro");
                    System.out.println("2 - Bárbaro");
                    System.out.println("3 - Guerreiro");
                    System.out.println("4 - Mago");
                    System.out.print("Escolha a classe: ");

                    int classe = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Digite o nome: ");
                    String nome = entrada.nextLine();

                    if(classe >= 1 && classe <= 4){
                        arena.cadastro(classe, nome);
                    } else {
                        System.out.println("Classe inválida!");
                    }
                    break;

                case 2:
                    System.out.println("\n=== PERSONAGENS NA ARENA ===");
                    arena.listar();
                    break;

                case 3:
                    System.out.println("\n=== BUSCAR PERSONAGEM ===");
                    System.out.print("Digite o nome: ");
                    nome = entrada.nextLine();

                    int posicao = arena.busca(nome);

                    if(posicao != -1){
                        System.out.println("Personagem encontrado!");
                        System.out.println("Lugar na arena: " + (posicao + 1));
                        System.out.println(arena.getArena()[posicao].toString());
                    } else {
                        System.out.println("Personagem não encontrado!");
                    }
                    break;

                case 4:
                    System.out.println("\n=== ATAQUE ===");

                    System.out.print("Nome do atacante: ");
                    String atacante = entrada.nextLine();

                    System.out.print("Nome do alvo: ");
                    String alvo = entrada.nextLine();

                    int p_atacante = arena.busca(atacante);

                    if(p_atacante != -1){
                        arena.ataque(p_atacante, alvo);
                    } else {
                        System.out.println("Atacante não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println("\n=== RELATÓRIO DA BATALHA ===");
                    arena.relatorio();
                    break;

                case 0:
                    System.out.println("Saindo do Arena RPG...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while(opcao != 0);

        entrada.close();
    }
}
