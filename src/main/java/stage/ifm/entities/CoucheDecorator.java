package stage.ifm.entities;

import java.util.List;

public abstract class CoucheDecorator extends Couche {

    protected Couche decoratedCouche;

    public CoucheDecorator(Couche couche) {

        super(couche.getNeurons(), couche.getType());

        this.decoratedCouche = couche;
    }

    @Override
    public List<Neurone> getNeurons() {
        return decoratedCouche.getNeurons();
    }

    @Override
    public LayerType getType() {
        return decoratedCouche.getType();
    }
}
