package especies;

import especies.AnimalesVertebrados;


public abstract class Pez extends AnimalesVertebrados{
    
    public Pez(String color,int numeroDePatas){
        super(color,numeroDePatas);
        
    }
    
   
    
    public abstract void hacerMovimiento();
    public abstract void hacerSonido();
    public abstract void tieneDientes();
    
    @Override 
    
    public String toString(){
        return super.toString() + "\nPuede nadar";
    }
    
}
