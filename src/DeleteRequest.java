import java.net.HttpURLConnection;
import java.net.URL;

public class DeleteRequest {

    public void sendDelete() throws Exception{

        URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("DELETE");

        int responseCode = connection.getResponseCode();
        System.out.println("Codigo de respuesta DELETE: " + responseCode);
    }
}
