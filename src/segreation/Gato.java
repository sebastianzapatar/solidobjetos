package segreation;

public class Gato implements IFelinoCasero {
   public String nombre="Whisky";
   @Override
   public void maullar() {
       System.out.println("Miau :(");
   }
   @Override
    public void cazar() {
       System.out.println("Estoy cazando "+
               nombre);
    }

}
