import java.util.List;

public class MenuOpcionesFacade {
    private User user;
    private SystemOptions config;

    public MenuOpcionesFacade(User user) {
        this.user = user;
        this.config = SystemOptions.getInstance();
    }

    public void startGameSession(GameSesion session) {
        System.out.println("Starting game session for " + user.getName());
        session.play();
    }

    public GameSesion applyFeature(GameSesion base, GameDecorator feature) {
        feature.setSession(base);
        System.out.println("Feature applied: " + feature.getClass().getSimpleName());
        return feature;
    }

    public GameSesion applyFeaturesInChain(GameSesion base, List<GameDecorator> features) {
        GameSesion current = base;
        for (GameDecorator feature : features) {
            feature.setSession(current);
            current = feature;
            System.out.println("Feature chained: " + feature.getClass().getSimpleName());
        }
        return current;
    }

    public void saveOption(String key, String value) {
        config.setOption(key, value);
        System.out.println("Option saved ( " + key + ":" + value + ")" );
    }

    public void showUserProfile() {
        System.out.println(" User: " + user.getName() + " (ID: " + user.getPasword() + ")");
    }
}