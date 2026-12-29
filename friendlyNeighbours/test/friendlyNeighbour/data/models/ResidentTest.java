package friendlyNeighbour.data.models;


import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class ResidentTest {

    @Test
   public void testThatSystemShouldCreateResidentWhenValidDetailsAreProvided() {

        Resident resident = new Resident(1, "Opeyemi Babatunde",
                "08012345678", "Room 1");

        assertEquals(1, resident.getUserId());
        assertEquals("Opeyemi Babatunde", resident.getFullName());
        assertEquals("08012345678", resident.getPhoneNumber());
        assertEquals("Room 1", resident.getRoomNumber());
    }

    @Test
   public void testThatSystemShouldUpdateFullNameWhenNewNameIsProvided() {

        Resident resident = new Resident(
                1, "Opeyemi Babatunde", "08012345678", "Room 1"
        );

        resident.setFullName("James Doe");

        assertEquals("James Doe", resident.getFullName());
    }

    @Test
   public void testThatSystemShouldUpdatePhoneNumberWhenNewPhoneNumberIsProvided() {

        Resident resident = new Resident(
                1, "Opeyemi Babatunde", "08012345678", "Room 1"
        );

        resident.setPhoneNumber("09012345678");

        assertEquals("09012345678", resident.getPhoneNumber());
    }

    @Test
   public void testThatSystemShouldUpdateRoomNumberWhenNewRoomNumberIsProvided() {

        Resident resident = new Resident(
                1, "Opeyemi Babatunde", "08012345678", "Room 1"
        );

        resident.setRoomNumber("Room 2");

        assertEquals("Room 2", resident.getRoomNumber());
    }
}