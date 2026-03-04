package interfaces;// interfaces.IScriptManager.java
import java.util.Set;
import models.Person;

public interface IScriptManager {
    boolean isScriptRunning(String filename);
    void addScriptToStack(String filename);
    void removeScriptFromStack(String filename);
    Set<String> getScriptStack();
}