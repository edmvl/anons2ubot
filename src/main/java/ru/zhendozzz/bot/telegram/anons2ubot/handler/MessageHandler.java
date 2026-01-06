package ru.zhendozzz.bot.telegram.anons2ubot.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@Slf4j
public class MessageHandler implements Handler<Update> {

    @Override
    public void choose(Update update) {
        System.out.println(update.getMessage().getChatId() + " " + update.getMessage().getText());
    }
}
