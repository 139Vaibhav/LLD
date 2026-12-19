package java_lld.OOPs;
/*
We use enum because ->
- It is by default - public, static, final
- Immune to reflection (modification of methods or classes or fields at runtime)
- Thread safe - guarantedd bu JVM
- Serializable - handles singleton identity automatically
*/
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
