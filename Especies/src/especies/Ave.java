package especies;

public abstract class Ave extends AnimalesVertebrados{
    
    
    
    public Ave(String color,int numeroDePatas){
        super(color,numeroDePatas);
     
    }
    
    
    
     @Override 
    
    public String toString(){
        return super.toString() ;
    }

    public abstract void hacerMovimiento();
    public abstract void hacerSonido();
    public abstract void tieneDientes();
   
    
    
   
    
}
