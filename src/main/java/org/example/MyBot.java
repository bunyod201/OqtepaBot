package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    MyBotService myBotService = new MyBotService();

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() &&  update.getMessage().hasText()){
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();


            if (text.equals("/start")){
                try {
                    execute(myBotService.kirish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("Yetkazib berish")){
                try {
                    execute(myBotService.location(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }



        } else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            String data = callbackQuery.getData();
            Long chatId = callbackQuery.getMessage().getChatId();


            if (data.equals("buyurtmaberishId")){
                try {
                    execute(myBotService.buyurtmaberishmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("tungitoshkentId")){
                try {
                    execute(myBotService.tungitoshkentMenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("kulgiliId")){
                try {
                    execute(myBotService.kulgilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("zumrashaId")){
                try {
                    execute(myBotService.zumrashamenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("limonadId")){
                try {
                    execute(myBotService.limonadmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("duetId")){
                try {
                    execute(myBotService.duetmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("yangiliklarId")){
                try {
                    execute(myBotService.alangamenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if(data.equals("alangaliId")){
                try {
                    execute(myBotService.alangamenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if(data.equals("barakaId")){
                try {
                    execute(myBotService.barakamenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if(data.equals("lavashId")){
                try {
                    execute(myBotService.lavashmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if(data.equals("burgerId")){
                try {
                    execute(myBotService.burgerrmenu (chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("salatId")){
                try {
                    execute(myBotService.salatlar(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("kaprizId")){
                try {
                    execute(myBotService.salatlarkapriz(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }





        }       if (update.hasMessage() && update.getMessage().hasLocation()){

            Long chatId = update.getMessage().getChatId();

            try {
                execute(myBotService.LocationMenu(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }


        }



    }

    @Override
    public String getBotUsername() {
        return "test9classBot";
    }

    @Override
    public String getBotToken() {
        return "8402933501:AAGTzjlQQMrIc8Pi7oXw_HRK2n8qmczlTFE";
    }
}
