public class GatewayConfig {

    private static GatewayConfig instance;

    private String apiKey;
    private String serverUrl;

    private GatewayConfig() {
        apiKey = "DEFAULT_KEY";
        serverUrl = "https://gateway.pesalink.com";
    }

    public static GatewayConfig getInstance() {

        if (instance == null) {
            instance = new GatewayConfig();
        }

        return instance;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getServerUrl() {
        return serverUrl;
    }

    public void setServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }
}