package org.example;

import com.scuola.telegram.bot.BotCiaoBot;
import com.scuola.telegram.config.ConfigurationManager;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;

public class Main {
    static void main() {

        ConfigurationManager config = ConfigurationManager.getInstance();
        String botToken = config.getBotToken();

        try (TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication()) {

            /
            botsApplication.registerBot(botToken, new BotCiaoBot(botToken));

            System.out.println(" Bot @" + config.getBotUsername() + " avviato con successo (v10.3.0)!");

            Thread.currentThread().join();
        } catch (Exception e) {
            System.err.println(" Errore durante l'esecuzione del bot:");
            e.printStackTrace();
        }
    }
}
