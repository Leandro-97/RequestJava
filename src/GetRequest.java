import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class GetRequest {

    public void sendGet() throws Exception {

            URL url = new URL("https://rickandmortyapi.com/api/character");

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            System.out.println("codigo de respuesta: " + responseCode);

            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

                String line;
                StringBuilder response = new StringBuilder();

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                reader.close();

                System.out.println("Respuesta del servidor:");
                System.out.println(response.toString());

                Gson gson = new Gson();

                JsonObject jsonObject = gson.fromJson(response.toString(), JsonObject.class);

                JsonArray jsonArray = jsonObject.getAsJsonArray("results");

                Personaje[] personajes = gson.fromJson(jsonArray, Personaje[].class);

                System.out.println("\nLista de personajes:");
                for (Personaje p:  personajes) {
                    System.out.println(p.getName() + " - " + p.getStatus() + " - " + p.getSpecies());
                }


            } else {
                System.out.println("Error en la peticion del servidor");
            }
    }
}