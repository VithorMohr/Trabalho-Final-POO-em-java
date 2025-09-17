public class Motocicleta extends VeiculoMotorizado implements  IPVA {
    private String[] motocicleta;
   
    public Motocicleta(int id, int quantDeRodas){
        super(id, quantDeRodas);
        this.desenha();
        setPreco(9999.00);
        calcularIPVA();
        setTamTanque(20);
        }

    public void imprimeDesenho(){
        for(int i =0; i<motocicleta.length; i++)
             System.out.print(motocicleta[i]);
    }
    public void imprimeDados(){
      super.imprimeDados();
      imprimeDesenho();
      System.out.printf("O preco da moto eh: R$ %.2f\n", getPreco());

    }

    public void desenha(){
        motocicleta = new String[3];
        motocicleta[0] = "      ,_oo\n";
        motocicleta[1] = " Oo.-/c-//::"+getId()+"\n";
        motocicleta[2] =  "   (_)'==(_)\n\n";
    }

   public void calcularIPVA(){
    setValorIPVA(cteMotocicleta*valorBase);
   }
    
    public void mover(){
        if(verificaCalibragem() && getIpva() && getTanque() >= getGastoMotocicleta() && getDistancia()<getGanhador()){
            String giroMotocicleta = "   ";
            for(int i=0;i<motocicleta.length;i++){
                motocicleta[i] = giroMotocicleta + motocicleta[i];
            }
        
            setDistancia(getDistancia()+3);
            setTanque(getTanque() -
             getGastoMotocicleta());
        }
            else if(getDistancia()>=getGanhador())
                System.out.printf("Parabens!!! O veiculo %d ganhou a corrida\n", getId());
            else
                System.out.printf("Nao foi possivel movimentar a moto com o ID: %d\n", getId());

        }
    }


