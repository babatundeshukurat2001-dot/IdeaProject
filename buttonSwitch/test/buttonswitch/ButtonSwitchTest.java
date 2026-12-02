package buttonswitch;

import buttonswtich.ButtonSwitch;
import buttonswtich.DeviceState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonSwitchTest {

    private ButtonSwitch buttonSwitch;

    @BeforeEach
    public void setUp() {
       buttonSwitch  = new ButtonSwitch();
    }

    @Test
    public void testThatIHaveADevice_TheButtonSwitchIsOff() {

        assertEquals(DeviceState.OFF, buttonSwitch.getState());
    }

    @Test
    public void testThatIHaveADevice_TheButtonChangesFromOffToAutoOff() {

        buttonSwitch.pressButton();

        assertEquals(DeviceState.AUTO_OFF, buttonSwitch.getState());
    }


    @Test
    public void testThatIHaveADevice_TheButtonChangesFromAutoOffToOn() {

        buttonSwitch.pressButton();
        buttonSwitch.pressButton();

        assertEquals(DeviceState.ON, buttonSwitch.getState());
    }

    @Test
    public void testThatIHaveADevice_TheButtonChangesFromOnToOnAuto() {

        buttonSwitch.pressButton();
        buttonSwitch.pressButton();
        buttonSwitch.pressButton();

        assertEquals(DeviceState.ON_AUTO, buttonSwitch.getState());
    }

    @Test
    public void testThatIHaveADevice_TheButtonChangesFromOnAutoToOff() {

        buttonSwitch.pressButton();
        buttonSwitch.pressButton();
        buttonSwitch.pressButton();
        buttonSwitch.pressButton();

        assertEquals(DeviceState.OFF, buttonSwitch.getState());
    }

    @Test
    public void testThatIHaveADevice_TheButtonCompletesTwoCycles() {

        for (int count = 0; count < 8; count++) {
            buttonSwitch.pressButton();
        }

        assertEquals(DeviceState.OFF, buttonSwitch.getState());
    }

    @Test
    public void testThatIHaveADevice_TheButtonPressChangesState() {

        DeviceState previousState = buttonSwitch.getState();

        buttonSwitch.pressButton();

        assertNotEquals(previousState, buttonSwitch.getState());
    }
}