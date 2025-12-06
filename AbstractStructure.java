package model;

public abstract class AbstractStructure {
    protected boolean isBuilt = false;

    public abstract boolean isReliable();

    public boolean isBuilt() {
        return isBuilt;
    }
}