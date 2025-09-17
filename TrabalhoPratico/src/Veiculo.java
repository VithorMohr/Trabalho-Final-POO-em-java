import java.io.Serializable;

public abstract class Veiculo implements Serializable{
    private int quantDeRodas;
    private int id;
    private int distancia;
    private Roda[] rodas;
    private final int ganhador=120;
    private double preco;

    public Veiculo(int id, int quantDeRodas){
        this.id = id;
        this.distancia = 0;

        this.quantDeRodas = quantDeRodas;
        this.rodas= new Roda[quantDeRodas];
        for(int i=0; i<quantDeRodas; i++)
            rodas[i] = new Roda();
    }
    public int getId() {
        return id;
    }
    public int getGanhador() {
        return ganhador;
    }
    public int getDistancia() {
        return distancia;
    }
    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }
    public void setQuantDeRodas(int quantDeRodas) {
        this.quantDeRodas = quantDeRodas;
    }
    public int getQuantDeRodas() {
        return quantDeRodas;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    public void imprimeDados(){
    
       
        System.out.printf("ID: %d;\n", getId());
        System.out.printf("O veiculo ja andou %d km;\n", getDistancia());

        int i, x;
        for(i=0; i<quantDeRodas;i++){  
            x = i+1;
            System.out.println("O pneu "+0+x+ rodas[i].toString()+";");
                rodas[i].toString();
        }
    }

    public void calibraDescalibraPneu(int pneu, char calibra){
        rodas[pneu].calibrar(calibra);
    }
    public void calibraDescalibraPneu(char calibra){
        for(int i = 0; i<quantDeRodas; i++)
            rodas[i].calibrar(calibra);
    }
    public void imprimePista(){
       imprimeDesenho();
    }


    public boolean verificaCalibragem(){
        for(int i=0; i<quantDeRodas; i++){
           if(!rodas[i].getCalibragem())
                return false; 
        }
        return true; 
       
    }

    public abstract void mover();
    public abstract void desenha();
    public abstract void imprimeDesenho();
}
