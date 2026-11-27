package stage.ifm.entities;

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {
    private List<NetworkObserver> observers = new ArrayList<>();
    private List<Couche> Couches = new ArrayList<>();
    private NetworkStatus status = NetworkStatus.CONSTRUCTION;

    public void addLayer(Couche couche) {
        Couches.add(couche);
    }

    public List<Couche> getCouches() {
        return Couches;
    }

    public void addObserver(NetworkObserver observer) {
        observers.add(observer);
    }
    public void removeObserver(NetworkObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (NetworkObserver observer : observers) {
            observer.update(status);
        }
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
            notifyObservers();

            System.out.println("Training started...");

            System.out.println("Des instructions d'entrainement");

            status = NetworkStatus.TRAINED;
            notifyObservers();

            System.out.println("Training finished!");

    }

    public void fit() {

        if (status == NetworkStatus.CONSTRUCTION) {

            status = NetworkStatus.TRAINED;
            notifyObservers();

        }
        else {
            throw new IllegalStateException(
                    "Impossible d'exécuter fit dans cet état"
            );
        }
    }
}