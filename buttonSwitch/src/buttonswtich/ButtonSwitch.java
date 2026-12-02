package buttonswtich;

public class ButtonSwitch {

    private DeviceState[] states = {
            DeviceState.OFF,
            DeviceState.AUTO_OFF,
            DeviceState.ON,
            DeviceState.ON_AUTO
    };

    private int currentState = 0;

    public void pressButton() {
        currentState = (currentState + 1) % states.length;
    }

    public DeviceState getState() {
        return states[currentState];
    }
}