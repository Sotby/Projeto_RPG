public class Arena {
    private Personagem arena[] = new Personagem[10];
    private int n_personagens = 0;
    private int total_de_dano = 0;
    private int derrotas_mago = 0, derrotas_arqueiro = 0, derrotas_guerreiro = 0, derrotas_barbaro = 0;
    public Personagem[] getArena() {
        return arena;
    }
    public int getN_personagens() {
        return n_personagens;
    }
    public int getDerrotas_mago() {
        return derrotas_mago;
    }
    public int getDerrotas_arqueiro() {
        return derrotas_arqueiro;
    }
    public int getDerrotas_guerreiro() {
        return derrotas_guerreiro;
    }
    public int getDerrotas_barbaro() {
        return derrotas_barbaro;
    }
    public void cadastro(int classe, String nome){
        if(busca(nome) == -1){
            if(n_personagens < arena.length){
                switch(classe){
                    case 1:
                        arena[n_personagens] = new Arqueiro(nome);
                    break;
                    case 2:
                        arena[n_personagens] = new Barbaro(nome);
                    break;
                    case 3:
                        arena[n_personagens] = new Guerreiro(nome);
                    break;
                    case 4:
                        arena[n_personagens] = new Mago(nome);
                    break;
                }
                n_personagens++;
            } else {
                System.err.println("Arena Lotada");
            }
        } else {
            System.err.println("Nome ja cadastrado");
        }
    }
    public int busca(String nome){
        for(int i = 0; i < n_personagens; i++){
            if(arena[i].getNome().equals(nome)){
                return i;
            }
        }
        return -1;
    }
    public void ataque(int atacante, String nome){
        int p_alvo = busca(nome);
        if(p_alvo == -1){
            if(atacante != p_alvo){
                int dano = arena[atacante].calcularDano();
                this.total_de_dano += arena[p_alvo].receberDano(dano);
                if(arena[p_alvo].getVida() == 0){
                    arena[atacante].ganharExp(arena[p_alvo].getNivel());
                    if(arena[p_alvo] instanceof Arqueiro){
                        this.derrotas_arqueiro++;
                    }
                    if(arena[p_alvo] instanceof Barbaro){
                        this.derrotas_barbaro++;
                    }
                    if(arena[p_alvo] instanceof Guerreiro){
                        this.derrotas_guerreiro++;
                    }
                    if(arena[p_alvo] instanceof Mago){
                        this.derrotas_mago++;
                    }
                }
            } else {
                System.err.println("Não pode atacar a si mesmo!");
            }
        } else {
            System.err.println("Personagem não encontrado");
        }
    }
    public void listar(){
        for(int i = 0; i < n_personagens; i++){
            System.out.println((i+1)+"º - Personagem");
            arena[i].toString();
        }
    }
    public void relatorio(){
        int p = 0;
        for(int i = 1; i < n_personagens; i++){
            if(arena[i].getNivel()> arena[p].getNivel()){
                p = i;
            }
        }
        int derrotados = derrotas_arqueiro+derrotas_barbaro+derrotas_guerreiro+derrotas_mago;
        System.out.println("Personagem ainda vivos: "+(n_personagens-derrotados));
        System.out.println("Personagens derrotados: "+derrotados);
        System.out.println("Personagem de nivel mais alto: \n"+arena[p].toString());
    }

}
