public class Esportivo extends VeiculoMotorizado implements IPVA {
    private String[] esportivo;

    public Esportivo(int id, int quantDeRodas){
        super(id,quantDeRodas);
        this.desenha();
        calcularIPVA();
        setPreco(120000.00);
        setTamTanque(60);
    }

    public void calcularIPVA(){
        setValorIPVA(cteEsportivo*valorBase);
    }

    public void imprimeDesenho(){
        for(int i =0; i<esportivo.length; i++)
             System.out.print(esportivo[i]);
    }
    
    public void imprimeDados(){
      
        super.imprimeDados();
        imprimeDesenho();
        System.out.printf("Valor do carro esportivo: R$ %.2f\n", getPreco());
           
        
    }

    public void desenha(){
        esportivo = new String[6];
        esportivo[0] = "            __         \n";
        esportivo[1] = "          ~( @\\ \\   \n";
        esportivo[2] =  "       _____]_[_/_>__   \n";
        esportivo[3] = "      / __ \\<>|  __ \\   "+getId()+"   \n";
        esportivo[4] ="OOoo=\\_/__\\_\\__|_/__\\_D     \n";
        esportivo[5] =  "       (__)      (__)    \n";

    }
 
    public void mover(){
        if(verificaCalibragem() && getIpva() &&  getTanque() >= getGastoEsportivo() && getDistancia()<getGanhador()){
            String giroEsportivo = "          ";
            for(int i=0;i<esportivo.length;i++){
                esportivo[i] = giroEsportivo + esportivo[i];
            }
        setDistancia(getDistancia()+10);
        setTanque(getTanque()-getGastoEsportivo());
        }
        else if(getDistancia()>=getGanhador())
            System.out.printf("Parabens!!! O veiculo %d ganhou a corrida\n", getId());
        else
            System.out.printf("Nao foi possivel movimentar o carro de passeio com o ID: %d\n", getId());

    }

}
