package sa.telgram.bot.controller;


import lombok.SneakyThrows;
import org.springframework.scheduling.annotation.Scheduled;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendDocument;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Document;
import org.telegram.telegrambots.meta.api.objects.File;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import sa.telgram.bot.core.annotation.MessageMapping;
import sa.telgram.bot.core.annotation.TelegramBotController;
import sa.telgram.bot.core.model.TelegramMessage;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@TelegramBotController
public record ChatController(TelegramClient bot) {

    @SneakyThrows
    void handler(TelegramMessage message, String functionName) {
        var update = message.getUpdate();
        var run = SendMessage.builder()
                             .chatId(update.getMessage().getChatId())
                             .text(update.getMessage()
                                         .getText() + "\n" + message.getState() + "\n" + LocalDateTime.now() + "\n" + message.getRoles() + "\n" + functionName)
                             .build();
        bot.execute(run);
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendMessage() throws TelegramApiException {
        bot.execute(SendMessage.builder()
                               .chatId(83940901L)
                               .text(LocalDateTime.now()
                                                  .format(DateTimeFormatter.ofPattern(
                                                          "yyyy-MM-dd\nHH:mm:ss")))
                               .build());
    }

    @MessageMapping(messageRegex = "^(https?):\\/\\/([a-zA-Z0-9.-]+)(:[0-9]+)?(\\/[^?#]*\\.[a-zA-Z0-9]+)([?#].*)?$")
    public void url(TelegramMessage message) throws TelegramApiException {
        Update update = message.getUpdate();
        String link = message.getUpdate().getMessage().getText();
        try {
            String[] links = link.split("/");
            bot.execute(SendChatAction.builder()
                                      .chatId(update.getMessage().getChatId())
                                      .action(ActionType.UPLOAD_DOCUMENT.toString())
                                      .build());

            var request = SendDocument.builder()
                                      .chatId(update.getMessage().getChatId())
                                      .caption("your file is uploaded to telegram")
                                      .document(new InputFile(getInputStreamFromUrl(link),
                                                              Instant.now().toString() + links[links.length - 1]))
                                      .build();
            bot.execute(request);
        } catch (Exception e) {
            bot.execute(SendMessage.builder()
                                   .chatId(update.getMessage().getChatId())
                                   .text(update.getMessage().getText() +
                                         "\n" +
                                         LocalDateTime.now() +
                                         "\n" +
                                         e.getMessage())
                                   .build());
        }
    }

    /**
     * Downloads a file from the specified URL and returns its content as an InputStream.
     * The InputStream is retrieved directly from the established HTTP connection.
     *
     * IMPORTANT: The caller MUST close the returned InputStream (preferably using
     * try-with-resources), which will also disconnect the underlying HTTP connection.
     *
     * @param fileUrl The URL of the file to download.
     * @return An InputStream containing the file's data.
     * @throws IOException If a network or IO error occurs, or if the HTTP status
     * code is not in the success range (200-299).
     */
    public static InputStream getInputStreamFromUrl(String fileUrl) throws IOException {
        if (fileUrl == null || fileUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("File URL cannot be null or empty.");
        }

        HttpURLConnection connection = null;
        try {
            // 1. Create URL and connection
            URL url = new URL(fileUrl);
            connection = (HttpURLConnection) url.openConnection();

            // Set properties for connection and reading
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000); // 5 seconds connect timeout
            connection.setReadTimeout(10000);  // 10 seconds read timeout

            connection.connect();

            // 2. Check the HTTP response status code
            int responseCode = connection.getResponseCode();

            // Check for success codes (200-299)
            if (responseCode >= 200 && responseCode < 300) {
                // Success: return the stream
                return connection.getInputStream();
            } else {
                // Failure: disconnect and throw a descriptive exception
                String errorMessage = "Failed to download file. HTTP response code: " + responseCode;
                connection.disconnect();
                throw new IOException(errorMessage);
            }
        } catch (IOException e) {
            // If any exception occurs before successfully returning the InputStream,
            // ensure the connection is disconnected.
            if (connection != null) {
                connection.disconnect();
            }
            throw e; // Re-throw the exception for the caller to handle
        }
    }
}
