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
}