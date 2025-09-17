public class CarroPasseio extends VeiculoMotorizado implements IPVA{
    private String[] carroPasseio;
 
    public CarroPasseio(int id, int quantDeRodas){
        super(id, quantDeRodas);
        this.desenha();
        calcularIPVA();
        setPreco(34999.00);
        setTamTanque(40);
    }
    

    public void calcularIPVA(){
        setValorIPVA(cteCarroPasseio*valorBase);
    }

    public void imprimeDesenho(){
        for(int i =0; i<carroPasseio.length; i++)
             System.out.print(carroPasseio[i]);
    }
    public void imprimeDados(){
        super.imprimeDados();
        imprimeDesenho();
        System.out.printf("Valor do carro de passeio: R$ %.2f\n", getPreco());
       
    }



    public void desenha(){
        carroPasseio = new String[4];
        carroPasseio[0] = "     ______\n";
        carroPasseio[1] = "    /|_||_\\`.__\n";
        carroPasseio[2] =  "   (   _    _ _\\"+getId()+" \n";
        carroPasseio[3] =  "Ooo=`-(_)--(_)-'\n\n";

    }


    
    public void mover(){
        if(verificaCalibragem() && getIpva() && getTanque() >= getGastoCarroPasseio() && getDistancia()<getGanhador()){
            String giroCarroPasseio = "     ";
            for(int i=0;i<carroPasseio.length;i++){
                carroPasseio[i] = giroCarroPasseio + carroPasseio[i];
            }
        
            setDistancia(getDistancia()+5);
            setTanque(getTanque()-getGastoCarroPasseio());
        }
            else if(getDistancia()>=getGanhador())
                System.out.printf("Parabens!!! O veiculo %d ganhou a corrida\n", getId());
            else
                System.out.printf("Nao foi possivel movimentar o carro de passeio com o ID: %d\n", getId());
        
        }

 }







