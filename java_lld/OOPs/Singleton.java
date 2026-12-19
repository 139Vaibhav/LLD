package java_lld.OOPs;

enum AppConfig{
    INSTANCE;

    private String environment = "PROD";
    public String getEnvironment(){
        return environment;
    }
}
public class Singleton {
    public static void main(String[] args) throws Exception{
        String env = AppConfig.INSTANCE.getEnvironment();
        System.out.println(env);
    }
}
