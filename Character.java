package model;

import java.util.Random;

public class Character {
    private final String name;
    private final Shelter shelter;
    private int regretLevel = 0;

    public Character(String name, Shelter shelter) {
        this.name = name;
        this.shelter = shelter;
    }

    public void expandCave() { //пещера расширить
        shelter.expandCave();
        System.out.println(name + " расширил пещеру за своей палаткой.");
        System.out.println("Теперь в ней можно хранить припасы и укрыться от дождя.");
    }

    public void buildStorage() {
        System.out.println(name + " соорудил деревянный ящик для инструментов.");
        System.out.println("Всё теперь лежит в порядке — даже гвозди подписаны!");
    }

    public void fortifyShelter() {
        System.out.println("\n" + name + " осмотрел своё жилище и задумался:");
        System.out.println("«Мне нужно было только обеспечить себе безопасное убежище на случай их высадки на остров...»");
        System.out.println("Он вспомнил, как двенадцать лет назад посадил деревья вдоль ограды.");

        try {
            TreeLine trees = new TreeLine(TreeDensity.HIGH);
            trees.fortify();
            if (trees.isReliable()) {
                shelter.addFortification(trees);
                System.out.println("\nТак он и сделал: забил колья в промежутки между деревьями.");
                System.out.println("Получилась сплошная, крепкая стена — надёжнее любой постройки!");
            } else {
                throw new SurvivalException("Деревья не подходят для укрепления!");
            }
        } catch (SurvivalException e) {
            System.out.println(name + " вздохнул и решил попробовать завтра.");
        }

        if (new Random().nextBoolean()) {
            System.out.println("\n" + name + " проверил запасы и добавил ещё несколько кольев.");
            System.out.println("Теперь укрепление выдержит даже шторм!");
        }
    }

    public void feelRegret(String reason) {
        regretLevel = Math.min(10, regretLevel + 3);
        System.out.println("\n" + name + " горько пожалел: «" + reason + "»");
        if (regretLevel >= 8) {
            System.out.println("Сожаление терзает его душу. Нужно срочно всё исправить!");
        }
    }

    public int getRegretLevel() {
        return regretLevel;
    }
}
