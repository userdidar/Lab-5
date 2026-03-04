package managers;// managers.ScriptManager.java
import interfaces.IScriptManager;

import java.util.HashSet;
import java.util.Set;

public class ScriptManager implements IScriptManager {
    private Set<String> scriptStack = new HashSet<>();

    @Override
    public boolean isScriptRunning(String filename) {
        return scriptStack.contains(filename);
    }

    @Override
    public void addScriptToStack(String filename) {
        scriptStack.add(filename);
    }

    @Override
    public void removeScriptFromStack(String filename) {
        scriptStack.remove(filename);
    }

    @Override
    public Set<String> getScriptStack() {
        return new HashSet<>(scriptStack);
    }
}