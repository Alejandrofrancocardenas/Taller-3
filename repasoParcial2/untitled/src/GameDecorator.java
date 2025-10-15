public abstract class GameDecorator implements GameSesion {
    protected GameSesion sesionBase;

    public void setSesion(GameSesion sesionBase) {
        this.sesionBase = sesionBase;
    }
@Override
public void play(){
        if(sesionBase!=null){
            sesionBase.play();
        }
}
    public void setSession(GameSesion sessionBase) {
        this.sesionBase = sessionBase;
    }

}
