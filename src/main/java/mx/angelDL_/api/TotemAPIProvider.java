package mx.angelDL_.api;

public final class TotemAPIProvider {
    private static TotemAPI api;

    TotemAPIProvider() {}

    public static void setAPI(TotemAPI api) {
        TotemAPIProvider.api = api;
    }

    public static TotemAPI getAPI() {
        return api;
    }
}
