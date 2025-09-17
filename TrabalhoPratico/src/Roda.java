import java.io.Serializable;
import java.util.Random;
public class Roda implements Serializable{
    private boolean calibra;

    public Roda(){
        Random calibra = new Random();
        this.calibra = calibra.nextBoolean();
    }
    public void setCalibragem(boolean calibra){
        this.calibra = calibra;
    }
    public boolean getCalibragem(){
        return calibra;
    }
    public void calibrar(char calibra){
        if(calibra == '1')
           this.calibra = true;
        else
            this.calibra = false;
    }

    public String toString(){
        if(!this.calibra)
            return " esta descalibrado";

        return " esta calibrado";
    }
}
