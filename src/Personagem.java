public class Personagem {
    private String nome;
    private int nivel = 0, vida, vidaIncial, maxvida, defesa, exp = 0, maxexp = 0;
    Personagem(String nome){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido!");
        }
        subir_nivel();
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
    public int receberDano(int dano){
        if(dano < 0){
            this.vida--;
            return 1;
        }
        if(dano > vida){
            int dano_efetivo = this.vida;
            this.vida = 0;
            return dano_efetivo;
        }
        if(dano - this.defesa <=0){
            this.vida -= 1;
            return 1;
        } else {
            this.vida -= dano - this.defesa;
            return dano-this.defesa;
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
    public int atualizarVidamaxima(){
        this.maxvida = this.vidaIncial + 10 * this.nivel;
        return 0;
    }
    protected void subir_nivel(){
        this.nivel++;
        this.exp -= this.maxexp;
        this.maxexp = 20 + this.nivel * 10;
        atualizarVidamaxima();
    }
    public int ganharExp(int lvlenemy){
        if(lvlenemy < 1){
            return 1;
        }
        this.exp += 40 * lvlenemy;
        while(this.exp > this.maxexp){
            subir_nivel();
        }
        return 0;
    }
    public String toString(){
        return "Nome: "+this.nome+"\nNivel: "+this.nivel+" | Defesa: "+this.defesa+" | Vida: "+this.vida+"/"+this.maxvida+"\nExp: "+this.exp+"/"+this.maxexp+"\n";
    }
}
