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

    // ===== v1/disk/resources =====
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

    // ===== v1/disk/public/resources =====
    public static Response getPublicResource(String publicKey) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("public_key", publicKey)
                .get("/v1/disk/public/resources");
    }

    public static Response savePublicResourceToDisk(String publicKey, String path) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("public_key", publicKey)
                .queryParam("path", path)
                .post("/v1/disk/public/resources/save-to-disk");
    }

    // ===== v1/disk/trash/resources =====
    public static Response getTrash() {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .get("/v1/disk/trash/resources");
    }

    public static Response deleteTrash() {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .delete("/v1/disk/trash/resources");
    }

    public static Response restoreFromTrash(String path) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .queryParam("path", path)
                .put("/v1/disk/trash/resources/restore");
    }

    // ===== v1/disk/operations/{operation_id} =====
    public static Response getOperationStatus(String operationId) {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .get("/v1/disk/operations/" + operationId);
    }

    // ===== v1/disk =====
    public static Response getDiskInfo() {
        return RestAssured
                .given()
                .header("Authorization", "OAuth " + token)
                .get("/v1/disk");
    }
}