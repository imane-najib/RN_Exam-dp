package stage.ifm.entities;

public class StatisticsDecorator extends CoucheDecorator
{
    public StatisticsDecorator(Couche couche) {
        super(couche);
    }

    @Override
    public double[] forward(double[] inputs) {

        double[] outputs = this.decoratedCouche.forward(inputs);

        double sum = 0;

        for (double value : outputs) {
            sum += value;
        }

        double Moyenne = outputs.length == 0
                ? 0 : sum / outputs.length;

        System.out.println("Nombre de neurones : " + outputs.length);

        System.out.println("Moyenne : " + Moyenne);

        return outputs;
    }
}
