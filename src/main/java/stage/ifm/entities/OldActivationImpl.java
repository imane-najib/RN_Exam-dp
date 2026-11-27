package stage.ifm.entities;

public class OldActivationImpl implements OldActivation {
    @Override
    public double oldActive(double x) {
        System.out.println("OLD Implementation de la fonction d'activation");
        return Math.pow(x,2);
    }
}
