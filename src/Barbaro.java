public class Barbaro extends Personagem {
    private int furia = 0;
    Barbaro(String nome){
        super(nome);
        this.setVidainicial(70 + 10 * this.getNivel());
        this.setDefesa(4);
    }
    public int getFuria(){
        return furia;
    }
    @Override
    public int calcularDano(){
        if(getVida() < getMaxvida()/2){
            return 2*(getNivel()*2 + getFuria()*3);
        } else {
            return getNivel()*2 + getFuria()*3;
        }
    }
    @Override
    public String toString(){
        return super.toString()+"Furia: "+this.furia+"\n";
    }
    @Override
    protected void subir_nivel(){
        super.subir_nivel();
        if(this.furia < 10){
            this.furia+=2;
        }
        if(this.furia > 10){
            this.furia = 10;
        }
    }
}
