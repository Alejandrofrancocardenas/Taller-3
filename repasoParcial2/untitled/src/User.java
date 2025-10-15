import java.util.List;

public class User {

    private String name;
   private List<String> preferencias;
    private String pasword;



    public User(String name, String pasword) {
        this.name = name;

        this.pasword = pasword;

    }

    public void iniciarSesion() {
    }

    public void SeleccionarJuego() {

    }

    public void aplicarHabilidad(GameDecorator habilidad) {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

   public List<String> getPreferencias() {
        return preferencias;
   }
   public void setPreferencias(List<String> preferencias) {
        this.preferencias = preferencias;
   }

    public String getPasword() {
        return pasword;
    }

    public void setPasword(String pasword) {
        this.pasword = pasword;
    }
}
