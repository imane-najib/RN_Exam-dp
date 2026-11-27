package stage.ifm.entities;

public class Identity implements IFonctionActivation {
    @Override
    public double activer(double x) {
        System.out.println("Identity");
        return x;
    }
}
