package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {

    private static final String baseUrl = "https://cloud-api.yandex.net";
    private static final String token = System.getenv("YANDEX_TOKEN");

    static {
        RestAssured.baseURI = baseUrl;
        if (token == null || token.isEmpty()) {
            throw new RuntimeException("Переменная окружения YANDEX_TOKEN не задана");
        }
    }

    public static Response createFolder(String folderName) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("path", folderName)
                .put("/v1/disk/resources");
    }

    public static Response getFolder(String folderName) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("path", folderName)
                .get("/v1/disk/resources");
    }

    public static Response deleteFolder(String folderName) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("path", folderName)
                .delete("/v1/disk/resources");
    }

    public static Response createFolderWithPost(String folderName) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("path", folderName)
                .post("/v1/disk/resources");
    }
}