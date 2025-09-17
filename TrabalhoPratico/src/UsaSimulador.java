import java.util.Scanner;

public class UsaSimulador{
    public static void main(String[] args) {
    
   
    Simulador sim = new Simulador();
    int opcao, id, pneu;
    float gasolina;
    char tipo, calibra;
    Scanner teclado = new Scanner(System.in);

    do{
        System.out.println("Menu: ");
        System.out.println("Escolha uma opcao: ");
        System.out.println("(1) Incluir veiculo. ");
        System.out.println("(2) Remover veiculo.");
        System.out.println("(3) Abastecer veiculo");
        System.out.println("(4) Movimentar um veiculo.");
        System.out.println("(5) Movimentar todos os veiculos de determinado tipo.");
        System.out.println("(6) Movimentar todos os veiculos.");
        System.out.println("(7) Imprimir todos os dados de um veiculo.");
        System.out.println("(8) Imprimir todos os dados de todos os veiculos de determinado tipo.");
        System.out.println("(9) Imprimir todos os dados de todos os veiculos.");
        System.out.println("(10) Esvaziar/calibrar um pneu especifico.");
        System.out.println("(11) Esvaziar/calibrar todos os pneus de um tipo de veiculo especifico.");
        System.out.println("(12) Esvaziar/calibrar todos os pneus de um veiculo especifico.");
        System.out.println("(13) Imprimir pista de corrida.");
        System.out.println("(14) Pagar o IPVA de um veiculo especifico.");
        System.out.println("(15) Gravar veiculos no arquivo.");
        System.out.println("(16) Ler os veiculos do arquivo.");
        System.out.println("(17) Sair do programa.");
        opcao = teclado.nextInt();
       
        switch(opcao){
            case 1:
            System.out.println("Qual tipo de veiculo deseja incluir?");
            do{
                System.out.println("B para bicicleta, M para moto, C para carro de passeio e E para carro esportivo: ");
                tipo = teclado.next().charAt(0);
            }while(!sim.validaLetra(tipo));
            
            sim.IncluirVeiculo(tipo);
                break;
            case 2:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.print("Informe o ID para remover: ");
                id = teclado.nextInt();
                sim.removerVeiculo(id);
            }
                break;
            case 3:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.print("\nInforme o ID abastecer: ");
                id = teclado.nextInt(); 
                System.out.print("\nInforme a quantidade de gasolina para ser abastecida(positivo) ou desabastecida(negativo): ");
                gasolina = teclado.nextFloat();
                sim.abastecer(id, gasolina);
            }
                break;
            case 4:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.print("\nInforme o ID para mover: ");
                id = teclado.nextInt(); 
                sim.mover(id);
                sim.imprimirPista();
            }
                break;
            case 5:
            if(sim.existeVeiculos()){
  
                do{
                    System.out.print("\nInforme o tipo de veiculo para mover: ");
                    tipo = teclado.next().charAt(0);
                }while(!sim.validaLetra(tipo));
                

                sim.mover(tipo);
                sim.imprimirPista();
            }
            case 6:
            if(sim.existeVeiculos()){
                 sim.moverTodos();
                 sim.imprimirPista();
            }
                break;
            case 7: 
                if(sim.existeVeiculos()){
                    sim.mostrarIdETipo();
                    System.out.print("\nInforme o ID para imprimir dados: ");
                    id = teclado.nextInt(); 
                    sim.ImprimirDados(id);
                }
                break;
            case 8:
                if(sim.existeVeiculos()){
                    sim.mostrarIdETipo();
                    do{
                        System.out.print("\nInforme o tipo de veiculo para imprimir dados: ");
                        tipo = teclado.next().charAt(0);
                    }while(!sim.validaLetra(tipo));

                     sim.imprimirDados(tipo);
                    
                }
                break;
            case 9:
            if(sim.existeVeiculos()){
                sim.ImprimirDados();
            }
                break;
            case 10:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.println("\nInforme o ID do veiculo que deseja calibrar/descalibrar o pneu: ");
                id = teclado.nextInt();

                do{
                    System.out.println("Informe o pneu que deseja calibrar/descalibrar: ");
                    pneu = teclado.nextInt();
                }while(!sim.validaPneu(id, pneu));
                do{
                    System.out.print("(1)calibrar\n(2)descalibrar:\n");
                    calibra = teclado.next().charAt(0);
                }while(!sim.validaCalibra(calibra) );
            
                sim.calibraDescalibraPneu(id, pneu, calibra);
            }
                break;
            case 11:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.println("\nInforme o tipo de veiculo que deseja calibrar/descalibrar todos os pneus: ");
                tipo = teclado.next().charAt(0); 
                do{
                    System.out.print("(1)calibrar\n(2)descalibrar:\n");
                    calibra = teclado.next().charAt(0);
                }while(!sim.validaCalibra(calibra));
                sim.calibraDescalibraPneu(tipo, calibra);
            }
            break;
            case 12:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.println("\nInforme o ID que deseja calibrar/descalibrar todos os pneus: ");
                id = teclado.nextInt(); 
                do{
                    System.out.println("(1)calibrar\n(2)descalibrar:\n");
                    calibra = teclado.next().charAt(0);
                }while(!sim.validaCalibra(calibra));
                sim.calibraDescalibraPneu(id, calibra);
            }

                break;
            case 13:
            if(sim.existeVeiculos()){
                 sim.imprimirPista();
            }
                break;
            case 14:
            if(sim.existeVeiculos()){
                sim.mostrarIdETipo();
                System.out.print("\nInforme o ID que deseja pagar o IPVA: ");
                id = teclado.nextInt(); 
                sim.pagaIpva(id);
            }
                break; 
            case 15:
            if(sim.existeVeiculos()){
                sim.gravacaoArq();
            }
                break;  
            case 16:
                sim.leituraArq();
                break;
            case 17:
                System.out.println("Programa finalizado com sucesso!!!");
                break;            
            default:
                System.out.println("Esta opcao nao eh valida.");
            
                
        }
        

    }while(opcao != 17);
    teclado.close();
    }

}

