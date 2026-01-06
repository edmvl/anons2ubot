package ru.zhendozzz.bot.telegram.anons2ubot.processor;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.zhendozzz.bot.telegram.anons2ubot.handler.MessageHandler;

@Component
public class DefaultProcessor implements Processor {

    private final MessageHandler messageHandler;

    public DefaultProcessor(MessageHandler messageHandler) {
        this.messageHandler = messageHandler;
    }

    @Override
    public void executeMessage(Update update) {
        messageHandler.choose(update);
    }


}
