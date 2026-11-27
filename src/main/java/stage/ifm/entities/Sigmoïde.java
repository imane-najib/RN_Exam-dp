package stage.ifm.entities;

public class Sigmoïde implements IFonctionActivation {
    @Override
    public double activer(double x) {
        System.out.println("Segmoide");
        return 1.0/(1-Math.exp(-x));
    }
}
