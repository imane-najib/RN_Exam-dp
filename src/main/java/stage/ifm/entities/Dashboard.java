package stage.ifm.entities;

public class Dashboard implements NetworkObserver{
    @Override
    public void update(NetworkStatus status) {
        System.out.println("Dashboard : le nouvel état du réseau est : " + status);
    }
}
