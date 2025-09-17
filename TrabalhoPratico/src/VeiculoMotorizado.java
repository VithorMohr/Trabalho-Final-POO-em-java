import java.util.Random;


public abstract class VeiculoMotorizado extends Veiculo {
    private final float gastoMotocicleta = 0.25f;
    private final float gastoCarroPasseio = 0.75f;
    private final float gastoEsportivo = 2.3f;
    private float tanque;
    private double valorIPVA;
    private boolean ipva;
    private float TamTanque;
    
    public VeiculoMotorizado(int id, int quantDeRodas){
        super(id, quantDeRodas);
        this.tanque = 2.5f;
        Random ipva = new Random();
        this.ipva = ipva.nextBoolean();
    }
    public float getTanque() {
        return tanque;
    }
    public boolean getIpva(){
        return ipva;
    }
    public void pagaIpva(){
        ipva = true;
    }
    public void setTanque(float tanque) {
        this.tanque = tanque;
    }
    public void setTamTanque(float TamTanque){
        this.TamTanque = TamTanque;
    }
   public float getTamTanque() {
        return TamTanque;
    }

    public final float getGastoCarroPasseio() {
        return gastoCarroPasseio;
    }
    public final float getGastoEsportivo() {
        return gastoEsportivo;
    }
    public final float getGastoMotocicleta() {
        return gastoMotocicleta;
    }


    public double getValorIPVA() {
        return valorIPVA;
    }


    public void setValorIPVA(double valorIPVA) {
        this.valorIPVA = valorIPVA;
    }

    public void abastecer(float gasolina){
        if(gasolina>=0){
            if(getTanque()+gasolina <= getTamTanque())
                setTanque(getTanque()+gasolina);
            else{
                setTanque(getTamTanque());
                System.out.printf("Tanque cheio!(%.2f litros)\n", getTamTanque());
            }
            System.out.printf("Tanque Abstacido com sucesso! (%.2f litros)\n", getTanque());
        }
        else{
            if(getTanque()+gasolina >= 0)
                 setTanque(getTanque()+gasolina);
            else{
                setTanque(0);
                System.out.println("Tanque vazio!");
            }
            System.out.printf("Tanque Desabstacido com sucesso!(%.2f litros)\n", getTanque());
        }
    }

    public void imprimeDados(){
        super.imprimeDados();
        System.out.printf("O tanque tem %.2f Litros\n", getTanque());
        
        if(getIpva())
             System.out.println("O ipva esta pago.");
        else{
            System.out.println("O ipva nao esta pago.");
            System.out.printf("O valor de IPVA a ser pago eh: R$ %.2f\n", getValorIPVA());
        }
    } 
}