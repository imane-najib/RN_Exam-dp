package stage.ifm.entities;

public class AdapterActivate implements IFonctionActivation{
    private OldActivation oldActivation;

    public AdapterActivate(OldActivation oldActivation) {
        this.oldActivation = oldActivation;
    }

    @Override
    public double activer(double x) {
        return oldActivation.oldActive(x);
    }
}
