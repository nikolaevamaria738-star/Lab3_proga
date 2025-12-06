import model.*;
import model.Character;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Остров. День 1200. ===\n");
        
        Shelter shelter = new Shelter(new Location(5, 7));
        Character robinson = new Character("Робинзон", shelter);

        // Случайное событие
        new RandomEvent().occur();

        // Действия героя
        robinson.expandCave();
        robinson.feelRegret("зачем я расширил пещеру и вывел из неё ход наружу, за пределами моего укрепления...");
        robinson.buildStorage();
        robinson.fortifyShelter();

        System.out.println("\n=== Итог дня ===");
        System.out.println("Уровень сожаления: " + robinson.getRegretLevel() + "/10");
        System.out.println("Убежище: " + 
            (shelter.isSecure() ? "надёжно защищено" : "требует укрепления"));
        System.out.println("Выход из пещеры внутри укрепления: " + shelter.isCaveExitInside());
    }
}