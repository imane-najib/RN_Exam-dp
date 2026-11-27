package stage.ifm.entities;

import java.util.List;

public class Couche {

    private List<Neurone> neurones;
    private LayerType type;

    public Couche(List<Neurone> neurones, LayerType type) {
        this.neurones = neurones;
        this.type = type;
    }

    public double[] forward(double[] inputs) {


        if (type == LayerType.INPUT) {



            for (int i = 0; i < inputs.length; i++) {
                neurones.get(i).setOutput(inputs[i]);
            }

            return inputs;
        }


        double[] outputs = new double[neurones.size()];


        if (type == LayerType.OUTPUT ||  type == LayerType.HIDDEN) {

            for (int i = 0; i < neurones.size(); i++) {
                outputs[i] = neurones.get(i).somme();
            }
        }



        return outputs;
    }

    public List<Neurone> getNeurons() {
        return this.neurones;
    }

    public LayerType getType() {
        return type;
    }
}