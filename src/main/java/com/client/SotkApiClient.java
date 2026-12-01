
package com.sitandi.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class SotkApiClient {

    @Value("${sotk.api.url}")
    private String apiUrl;

    @Value("${sotk.api.login-url}")
    private String loginUrl;

    @Value("${sotk.api.username}")
    private String username;

    @Value("${sotk.api.password}")
    private String password;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private volatile String accessToken;

    /**
     * Mengambil token secara otomatis.
     * Token disimpan selama masih dapat digunakan.
     */
    private synchronized String getAccessToken() {
        if (accessToken == null || accessToken.isBlank()) {
            accessToken = login();
        }

        return accessToken;
    }

    /**
     * Login ke API dan mengambil data.token.
     */
    private String login() {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> body = Map.of(
                    "username", username,
                    "password", password
            );

            HttpEntity<Map<String, String>> request =
                    new HttpEntity<>(body, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    loginUrl,
                    request,
                    String.class
            );

            JsonNode json = objectMapper.readTree(response.getBody());
            JsonNode tokenNode = json.path("data").path("token");

            if (tokenNode.isMissingNode()
                    || tokenNode.isNull()
                    || tokenNode.asText().isBlank()) {
                throw new RuntimeException(
                        "Token tidak ditemukan pada respons login API SOTK."
                );
            }

            return tokenNode.asText();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal melakukan login ke API SOTK: " + e.getMessage(),
                    e
            );
        }
    }

    /**
     * Mengambil data SOTK.
     * Jika token kedaluwarsa (401), login ulang dan coba sekali lagi.
     */
    public JsonNode getSotkData() {
        try {
            return requestSotk(getAccessToken());

        } catch (HttpClientErrorException.Unauthorized e) {

            synchronized (this) {
                accessToken = null;
            }

            try {
                return requestSotk(getAccessToken());

            } catch (Exception retryError) {
                throw new RuntimeException(
                        "Gagal mengambil data SOTK setelah memperbarui token: "
                                + retryError.getMessage(),
                        retryError
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal mengambil data SOTK dari API: " + e.getMessage(),
                    e
            );
        }
    }

    /**
     * Request GET data SOTK menggunakan Bearer Token.
     */
    private JsonNode requestSotk(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.GET,
                request,
                String.class
        );

        try {
            JsonNode json = objectMapper.readTree(response.getBody());

            if (json.has("data")) {
                return json.get("data");
            }

            return json;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal membaca respons JSON API SOTK: " + e.getMessage(),
                    e
            );
        }
    }
}
