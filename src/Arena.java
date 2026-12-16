public class Arena {
    private Personagem lugares[] = new Personagem[10];
    private int total_de_dano = 0;
    private int pocoes_usadas = 0;
    private int derrotas_mago = 0, derrotas_arqueiro = 0, derrotas_guerreiro = 0, derrotas_barbaro = 0;
    public Personagem[] getArena() {
        return lugares;
    }
    public int getPocoesUsadas(){
        return pocoes_usadas;
    }
    public int getTotalDeDano(){
        return total_de_dano;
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
    public int cadastro(int classe, String nome, int afiliacao){
        if(busca(nome) == -1){
            for(int i = 0; i < 10; i++){
                if(lugares[i] == null){
                    switch(classe){
                        case 1:
                            lugares[i] = new Arqueiro(nome,afiliacao);
                        break;
                        case 2:
                            lugares[i] = new Barbaro(nome,afiliacao);
                        break;
                        case 3:
                            lugares[i] = new Guerreiro(nome,afiliacao);
                        break;
                        case 4:
                            lugares[i] = new Mago(nome,afiliacao);
                        break;
                    }
                    return i;
                }
            }
            return -1;
        } else {
            System.err.println("Nome ja cadastrado");
            return -1;
        }
    }
    public int busca(String nome){
        for(int i = 0; i < 10; i++){
            if(lugares[i] != null){
                if(lugares[i].getNome().equals(nome)){
                    return i;
                }
            }
        }
        return -1;
    }
    public void ataque(String nome_atacante, String nome_alvo){
        int atacante = busca(nome_atacante);
        int p_alvo = busca(nome_alvo);
        if(atacante == -1 || p_alvo == -1){
            System.err.println("Atacante ou alvo não encontrados");
            return;
        }
        if(atacante == p_alvo){
            System.err.println("Não pode atacar a si mesmo");
            return;
        }
        if(lugares[atacante].getAfilicao() == lugares[p_alvo].getAfilicao()){
            System.err.println("Não pode atacar alguem do mesmo lado!");
            return;
        }
        int dano = lugares[atacante].calcularDano();
        if(lugares[atacante].getNivel() > lugares[p_alvo].getNivel()){
            System.out.println("Golpe Crítico!");
            this.total_de_dano += lugares[p_alvo].receberDano(dano,true);
        } else {
            this.total_de_dano += lugares[p_alvo].receberDano(dano,false);
        }
        System.out.println("Atacante: ");
        System.out.println(lugares[atacante]);
        System.out.println("Alvo: ");
        System.out.println(lugares[p_alvo]);
        if(lugares[p_alvo].getVida() == 0){
            System.out.println(lugares[p_alvo].getNome()+" foi derrotado!");
            lugares[atacante].ganharExp(lugares[p_alvo].getNivel());
            if(lugares[p_alvo] instanceof Arqueiro){
                this.derrotas_arqueiro++;
            }
            if(lugares[p_alvo] instanceof Barbaro){
                this.derrotas_barbaro++;
            }
            if(lugares[p_alvo] instanceof Guerreiro){
                this.derrotas_guerreiro++;
            }
            if(lugares[p_alvo] instanceof Mago){
                this.derrotas_mago++;
            }
            lugares[p_alvo] = null;
        }
    }
    public void usarPocao(String nome){
        int p = busca(nome);
        if(p != -1){
            int a = lugares[p].curar(30);
            if(a == 0) pocoes_usadas++;
        } else {
            System.err.println("Personagem não encontrado!");
        }
    }
    public void ranking(){
        Personagem ranking[] = new Personagem[10];
        int k = 0;
        for(int i = 0; i < 10; i++){
            if(lugares[i] != null){
                ranking[k] = lugares[i];
                k++;
            }
        }
        for(int i = 0; i < k; i++){
            for(int j = 0; j < k-1-i; j++){
                if(ranking[j].getNivel() < ranking[j+1].getNivel()){
                    Personagem temp = ranking[j];
                    ranking[j] = ranking[j+1];
                    ranking[j+1] = temp;
                }
            }
        }
        for(int i = 0; i < k; i++){
            System.out.println(ranking[i]);
        }
    }
    public void listar(){
        for(int i = 0; i < 10; i++){
            if(lugares[i] != null){
                System.out.println((i+1)+"º - Personagem");
                System.out.println(lugares[i]);
            }
        }
    }
    public void dadosPersonagem(int p){
        if(lugares[p] != null){
            System.out.println(lugares[p]);
        }
    }
    public void relatorio(){
        System.out.println("===== Relatório da Arena =====");
        System.out.println("Dano total causado: "+total_de_dano);
        System.out.println("Arqueiros derrotados: "+derrotas_arqueiro);
        System.out.println("Barbaros derrotados: "+derrotas_barbaro);
        System.out.println("Guerreiros derrotados: "+derrotas_guerreiro);
        System.out.println("Magos derrotados: "+derrotas_mago);
        System.out.println("Combatentes ainda vivos: \n");
        for(int i = 0; i < 10; i++){
            if(lugares[i] != null){
                if(lugares[i].getVida() > 0){
                    System.out.println(lugares[i]);
                }
            }
        }
        System.out.println("Lugares livres na arena: ");
        for(int i = 0; i < 10; i++){
            if(lugares[i] == null){
                System.out.println((i+1)+"º lugar");
            }
        }
        int qtherois = 0;
        int qtviloes = 0;
        for(int i = 0; i < 10;i++){
            if(lugares[i] != null){
                if(lugares[i].getAfilicao() == 0){
                    qtviloes++;
                } else {
                    qtherois++;
                }
            }
        }
        System.out.print("Herois na arena: "+qtherois);
        System.out.print("Vilões na arena: "+qtviloes);
        System.out.println("Poções usadas: "+pocoes_usadas);
    }

}