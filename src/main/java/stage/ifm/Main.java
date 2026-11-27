package stage.ifm;

import stage.ifm.entities.*;

import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Neurone n1 = new Neurone(0, new Identity());
        Neurone n2 = new Neurone(0, new Identity());


        Neurone n3 = new Neurone(0.5, new Identity());
        Neurone n4 = new Neurone(0.2, new Identity());


        Neurone n5 = new Neurone(0.1, new Identity());


        new Connection(0.5, n3, n1);
        new Connection(0.3, n3, n2);

        new Connection(0.2, n4, n1);
        new Connection(0.4, n4, n2);


        new Connection(0.6, n5, n3);
        new Connection(0.7, n5, n4);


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


        double[] inputs = {2.0, 3.0};

        double[] sortieEntree = coucheEntree.forward(inputs);
        double[] sortieCachee = coucheCachee.forward(sortieEntree);
        double[] sortieFinale = coucheSortie.forward(sortieCachee);


        System.out.println("=== TEST DU RESEAU DE NEURONES ===");

        System.out.println("Couche d'entrée : "
                + Arrays.toString(sortieEntree));

        System.out.println("Couche cachée : "
                + Arrays.toString(sortieCachee));

        System.out.println("Couche de sortie : "
                + Arrays.toString(sortieFinale));

        System.out.println("=== TEST TERMINE ===");

    }
}