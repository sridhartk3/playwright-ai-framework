
public class DataReader {
    public static Object[][] loginData() throws Exception {
        try (java.io.Reader r = new java.io.InputStreamReader(
                DataReader.class.getResourceAsStream("/logindata.json"))) {
            LoginData[] rows = new com.google.gson.Gson().fromJson(r, LoginData[].class);
            Object[][] out = new Object[rows.length][1];
            for (int i = 0; i < rows.length; i++) out[i][0] = rows[i];
            return out;
        }
    }
}
