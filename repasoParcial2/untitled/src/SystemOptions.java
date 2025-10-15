public class SystemOptions {
    private static SystemOptions instance;

    private SystemOptions() {}

    public static SystemOptions getInstance() {
        if (instance == null) {
            instance = new SystemOptions();
        }
        return instance;
    }

    public void setOption(String key, String value) {
        // lógica aquí
    }
}