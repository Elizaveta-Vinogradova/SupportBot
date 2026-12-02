package bot.services;

/**
 * Интерфейс для бота, чтобы он отправлял сообщения
 */
public interface SendBotMessageService {

    /**
     * Отправить сообщения
     * @param chatId - номер чата
     * @param message - сообщение
     */
    void sendMessage(String chatId, String message);
}
