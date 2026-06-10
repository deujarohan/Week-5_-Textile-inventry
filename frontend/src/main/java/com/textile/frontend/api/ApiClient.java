package com.textile.frontend.api;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

public final class ApiClient {
    private static final ApiClient INSTANCE = new ApiClient();
    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private final ObjectMapper json = new ObjectMapper().registerModule(new JavaTimeModule());
    private final String baseUrl = System.getProperty("textile.api", "http://localhost:8080/api");
    private volatile String token;
    private ApiClient() {}
    public static ApiClient get() { return INSTANCE; }

    public void login(String email, String password) throws IOException, InterruptedException {
        JsonNode response = send("/auth/login", "POST", json.createObjectNode().put("email", email).put("password", password).toString());
        token = response.get("token").asText();
    }
    public JsonNode get(String path) throws IOException, InterruptedException { return send(path, "GET", null); }
    public JsonNode post(String path, Object body) throws IOException, InterruptedException { return send(path, "POST", write(body)); }
    public JsonNode put(String path, Object body) throws IOException, InterruptedException { return send(path, "PUT", write(body)); }
    public void delete(String path) throws IOException, InterruptedException { send(path, "DELETE", null); }
    public <T> List<T> getList(String path, Class<T> type) throws IOException, InterruptedException {
        JavaType listType = json.getTypeFactory().constructCollectionType(List.class, type);
        return json.readValue(get(path).traverse(json), listType);
    }
    private String write(Object body) throws IOException { return json.writeValueAsString(body); }
    private JsonNode send(String path, String method, String body) throws IOException, InterruptedException {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(baseUrl + path)).timeout(Duration.ofSeconds(30))
                .header("Accept", "application/json");
        if (token != null) builder.header("Authorization", "Bearer " + token);
        if (body == null) builder.method(method, HttpRequest.BodyPublishers.noBody());
        else builder.header("Content-Type", "application/json").method(method, HttpRequest.BodyPublishers.ofString(body));
        HttpResponse<String> response = http.send(builder.build(), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new ApiException(response.statusCode(), response.body());
        }
        return response.body().isBlank() ? json.createObjectNode() : json.readTree(response.body());
    }
    public static final class ApiException extends IOException {
        private final int status;
        public ApiException(int status, String body) { super("API request failed (" + status + "): " + body); this.status = status; }
        public int status() { return status; }
    }
}
