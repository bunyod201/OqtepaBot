package org.example;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class MyBotService {


    public SendMessage kirish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Buyurtma berishni boshlash uchun \uD83D\uDED2 Buyurtma qilish tugmasini bosing\n" +
                " \n" +
                "Shuningdek, aksiyalarni ko'rishingiz va bizning filiallar bilan tanishishingiz mumkin\n" +
                "\n" +
                "Oqtepa Lavash menu");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Buyurtma berish");
        button.setCallbackData("buyurtmaberishId");
        row.add(button);


        button = new InlineKeyboardButton();
        button.setText("biz haqimizda");
        button.setCallbackData("bizhaqimizdaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("buyurtmalarim");
        button.setCallbackData("buyurtmalarimId");
        row.add(button);


        button = new InlineKeyboardButton();
        button.setText("Filiallar");
        button.setCallbackData("filiallarId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Fikir bildirish");
        button.setCallbackData("fikirbildirishId");
        row.add(button);


        button = new InlineKeyboardButton();
        button.setText("Sozlamalar");
        button.setCallbackData("sozlamalarId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage buyurtmaberishmenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Buyurtma turini tanlang");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();

        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("Yetkazib berish");
        row.add(button);
        rowList.add(row);


        KeyboardButton button1 = new KeyboardButton();
        button1.setText("Olib ketish");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("Ortga");
        row1.add(button2);
        rowList.add(row1);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }

    public SendMessage location(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Eltib berish uchun geo-joylashuvni jo'nating yoki manzilni tanlang");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("Share Location");
        button.setRequestLocation(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("Ortga qaytish");
        row1.add(button1);
        rowList.add(row1);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }

    public SendMessage LocationMenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Kategoriyalardan birini tanlang");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Tungi Toshkent boksi");
        button.setCallbackData("tungitoshkentId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("Kulgili narxlar");
        button.setCallbackData("kulgiliId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Zumrasha setlari");
        button.setCallbackData("zumrashaId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Limonadlar");
        button.setCallbackData("limonadId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Duetlar");
        button.setCallbackData("duetId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Alangali yangiliklar");
        button.setCallbackData("alangaliId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Barakali setlar");
        button.setCallbackData("barakaliId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Lavashlar");
        button.setCallbackData("lavashId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("barakali setlar");
        button.setCallbackData("barakaId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("lavashlar");
        button.setCallbackData("lavashId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("yangilangan burger");
        button.setCallbackData("yangilanganId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("burger va xod-doglar");
        button.setCallbackData("burgerId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText(" donorlar");
        button.setCallbackData("donorId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("tovuq");
        button.setCallbackData("tovuqId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("sneklar");
        button.setCallbackData("snekId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("salatlar");
        button.setCallbackData("salatId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("ichimliklar");
        button.setCallbackData("ichimlikId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("shrinliklar");
        button.setCallbackData("shrinlikId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("sovus");
        button.setCallbackData("sovusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("promo-kod");
        button.setCallbackData("promoKodId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("asosiy-menu");
        button.setCallbackData("asosiyId");
        row.add(button);
        rowList.add(row);


        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }


    public SendPhoto tungitoshkentMenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/2"));

        sendPhoto.setCaption("Tungi Toshkent boksi\n" +
                "Narxi:   70 000 so'm\n" +
                "Tavsif: Boks tarkibi: , \uD83C\uDF54 Oqtepa Burger , \uD83C\uDF57 Naggets (2 dona) , \uD83C\uDF5F Kichik kartoshka fri , \uD83C\uDF45 Ketchup , \uD83C\uDF81 Shokir stikerlar to‘plami , \uD83E\uDD64 Pepsi 0,25 l\n" +
                "Miqdorini tanlang yoki kiriting");




        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("➖");
        button.setCallbackData("tungiToshkentminusId");
        row.add(button);
        rowList.add(row);

        InlineKeyboardButton button1 = new InlineKeyboardButton();
        button1.setText("1");
        button1.setCallbackData("tungiToshkentId");
        row.add(button1);

        InlineKeyboardButton button2 = new InlineKeyboardButton();
        button2.setText("➕");
        button2.setCallbackData("tungiToshkentplusId");
        row.add(button2);




        row = new ArrayList<>();
        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton button3 = new InlineKeyboardButton();
        button3.setText("\uD83D\uDED2 Savatga qo'shish");
        button3.setCallbackData("tungiToshkentsavatgaId");
        row1.add(button3);
        rowList.add(row1);

        button = new InlineKeyboardButton();
        button.setText("Orqaga");
        button.setCallbackData("orqagaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto kulgilimenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/3"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "kulgili narxlar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("kulgili narxlar");
        button.setCallbackData("kulgiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("Orqaga");
        button.setCallbackData("orqagaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto zumrashamenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/3"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "zumrasha setlar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("zumrasha set narxlar");
        button.setCallbackData("zumrashaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("Orqaga");
        button.setCallbackData("orqagaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto limonadmenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/5"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "limonadlar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("limonad narxlar");
        button.setCallbackData("limonadId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("Orqaga");
        button.setCallbackData("orqagaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto duetmenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/6"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "duetlar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("duet narx");
        button.setCallbackData("duetId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("Orqaga");
        button.setCallbackData("orqagaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto alangamenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/7"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "alanga menu lar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("alanga narx");
        button.setCallbackData("duetId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("alanga menu");
        button.setCallbackData("alangaliId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto barakamenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/8"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "alanga menu lar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("baraka narx");
        button.setCallbackData("barakaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("baraka set menu");
        button.setCallbackData("barakaaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto lavashmenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/9"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "alanga menu lar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("lavash narx");
        button.setCallbackData("lavashId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();

        button = new InlineKeyboardButton();
        button.setText("lavash menu");
        button.setCallbackData("barakaaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto burgerrmenu(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/10"));

        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "yangilangan menu lar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("yangilangan burger narx");
        button.setCallbackData("burgerId");
        row.add(button);
        rowList.add(row);

        List<InlineKeyboardButton> row2 = new ArrayList<>();

        button = new InlineKeyboardButton();


        button.setText("burger menu");
        button.setCallbackData("barakaaId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;


    }

    public SendPhoto salatlar(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/12"));
        sendPhoto.setCaption("Kategoriyalardan birini tanlang\n" +
                "\n" +
                "\uD83E\uDD57 Salatlar");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Mujskoy kapriz");
        button.setCallbackData("kaprizId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("Sezar");
        button.setCallbackData("sezarId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Koul soul salat");
        button.setCallbackData("koulsoulId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("Qizil karam salati");
        button.setCallbackData("qizilkaramId");
        row.add(button);


        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    public SendPhoto salatlarkapriz(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/photosforBot9c/11"));
        sendPhoto.setCaption("Mujskoy Kapriz\n" +
                "Narxi:   39 000 so'm\n" +
                "Tavsif: Dudlangan kolbasa, kurka, qazi, pishloq, mayonez\n" +
                "Miqdorini tanlang yoki kiriting");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText(" - ");
        button.setCallbackData("minuskaprizId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText(" 0 ");
        button.setCallbackData("countId");
        row.add(button);


        button = new InlineKeyboardButton();
        button.setText(" + ");
        button.setCallbackData("plyuskaprizId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Savatga qo'shish");
        button.setCallbackData("savatId");
        row.add(button);
        rowList.add(row);


        inlineKeyboardMarkup.setKeyboard(rowList);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

}
