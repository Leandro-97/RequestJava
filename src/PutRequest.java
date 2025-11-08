import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class PutRequest {

    public void sendPut() throws Exception {

        URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("PUT");
        connection.setRequestProperty("Content-Type", "application/json; utf-8");
        connection.setDoOutput(true);

        String jsonBody = "{ \"id\": 1, \"title\": \"Actualizado\", \"body\": \"Probando PUT\", \"userId\": 1 }";

        OutputStream os = connection.getOutputStream();
        os.write(jsonBody.getBytes());
        os.flush();
        os.close();

        int responseCode = connection.getResponseCode();
        System.out.println("Codigo de respuesta PUT: " + responseCode);
    }
}
