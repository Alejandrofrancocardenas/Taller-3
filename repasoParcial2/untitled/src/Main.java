import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        User u1 = new User("John", "2020");
        GameSesion baseSesion = new Game();
        GameDecorator PowerSubtitles = new PowerSubtitles();
        MenuOpcionesFacade menu = new MenuOpcionesFacade(u1);
        List<GameDecorator> features = new ArrayList<>();
        features.add(PowerSubtitles);
        menu.saveOption("idioma", "español");
        menu.showUserProfile();
        GameSesion decoratedSession = menu.applyFeaturesInChain(baseSesion, features);
        menu.startGameSession(decoratedSession);


    }
}