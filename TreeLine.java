package model;
import java.util.Objects;

public class TreeLine extends AbstractStructure implements Fortification {
    private static final int TREE_AGE = 12; 
    private final TreeDensity density;
    private boolean reinforced = false; //укреплены ли деревья

    public TreeLine(TreeDensity density) {
        this.density = density;
    }


    @Override
    public void fortify() {
        System.out.println("Деревья разрослись так сильно, что образовали густой полукруг.");
        System.out.println("Их стволы — толще руки, ветви — непроходимы.");
        if (density == TreeDensity.HIGH) {
            System.out.println("Остаётся лишь забить колья в редкие промежутки...");
            reinforced = true;
            isBuilt = true;
        } else {
            System.out.println("Но деревья слишком редкие — колья не помогут.");
        }
    }

    @Override
    public boolean isComplete() {
        return reinforced;
    }

    @Override
    public boolean isReliable() {
        return TREE_AGE >= 12 && density == TreeDensity.HIGH && reinforced;
    }

    @Override
    public String toString() {
        return "TreeLine{density=" + density + ", age=" + TREE_AGE + " лет, reinforced=" + reinforced + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TreeLine that = (TreeLine) o;
        return density == that.density && reinforced == that.reinforced;
    }

    @Override
    public int hashCode() {
        return Objects.hash(density, reinforced);
    }
}