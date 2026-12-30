import com.google.gson.Gson;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

void main() {

//    HttpClient client = HttpClient.newHttpClient();
//    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://frankfurter.dev")).build();
//    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString(),System.out.println("Code status:" + response.statusCode());
//    System.out.println("Body request:" + response.body());


    try (HttpClient client = HttpClient.newHttpClient()) {
        HttpRequest request = HttpRequest.newBuilder().version(HttpClient.Version.HTTP_1_1).uri(URI.create("https://api.frankfurter.dev/v2/rate/usd/eur")).header("User-Agent","Mozilla/5.0").GET().build();
        //request.headers()
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();
        System.out.println(response);
        System.out.println("Status request: " + response.statusCode() + "Body response: \n"  + response.body());
        Gson gson = new Gson(); //добавляется в библиотеку структуры проекта "com.google.code.gson:gson:2.11.0"
        CurrencyRate currencyRate = gson.fromJson(json, CurrencyRate.class);
        System.out.println("Валюта: " + currencyRate.getBase() + " -> " + currencyRate.quote());
        System.out.println("Курс: " + currencyRate.rate());
        System.out.println("100 USD в EUR: " + (100 * currencyRate.rate()));
    } catch (RuntimeException | IOException | InterruptedException e) {
        throw new RuntimeException(e);
    }



}
