package stage.ifm;

import stage.ifm.entities.*;

import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("========== TEST STRATEGY ==========");

        // STRATEGY 1 : Identity
        IFonctionActivation identity = new Identity();

        // STRATEGY 2 : Sigmoïde
        IFonctionActivation sigmoid = new Sigmoïde();

        // Création d'un neurone avec Identity
        Neurone n = new Neurone(0.5, identity);

        System.out.println("\n--- Avec Identity ---");
        System.out.println("Résultat : " + n.somme());

        // Changement de stratégie sans modifier Neurone
        n.setFonctionActivation(sigmoid);

        System.out.println("\n--- Avec Sigmoïde ---");
        System.out.println("Résultat : " + n.somme());


        System.out.println("\n========== TEST ADAPTER ==========");

        // Ancienne implémentation
        OldActivation oldActivation = new OldActivationImpl();

        // Adaptation de l'ancienne interface vers la nouvelle
        IFonctionActivation adapter =
                new AdapterActivate(oldActivation);

        // Utilisation de l'adapter dans un neurone
        Neurone nAdapter = new Neurone(2, adapter);

        System.out.println("\n--- Avec Adapter ---");
        System.out.println("Résultat : " + nAdapter.somme());


        System.out.println("\n========== TEST RESEAU COMPLET ==========");

        // Neurones d'entrée
        Neurone n1 = new Neurone(0, identity);
        Neurone n2 = new Neurone(0, identity);

        // Neurones cachés
        Neurone n3 = new Neurone(0.5, identity);
        Neurone n4 = new Neurone(0.2, sigmoid);

        // Neurone de sortie : utilisation de l'Adapter
        Neurone n5 = new Neurone(0.1, adapter);

        // Connexions entrée -> cachée
        new Connection(0.5, n3, n1);
        new Connection(0.3, n3, n2);

        new Connection(0.2, n4, n1);
        new Connection(0.4, n4, n2);

        // Connexions cachée -> sortie
        new Connection(0.6, n5, n3);
        new Connection(0.7, n5, n4);

        // Création des couches
        Couche coucheEntree = new Couche(
                new ArrayList<>(Arrays.asList(n1, n2)),
                LayerType.INPUT
        );

        Couche coucheCachee = new Couche(
                new ArrayList<>(Arrays.asList(n3, n4)),
                LayerType.HIDDEN
        );

        Couche coucheSortie = new Couche(
                new ArrayList<>(Arrays.asList(n5)),
                LayerType.OUTPUT
        );

        NeuralNetwork network = new NeuralNetwork();

        network.addLayer(coucheEntree);
        network.addLayer(coucheCachee);
        network.addLayer(coucheSortie);

        double[] inputs = {0.5, 0.8};
        network.train();
        double[] results = network.predict(inputs);

        System.out.println("Resultat : ");
        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + ". " + results[i]);
        }
        System.out.println("\n========== TEST OBSERVER ==========");


            Dashboard dashboard = new Dashboard();


            dashboard.update(NetworkStatus.TRAINING);

            dashboard.update(NetworkStatus.CONSTRUCTION);

            dashboard.update(NetworkStatus.TRAINED);

        System.out.println("========== FIN TEST OBSERVER ==========");
    }
}