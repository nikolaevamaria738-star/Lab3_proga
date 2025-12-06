package model;

import java.util.Random;

public class RandomEvent {
    public void occur() {
        String[] events = {
            "Ветер ласкает деревья. Сегодня прекрасный день.",
            "Вдалеке слышен рёв диких зверей. Нужно укрепить убежище!",
            "Прошёл ураган! Некоторые деревья повалены.",
            "Нашёл бочку с припасами на берегу. Где же их хранить?",
            "Слышу грохот! Что же тут происходит..."
        };
        Random rand = new Random();
        System.out.println("→ " + events[rand.nextInt(4)]);
    }
}