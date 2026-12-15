public class Guerreiro extends Personagem {
    private int forca = 0;
    Guerreiro(String nome){
        super(nome);
        this.setVidainicial(60 + 10*this.getNivel());
        this.setDefesa(8);
    }
    public int getForca(){
        return forca;
    }
    @Override
    public int calcularDano(){
        return getNivel()*2 + getForca()*3;
    }
    @Override
    public String toString(){
        return super.toString()+"Força: "+this.forca+"\n";
    }
    @Override
    protected void subir_nivel(){
        super.subir_nivel();
        if(this.forca < 10){
            this.forca+=2;
        }
        if(this.forca > 10){
            this.forca = 10;
        }
    }
}
