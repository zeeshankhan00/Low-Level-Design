package CommandPattern;
import java.util.*;

// ======== Receiver Classes ============
// Basic Light & AC on/Off commands

class Light{
    public void on(){
        System.out.println("Light is Switched On...");
    }

    public void off(){
        System.out.println("Light is Switched Off...");
    }
}

class AC{
    public void on(){
        System.out.println("AC is Switched On...");
    }
    public void off(){
        System.out.println("AC is Switched Off...");
    }
}

// ===== Command Interface =========
interface command{
    void execute();
    void undo();
}

// ======= Concrete command for Light On/Off =========
class LightOnCommand implements command{
    private Light light;
    public LightOnCommand(Light light){
        this.light = light;
    }
    @Override
    public void execute() {
        light.on();
    }
    @Override
    public void undo() {
        light.off();
    }
}

class LightOffCommand implements command{
    private Light light;
    public LightOffCommand(Light light){
        this.light = light;
    }
    @Override
    public void execute() {
        light.off();
    }
    @Override
    public void undo() {
        light.on();
    }
}

// ======= Concrete Command for AC on/off ========
class ACOnCommand implements command{
    private AC ac;

    public ACOnCommand(AC ac){
        this.ac = ac;
    }
    @Override
    public void execute() {
        ac.on();
    }
    @Override
    public void undo() {
        ac.off();
    }
}

class ACOffCommand implements command{
    private AC ac;
    public ACOffCommand(AC ac){
        this.ac = ac;
    }
    @Override
    public void execute() {
        ac.off();
    }
    @Override
    public void undo() {
        ac.on();
    }
}

// ====== Remote Control Class (Invoker) ===========

class RemoteControl{
    private command buttons[] = new command[4];
    private Stack<command> commandHistory = new Stack<command>();

    // Assign command to slot
    public void setCommand(int slot, command cmd){
        buttons[slot] = cmd;
    }

    // Press the button to execute the command
    public void pressButton(int slot){
        if(buttons[slot] != null){
            buttons[slot].execute();
            commandHistory.push(buttons[slot]);
        }
        else{
            System.out.println("No Command pressed");
        }
    }

    //Undo the last action
    public void undoLastCommand(){
        if(!commandHistory.isEmpty()){
            commandHistory.pop().undo();
        }
        else{
            System.out.println("No Commands Available");
        }
    }

}

public class CommandDesignPattern {
    public static void main(String[] args) {
        Light light = new Light();
        AC ac = new AC();

        command lightOn  = new LightOnCommand(light);
        command lightOff = new LightOffCommand(light);
        command acOn  = new ACOnCommand(ac);
        command acOff = new ACOffCommand(ac);

        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(0, lightOn);
        remoteControl.setCommand(1, lightOff);
        remoteControl.setCommand(2, acOn);
        remoteControl.setCommand(3, acOff);

        remoteControl.pressButton(0); // Light ON
        remoteControl.pressButton(2); // Ac On
        remoteControl.pressButton(1); // Light Off
        remoteControl.undoLastCommand();
    }
}
