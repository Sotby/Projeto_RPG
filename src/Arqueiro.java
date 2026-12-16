public class Arqueiro extends Personagem {
    private int precisao = 2;
    Arqueiro(String nome,int afiliacao){
        super(nome,50,5,afiliacao);
    }
    public int getPrecisao(){
        return precisao;
    }
    @Override
    public int calcularDano(){
        return getNivel()*3 + getPrecisao()*3;
    }
    @Override
    public String toString(){
        return super.toString()+"Precisão: "+this.precisao+"\n";
    }
    @Override
    protected void subir_nivel(){
        super.subir_nivel();
        if(this.precisao < 10){
            this.precisao+=2;
        }
        if(this.precisao > 10){
            this.precisao = 10;
        }
    }
}
