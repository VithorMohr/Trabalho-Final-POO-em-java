import java.util.Random;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Simulador{

    private Veiculo[] veiculos;
    private static int qtideVeiculos;
    private int[] arrayId = new int[20];
    private int tam=0;

    public Simulador(){
        this.veiculos = new Veiculo[20];
        Simulador.qtideVeiculos = 0;
    }
    public void IncluirVeiculo(char opcao){
        if(getQtideVeiculos()<veiculos.length){
            switch (opcao){
                case 'B':
                case 'b':
                        veiculos[qtideVeiculos] = new Bicicleta(gerarId(), 2);
                        setQtideVeiculos(getQtideVeiculos()+1);
                        System.out.println("Bicicleta adicionada com sucesso!");
                break;
                case 'M':
                case 'm':
                    veiculos[qtideVeiculos] = new Motocicleta(gerarId(), 2);
                    setQtideVeiculos(getQtideVeiculos()+1);
                    System.out.println("Motocicleta adicionada com sucesso!");
                break;
                case 'C':
                case 'c':
                    veiculos[qtideVeiculos] = new CarroPasseio(gerarId(), 4);
                    setQtideVeiculos(getQtideVeiculos()+1);
                    System.out.println("Carro de passeio adicionado com sucesso!");
                break;
                case 'E':
                case 'e':
                    veiculos[qtideVeiculos] = new Esportivo(gerarId(), 4);
                    setQtideVeiculos(getQtideVeiculos()+1);
                    System.out.println("Carro Esportivo adicionado com sucesso!");
                break;
                default:{
                    System.out.println("Erro em adicionar outro veiculo.");
                    System.out.println("Opcao selecionada para o tipo de viculo invalida.");
                }
            }
        
         }
        else
            System.out.println("O limite de veiculos na carrida foi excedido.");
 
    }



    public static int getQtideVeiculos(){
        return qtideVeiculos;
    }
    public void setQtideVeiculos(int qtideVeiculos) {
        Simulador.qtideVeiculos = qtideVeiculos;
    }
    public int gerarId(){
        int i,  id;
        Random ale = new Random();
        
        id = ale.nextInt(89)+10;
        for(i=0; i<tam;i++){
            if(arrayId[i] == id){
                id = ale.nextInt(89)+10;
                i=0;
            }
        }
        arrayId[tam] = id;
        tam++;
        return id;
    }
    public boolean validaLetra(char letra){
        if((letra>=65 && letra<=90)|| (letra>=97 && letra<=122)){
            return true;
            
        }
        else{
            System.out.println("Voce ta cego(a)? nao viu que eh para selecionar um caracter?");
            return false;
        }

    }
    public boolean validaPneu(int id, int pneu){
        if(pneu <= veiculos[posicaoV(id)].getQuantDeRodas() && pneu >=1)
             return true;
        else{
            System.out.println("Nao existe esse pneu no veiculo.\nDigite novamente");
             return false;
        }
    }

    public boolean validaCalibra(char calibra){
        if(calibra == '1' || calibra == '2'){
            return true;

        }
        else{
            System.out.println("Opcao para calibrar/descalibrar invalida!\nDigite novamente");
            return false;
        }
    }
    
    public boolean existeVeiculos(){
        if(getQtideVeiculos()>0)
            return true;
        else{
            System.out.println("Nao existem veiculos participando da corrida!");
            System.out.println("Por favor adicione veiculos primeiro.");
            return false;
        }
    
    }
        public boolean existeTipoVeiculo(char tipo){

            switch(tipo){
                case 'b':
                case 'B':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Bicicleta )
                        return true;
                }
                break;
                case 'm':
                case 'M':
                    for(int i=0; i<getQtideVeiculos(); i++){  
                        if(veiculos[i] instanceof Motocicleta)
                            return true;
                    }
                break;
                case 'c':
                case 'C':
                    for(int i=0; i<getQtideVeiculos(); i++){  
                        if(veiculos[i] instanceof CarroPasseio)
                            return true;
                    }
                break;
                case 'e':
                case 'E':
                    for(int i=0; i<getQtideVeiculos(); i++){  
                        if(veiculos[i] instanceof Esportivo)
                            return true;
                    }
                break;
                default:
                    
            }
               
          
            System.out.println("Nao existe nenhum veiculo com esse tipo participando da corrida!");
            System.out.println("Por favor adicione veiculos desse tipo para realizar essa acao");
            return false;
        
    
    }
    public void mostrarIdETipo(){
        System.out.println("ID disponiveis(com o tipo de cada veiculo):");
        for(int i=0; i<getQtideVeiculos(); i++){
              System.out.printf("%d ", veiculos[i].getId());
                if(veiculos[i] instanceof Bicicleta )
                    System.out.printf("B\t");

                else if(veiculos[i] instanceof Motocicleta)
                     System.out.printf("M\t");
                
             
                else if(veiculos[i] instanceof CarroPasseio)
                    System.out.printf("C\t");
                
           
                else if(veiculos[i] instanceof Esportivo)
                        System.out.printf("E\t");
                else 
                    System.out.println("Nao existem veiculos na corrida.");
                
               
        }
          
  
    }

    
    public void removerVeiculo(int id){
        if(posicaoV(id) != -1){
            
            for(int i = posicaoV(id); i<getQtideVeiculos(); i++){
                veiculos[i]= veiculos[i+1];
                veiculos[i+1]=null;
            }   
           qtideVeiculos--;
        }
        else
                System.out.println("ID informado nao existe nessa corrida");
   
    }
    public void abastecer(int id, float gasolina){
        if(posicaoV(id)!= -1){
            if(veiculos[posicaoV(id)] instanceof VeiculoMotorizado){
                VeiculoMotorizado aux = (VeiculoMotorizado)veiculos[posicaoV(id)];
                aux.abastecer(gasolina);
            }
            else
                 System.out.println("Veiculo informado nao possui tanque.");   
                 
        }
        else if (posicaoV(id) == -1)
            System.out.println("ID informado nao existe nessa corrida.");   

    }

    public void mover(int id){
        if(posicaoV(id)!= -1)
            veiculos[posicaoV(id)].mover();
         else
            System.out.println("ID informado nao existe nessa corrida");   
    }
    public void mover(char tipo){
        switch(tipo){
             case 'b':
             case 'B':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Bicicleta )
                        veiculos[i].mover();
                }
            break;
             case 'm':
             case 'M':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Motocicleta)
                        veiculos[i].mover();
                }
             break;
             case 'c':
             case 'C':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof CarroPasseio)
                        veiculos[i].mover();
                }
            break;
             case 'e':
             case 'E':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Esportivo)
                        veiculos[i].mover();
                }
            break;
            default:
                 System.out.println("Nao existe veiculo desse tipo.");
        }
    }
    
    public void moverTodos(){
        for(int i=0; i<getQtideVeiculos(); i++){
                veiculos[i].mover();   
        }   
    }

    public void ImprimirDados(int id){
        if(posicaoV(id)!= -1)
                veiculos[posicaoV(id)].imprimeDados();
         else
                System.out.println("ID informado nao existe nessa corrida");
        
    }
    public void imprimirDados(char tipo){
        switch(tipo){
             case 'b':
             case 'B':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Bicicleta )
                        veiculos[i].imprimeDados();
                }
            break;
             case 'm':
             case 'M':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Motocicleta)
                        veiculos[i].imprimeDados();
                }
             break;
             case 'c':
             case 'C':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof CarroPasseio)
                        veiculos[i].imprimeDados();
                }
            break;
             case 'e':
             case 'E':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Esportivo)
                        veiculos[i].imprimeDados();
                }
            break;
            default:
                 System.out.println("Nao existe veiculo desse tipo.");
        }
           
          
    }

    
    public void ImprimirDados(){
        for(int i=0; i<getQtideVeiculos(); i++){
                veiculos[i].imprimeDados();
        
        System.out.printf("\n");
               
        }
    }
    
    public void calibraDescalibraPneu(int id, int pneu, char calibra){
        if(posicaoV(id)!= -1)
         veiculos[posicaoV(id)].calibraDescalibraPneu(pneu-1, calibra);  
            
        else if(posicaoV(id) == -1 )
              System.out.println("ID informado nao existe nessa corrida.");
    }

    public void calibraDescalibraPneu(char tipo, char calibra){
        switch(tipo){
             case 'b':
             case 'B':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Bicicleta )
                        veiculos[i].calibraDescalibraPneu(calibra);
                }
            break;
             case 'm':
             case 'M':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Motocicleta)
                        veiculos[i].calibraDescalibraPneu(calibra);
                }
             break;
             case 'c':
             case 'C':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof CarroPasseio)
                        veiculos[i].calibraDescalibraPneu(calibra);
                }
            break;
             case 'e':
             case 'E':
                for(int i=0; i<getQtideVeiculos(); i++){  
                    if(veiculos[i] instanceof Esportivo)
                        veiculos[i].calibraDescalibraPneu(calibra);
                }
            break;
            default:
                 System.out.println("Nao existe veiculo desse tipo.");
        }
        
    }   
    public void calibraDescalibraPneu(int id, char calibra){
        if(posicaoV(id)!= -1)
             veiculos[posicaoV(id)].calibraDescalibraPneu(calibra); 
        else
             System.out.println("ID informado nao existe nessa corrida.");
        
    }   
    
    public void pagaIpva(int id){
        if(posicaoV(id)!= -1){
            if(veiculos[posicaoV(id)] instanceof VeiculoMotorizado){
                VeiculoMotorizado aux = (VeiculoMotorizado)veiculos[posicaoV(id)];
                aux.pagaIpva();
            }
            else
                System.out.println("Veiculo Informado nao possui IPVA, entao nao pode ser pago.");   
        }
         else
             System.out.println("ID informado nao existe nessa corrida");
    } 
    public int posicaoV(int id){
        for(int i=0; i<qtideVeiculos; i++){
            if(veiculos[i].getId() == id)
              return i;   
        }
        return -1;
    }
    public void imprimirPista(){
        if(getQtideVeiculos()>0)
            for(int i=0; i<getQtideVeiculos(); i++)
                veiculos[i].imprimeDesenho();
    }

        


    public void gravacaoArq(){
        File arquivo = new File("Pista.dat");
        try{
            FileOutputStream fout = new FileOutputStream(arquivo);
            ObjectOutputStream oos = new ObjectOutputStream(fout);
            oos.writeObject(this.veiculos);
            oos.flush();
            oos.close();
            fout.close();
            
        }
        catch(Exception ex){
            System.err.println("erro: " + ex.toString());
        }
        System.err.println("Arquivo gravado com sucesso!");
    }

    public void leituraArq(){
        File arquivo = new File("Pista.dat");

        try{
            FileInputStream fin = new FileInputStream(arquivo);
            ObjectInputStream oin = new ObjectInputStream(fin);

            this.veiculos = (Veiculo[]) oin.readObject();
            oin.close();
            fin.close();

            int cont = 0;
            for(Veiculo v: this.veiculos){
                if(v != null){
                    v.imprimeDados();
                    cont++;
                }
            }
            Simulador.qtideVeiculos = cont;
        }
        catch(Exception ex){
            System.err.println("erro: " + ex.toString());
        }
        System.err.println("Arquivo lido com sucesso!");
    }


}
