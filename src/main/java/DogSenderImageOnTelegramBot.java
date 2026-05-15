import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class DogSenderImageOnTelegramBot extends TelegramLongPollingBot {
    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();
            String message = update.getMessage().getText();

            switch (message) {
                case "/start":
                    sendMessage(chatId, "Я - бот, который очень любит собачек и готов отправить вам фото из своей коллекции фотокарточек:)");
                    break;
                case "/help":
                    sendMessage(chatId, "Введите название породы на английском языке (например sheepdog), а дальше я подберу вам интересную фотокарточку...");
                    break;
                default:
                    String image = UtilDog.getDogImage(message);
                    sendMessage(chatId, image);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "dogGeneretedImageOnRequestbot";
    }

    @Override
    public String getBotToken() {
        return "токен-бота";
    }

    void sendMessage(long chatId, String message) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(message);

        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
