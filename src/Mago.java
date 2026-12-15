public class Mago extends Personagem {
    private int poderMagico = 0;
    Mago(String nome){
        super(nome);
        this.setVidainicial(40 + 10 * this.getNivel());
        this.setDefesa(3);
    }
    public int getPoderMagico(){
        return poderMagico;
    }
    @Override
    public int calcularDano(){
        return getNivel()*2 + getPoderMagico()*4;
    }

    @Override
    public String toString(){
        return super.toString()+"Poder Magico: "+this.poderMagico+"\n";
    }
    @Override
    protected void subir_nivel(){
        super.subir_nivel();
        if(this.poderMagico < 10){
            this.poderMagico+=2;
        }
        if(this.poderMagico > 10){
            this.poderMagico = 10;
        }
    }
}
