package ru.zhendozzz.bot.telegram.anons2ubot.processor;

import org.telegram.telegrambots.meta.api.objects.Update;

public interface Processor {

    void executeMessage(Update message);

    default void process(Update update) {
        if (update.hasMessage()) {
            executeMessage(update);
        }
    }

}
