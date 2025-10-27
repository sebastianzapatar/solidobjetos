import openclose.IFigure;
import openclose.Square;
import segreation.Gato;
import segreation.IFelinoCasero;
import segreation.IFelinoSalvaje;
import segreation.Leon;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IFigure w = new Square(9);
        IFelinoSalvaje bonifacio =
                new Leon();
        IFelinoCasero gato =
                new Gato();
        gato.maullar();
        bonifacio.rugir();
        }
    }