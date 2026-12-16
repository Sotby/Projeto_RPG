    import java.util.Scanner;
    public class SistemaRPG {
        static Scanner entrada = new Scanner(System.in);
        static Arena arena = new Arena();
        private static void cadastro(){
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
            System.out.println("O personagem sera um (Heroi) ou um (Vilao)?");
            String afilicao_nome = entrada.nextLine();
            int afiliacao;
            if(afilicao_nome.equalsIgnoreCase("Heroi")){
                afiliacao = 1;
            } else if(afilicao_nome.equalsIgnoreCase("Vilao")){
                afiliacao = 0;
            } else {
                System.err.println("Afiliação inválida");
                return;
            }
            if(classe >= 1 && classe <= 4){
                int p = arena.cadastro(classe, nome,afiliacao);
                if(p != -1){
                    System.out.println("Personagem cadastrado na "+(p+1)+"ª posição");
                }
            } else {
                System.out.println("Classe inválida!");
            }
        }
        private static void listar(){
            System.out.println("\n=== PERSONAGENS NA ARENA ===");
            arena.listar();
        }
        private static  void buscar(){
            System.out.println("\n=== BUSCAR PERSONAGEM ===");
            System.out.print("Digite o nome: ");
            String nome = entrada.nextLine();
            int p = arena.busca(nome);
            if(p != -1){
                arena.dadosPersonagem(p);
            } else {
                System.err.println("Personagem não encontrado!");
            }
        } 
        private static void atacar(){
            System.out.println("\n=== ATAQUE ===");
            System.out.print("Nome do atacante: ");
            String atacante = entrada.nextLine();  
            System.out.print("Nome do alvo: ");
            String alvo = entrada.nextLine();  
            arena.ataque(atacante,alvo);
        }
        private static void relatorio(){
            System.out.println("\n=== RELATÓRIO DA BATALHA ===");
            arena.relatorio();
        }
        private static void curar(){
            System.out.println("Insira o nome do personagem: ");
            String nome = entrada.nextLine();
            arena.usarPocao(nome);
        }
        private static void ranking(){
            System.out.println("=== Ranking por nível ===");
            arena.ranking();
        }
        public static void main(String[] args) {
            int opcao;
            do {
                System.out.println("\n===== ARENA RPG =====");
                System.out.println("1 - Cadastrar personagem");
                System.out.println("2 - Listar personagens na arena");
                System.out.println("3 - Buscar personagem pelo nome");
                System.out.println("4 - Atacar");
                System.out.println("5 - Relatório da batalha");
                System.out.println("6 - Curar Personagem");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                opcao = entrada.nextInt();
                entrada.nextLine();
                switch(opcao){
                    case 1:
                        cadastro();    
                    break;
                    case 2:
                        listar();
                    break;
                    case 3:
                        buscar();
                    break;
                    case 4:
                        atacar();
                    break;
                    case 5:
                        relatorio();
                    break;
                    case 6:
                        curar();
                    break;
                    case 7:
                        ranking();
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
