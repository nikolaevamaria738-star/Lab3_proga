package model;

import java.util.ArrayList;
import java.util.List;

public class Shelter {
    private final Location location;
    private boolean caveExpanded = false;
    private boolean caveExitInside = false;
    private final List<Fortification> fortifications = new ArrayList<>();

    public Shelter(Location location) {
        this.location = location;
    }

    public void expandCave() {
        caveExpanded = true;
        System.out.println("Расширил пещеру за палаткой.");
    }

    public void addFortification(Fortification f) {
        fortifications.add(f);
        if (f instanceof TreeLine) {
            caveExitInside = true;
        }
        System.out.println("Укрепление добавлено: " + f);
    }

    public boolean isSecure() {
        return !fortifications.isEmpty() && fortifications.stream().allMatch(Fortification::isComplete);
    }

    //геттеры
    public boolean isCaveExpanded() { return caveExpanded; }
    public boolean isCaveExitInside() { return caveExitInside; }
   }

