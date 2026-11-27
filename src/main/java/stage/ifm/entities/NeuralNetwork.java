package stage.ifm.entities;

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {

    private List<Couche> Couches = new ArrayList<>();

    public void addLayer(Couche couche) {
        Couches.add(couche);
    }

    public List<Couche> getCouches() {
        return Couches;
    }


    public double[] predict(double[] inputs) {

        double[] result = inputs;

        for (Couche couche : Couches) {
            result = couche.forward(result);
        }

        return result;
    }
}