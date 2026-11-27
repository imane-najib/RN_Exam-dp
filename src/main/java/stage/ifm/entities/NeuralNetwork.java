package stage.ifm.entities;

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {

    private List<Couche> Couches = new ArrayList<>();
    private NetworkStatus status = NetworkStatus.CONSTRUCTION;

    public void addLayer(Couche couche) {
        Couches.add(couche);
    }

    public List<Couche> getCouches() {
        return Couches;
    }


    public double[] predict(double[] inputs) {

        if (status != NetworkStatus.TRAINED) {

            throw new IllegalStateException(
                    "Le réseau doit être entraîné avant la prédiction"
            );
        }

        double[] result = inputs;

        for (Couche couche : Couches) {
            result = couche.forward(result);
        }

        return result;
    }

    public void train() {

            status = NetworkStatus.TRAINING;

            System.out.println("Training started...");

            System.out.println("Des instructions d'entrainement");

            status = NetworkStatus.TRAINED;

            System.out.println("Training finished!");

    }

    public void fit() {

        if (status == NetworkStatus.CONSTRUCTION) {

            status = NetworkStatus.TRAINED;

        }
        else {
            throw new IllegalStateException(
                    "Impossible d'exécuter fit dans cet état"
            );
        }
    }
}