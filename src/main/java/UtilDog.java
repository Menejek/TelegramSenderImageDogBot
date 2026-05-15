import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;

import java.io.IOException;

public class UtilDog {

    public static String getDogImage(String breed) {
        String url = "https://dog.ceo/api/breed/" + breed.toLowerCase() + "/images/random";

        CloseableHttpClient client = HttpClients.createDefault();
        ObjectMapper mapper = new ObjectMapper();

        HttpGet request = new HttpGet(url);

        try {
            CloseableHttpResponse response = client.execute(request);

            Answer answer = mapper.readValue(response.getEntity().getContent(), Answer.class);
            String imageUrl = answer.message;

            if ("success".equals(answer.status)) {
                return imageUrl;
            } else {
                return "Такая порода не найдена";
            }
        } catch (IOException e) {
            return "Сервер с собачками не отвечает....";
        }
    }
}
