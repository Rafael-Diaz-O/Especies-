package especies;


public abstract class Mamifero extends AnimalesVertebrados {
    public Mamifero (String color,int numeroDePatas){
        super(color,numeroDePatas);
        
    }
   
    
    public abstract void hacerMovimiento();
    public abstract void hacerSonido();
    public abstract void tieneDientes();
}
