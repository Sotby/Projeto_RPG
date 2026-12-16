public class Personagem {
    private String nome, afilicao_nome;
    private int nivel = 0, vida, vidaIncial, maxvida, defesa, exp = 0, maxexp = 0, afiliacao;
    Personagem(String nome, int vidaIncial, int defesa, int afilicao){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if(setVidainicial(vidaIncial) == 1){
            throw new IllegalArgumentException("Vida inicial inválida!");
        }
        if(setDefesa(defesa) == 1){
            throw new IllegalArgumentException("Defesa inválida!");
        }
        if(setAfilicao(afilicao) == 1){
            throw new IllegalArgumentException("Afiliação inválida!");
        }
        subir_nivel();
    }
    public String getAfilicaoNome(){
        return afilicao_nome;
    }
    public int getAfilicao(){
        return afiliacao;
    }
    public int getMaxvida(){
        return maxvida;
    }
    public int getExp(){
        return exp;
    }
    public int getMaxexp(){
        return maxexp;
    }
    public String getNome() {
        return nome;
    }
    public int getNivel() {
        return nivel;
    }
    public int getVida() {
        return vida;
    }
    public int getVidaIncial() {
        return vidaIncial;
    }
    public int getDefesa() {
        return defesa;
    }
    public int setNome(String nome){
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setAfilicao(int afilicao){
        if(afilicao != 0 && afilicao != 1){
            return 1;
        }
        if(afilicao==1){
            afilicao_nome="Heroi";
        } else {
            afilicao_nome="Vilão";
        }
        this.afiliacao = afilicao;
        return 0;
    }
    public int receberDano(int dano, boolean critico){
        int dano_efetivo = dano - this.defesa;
        if(dano_efetivo <= 0){
            dano_efetivo = 1;
        }
        if(critico){
            dano_efetivo *= 2;
        } 
        if(dano_efetivo > vida){
            dano_efetivo = this.vida;
        }
        this.vida -= dano_efetivo;
        return dano_efetivo;
    }
    public int curar(int cura){
        if(cura < 0){
            System.err.println("Valor de cura inválido!");
            return 1;
        }
        if(this.vida == this.maxvida){
            System.out.println("A vida do personagem ja está cheia");
            return 1;
        }
        if(this.vida+cura > this.maxvida){
            this.vida = this.maxvida;
            return 0;
        } else {
            this.vida+=cura;
            return 0;
        }
    }
    public int calcularDano(){
        return 0;
    }
    public int setVida(int vida){
        if(vida < 0){
            return 1;
        }
        this.vida = vida;
        return 0;
    }
    public int setDefesa(int defesa){
        if(defesa < 0){
            return 1;
        }
        this.defesa = defesa;
        return 0;
    }
    public int setVidainicial(int vidaIncial){
        if(vidaIncial <= 0){
            return 1;
        }
        this.vidaIncial = vidaIncial;
        this.vida = this.vidaIncial;
        this.maxvida = this.vidaIncial;
        return 0;
    }
    public void atualizarVidamaxima(){
        this.maxvida = this.vidaIncial + 10 * this.nivel;
        this.vida = maxvida;
    }
    protected void subir_nivel(){
        if(this.nivel < 10){
            this.nivel++;
            this.exp -= this.maxexp;
            this.maxexp = 20 + this.nivel * 10;
            atualizarVidamaxima();
        }
    }
    public int ganharExp(int lvlenemy){
        if(lvlenemy < 1){
            return 1;
        }
        this.exp += 40 * lvlenemy;
        while(this.exp > this.maxexp && this.nivel < 10){
            subir_nivel();
        }
        return 0;
    }
    public String toString(){
        return "Nome: "+this.nome+" | Afiliação: "+afilicao_nome+"\nNivel: "+this.nivel+" | Defesa: "+this.defesa+" | Vida: "+this.vida+"/"+this.maxvida+"\nExp: "+this.exp+"/"+this.maxexp+"\n";
    }
}
