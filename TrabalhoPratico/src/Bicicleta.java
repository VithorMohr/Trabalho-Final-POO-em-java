public class Bicicleta extends Veiculo {
    private String[] bicicleta;
    
   

    
    public Bicicleta(int id , int quantDeRodas){
        super(id, quantDeRodas);
        this.desenha();
        setPreco(999.90);  
    }
   



    public void imprimeDesenho(){
        for(int i =0; i<bicicleta.length; i++)
             System.out.print(bicicleta[i]);
    }
    public void imprimeDados(){
        super.imprimeDados();
        imprimeDesenho();
        System.out.printf("Valor da bicicleta: R$ %.2f.\n", getPreco());

    }


    public void desenha(){
        bicicleta = new String[3];
        bicicleta[0] = "   __o\n";
        bicicleta[1] = " _`\\<,_"+getId()+"\n";
        bicicleta[2] =  "(*)/ (*)\n\n";

    }
    


    
    public void mover(){
        if(verificaCalibragem() && getDistancia()<getGanhador()){
            String giroBicicleta = "  ";
            for(int i=0;i<bicicleta.length;i++){
                bicicleta[i] = giroBicicleta + bicicleta[i];
            }

        setDistancia(getDistancia()+2);
    }
        else if(getDistancia()>=getGanhador())
            System.out.printf("Parabens!!! O veiculo %d ganhou a corrida\n", getId());
        else
            System.out.printf("Nao foi possivel movimentar a bicicleta com o ID: %d\n", getId());
    

    }


}
