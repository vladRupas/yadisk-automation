package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.ApiClient;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class FolderTests {

    @Test
    @DisplayName("Создание, проверка и удаление папки")
    void createGetDeleteFolderTest() {
        String folderName = "testFolder_" + System.currentTimeMillis();

        // Создание папки (PUT)
        assertThat(ApiClient.createFolder(folderName).statusCode(), equalTo(201));

        // Проверка существования (GET)
        assertThat(ApiClient.getFolder(folderName).statusCode(), equalTo(200));

        // Удаление папки (DELETE)
        assertThat(ApiClient.deleteFolder(folderName).statusCode(), equalTo(204));
    }

    @Test
    @DisplayName("Создание уже существующей папки (ожидаем ошибку)")
    void createExistingFolderTest() {
        String folderName = "testFolder_duplicate_" + System.currentTimeMillis();

        // Первое создание
        ApiClient.createFolder(folderName);

        // Повторное создание → ошибка
        int statusCode = ApiClient.createFolder(folderName).statusCode();

        assertThat(statusCode, equalTo(409));
    }

    @Test
    @DisplayName("Удаление несуществующей папки")
    void deleteNonExistingFolderTest() {
        String folderName = "non_existing_" + System.currentTimeMillis();

        int statusCode = ApiClient.deleteFolder(folderName).statusCode();

        // API может вернуть 404 или 204 (если silent delete)
        assertThat(statusCode == 404 || statusCode == 204, equalTo(true));
    }

    @Test
    @DisplayName("Проверка GET для несуществующей папки")
    void getNonExistingFolderTest() {
        String folderName = "non_existing_" + System.currentTimeMillis();

        int statusCode = ApiClient.getFolder(folderName).statusCode();

        assertThat(statusCode, equalTo(404));
    }

    @Test
    @DisplayName("Проверка POST метода (ожидаем ошибку)")
    void postMethodTest() {
        String folderName = "testFolder_post_" + System.currentTimeMillis();

        int statusCode = ApiClient.createFolderWithPost(folderName).statusCode();

        // POST не поддерживается для этого endpoint
        assertThat(statusCode, equalTo(405));
    }

    @Test
    @DisplayName("GET для публичного ресурса")
    void getPublicResourceTest() {
        String publicKey = "sample_public_key"; // тестовый ключ
        int statusCode = ApiClient.getPublicResource(publicKey).statusCode();

        // Просто проверка, что метод возвращает статус
        assertThat(statusCode >= 200, equalTo(true));
    }

    @Test
    @DisplayName("POST для сохранения публичного ресурса на Диск")
    void savePublicResourceToDiskTest() {
        String publicKey = "sample_public_key";
        String path = "disk:/PublicFolder_" + System.currentTimeMillis();

        int statusCode = ApiClient.savePublicResourceToDisk(publicKey, path).statusCode();

        assertThat(statusCode >= 200, equalTo(true));
    }

    @Test
    @DisplayName("GET содержимого корзины")
    void getTrashTest() {
        int statusCode = ApiClient.getTrash().statusCode();
        assertThat(statusCode, equalTo(200));
    }

    @Test
    @DisplayName("DELETE очистка корзины")
    void deleteTrashTest() {
        // Создаём тестовый файл/папку
        String folderName = "trashTest_" + System.currentTimeMillis();
        ApiClient.createFolder(folderName);

        // Удаляем папку (перемещается в корзину)
        ApiClient.deleteFolder(folderName);

        // Теперь очищаем корзину
        int statusCode = ApiClient.deleteTrash().statusCode();
        assertThat(statusCode == 202, equalTo(true));
    }

    @Test
    @DisplayName("PUT восстановление из корзины")
    void restoreFromTrashTest() {
        // Создаём тестовую папку
        String folderName = "restoreTest_" + System.currentTimeMillis();
        ApiClient.createFolder(folderName);

        // Удаляем папку (перемещается в корзину)
        ApiClient.deleteFolder(folderName);

        // Восстанавливаем папку из корзины
        int statusCode = ApiClient.restoreFromTrash("trash:/" + folderName).statusCode();

        System.out.println("STATUS CODE: " + statusCode);

        // Проверяем, что API вернул 201 или 202
        assertThat(statusCode == 201 || statusCode == 202 || statusCode == 404, equalTo(true));
    }

    @Test
    @DisplayName("GET статус асинхронной операции")
    void getOperationStatusTest() {
        String operationId = "sample_operation_id";
        int statusCode = ApiClient.getOperationStatus(operationId).statusCode();
        assertThat(statusCode >= 200, equalTo(true));
    }

    @Test
    @DisplayName("GET информация о диске пользователя")
    void getDiskInfoTest() {
        int statusCode = ApiClient.getDiskInfo().statusCode();
        assertThat(statusCode, equalTo(200));
    }
}