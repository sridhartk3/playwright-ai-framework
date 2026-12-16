
public class DataReader {
	public static Object[][] loginData() throws Exception {
        return loginData("/logindata.json");
    }

    public static Object[][] loginData(String resource) throws Exception {
    	java.io.InputStream in = DataReader.class.getResourceAsStream(resource);
    	if (in == null) {
    	    throw new IllegalArgumentException("Resource not found on classpath: " + resource);
    	}
    	try (java.io.Reader r = new java.io.InputStreamReader(in,
    	        java.nio.charset.StandardCharsets.UTF_8)) {
    	    LoginData[] rows = new com.google.gson.Gson().fromJson(r, LoginData[].class);
    	    Object[][] out = new Object[rows.length][1];
    	    for (int i = 0; i < rows.length; i++) out[i][0] = rows[i];
    	    return out;
    	
        }
    }
}
