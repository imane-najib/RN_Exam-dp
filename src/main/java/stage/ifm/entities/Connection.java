package stage.ifm.entities;

public class Connection {
    private double poids;
    private  Neurone source;
    private Neurone destination;

    public Connection(){}
    public Connection(double poids, Neurone destination, Neurone source) {
        this.poids = poids;
        this.destination = destination;
        this.source = source;
        destination.AddConnection(this);
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public Neurone getDestination() {
        return destination;
    }

    public void setDestination(Neurone destination) {
        this.destination = destination;
    }

    public Neurone getSource() {
        return source;
    }

    public void setSource(Neurone source) {
        this.source = source;
    }
}
