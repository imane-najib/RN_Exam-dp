package stage.ifm.entities;

import java.util.ArrayList;
import java.util.List;

public class Neurone {
    private double biais;
    private IFonctionActivation fonctionActivation;
    private List<Connection> Connections;
    private double output;

    public Neurone(double biais, IFonctionActivation fonctionActivation) {
        this.biais = biais;
        this.fonctionActivation = fonctionActivation;
        this.Connections = new ArrayList<Connection>();

    }

    public void AddConnection(Connection connection) {
        Connections.add(connection);
    }
    public void RemoveConnection(Connection connection) {
        Connections.remove(connection);
    }

    public double somme(){
        double somme = biais;
        for(Connection connection : Connections){
            somme+=connection.getSource().getOutput()*connection.getPoids();
        }
        this.output = fonctionActivation.activer(somme);
        return output;
    }
    public double getBiais() {
        return biais;
    }

    public void setBiais(double biais) {
        this.biais = biais;
    }

    public IFonctionActivation getFonctionActivation() {
        return fonctionActivation;
    }

    public void setFonctionActivation(IFonctionActivation fonctionActivation) {
        this.fonctionActivation = fonctionActivation;
    }

    public double getOutput() {
        return output;
    }

    public void setOutput(double output) {
        this.output = output;
    }
}
