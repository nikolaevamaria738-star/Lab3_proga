package model;

public class Wall extends AbstractStructure implements Fortification {
    private final String name;

    public Wall(String name) {
        this.name = name;
    }

    @Override
    public void fortify() {
        System.out.println("Воздвигаю новую стену " + name + "...");
        isBuilt = true;
    }

    @Override
    public boolean isComplete() {
        return isBuilt;
    }

    @Override
    public boolean isReliable() {
        return isBuilt; //cтена надёжна, eсли построена
    }

    @Override
    public String toString() {
        return "Wall{name='" + name + "', built=" + isBuilt + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //проверка на ссылочную идентичность
        if (o == null || getClass() != o.getClass()) return false;
        Wall wall = (Wall) o;
        return isBuilt == wall.isBuilt && name.equals(wall.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}