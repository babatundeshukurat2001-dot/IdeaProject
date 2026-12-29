package friendlyNeighbour.data.models;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;


public class LandlordTest {

    @Test
   public void testThatSystemShouldCreateLandlordWhenValidDetailsAreProvided() {

        Landlord landlord = new Landlord(1, "Mr Ajape", "08098765432");

        assertEquals(landlord.getUserId(), 1);
        assertEquals("Mr Ajape", landlord.getFullName());
        assertEquals("08098765432", landlord.getPhoneNumber());
    }

    @Test
    public void testThatSystemShouldUpdateFullNameWhenNewNameIsProvided() {

        Landlord landlord = new Landlord(
                1, "Mr Ajape", "08098765432"
        );

        landlord.setFullName("Mr Johnson");

        assertEquals("Mr Johnson", landlord.getFullName());
    }

    @Test
    public void testThatSystemShouldUpdatePhoneNumberWhenNewPhoneNumberIsProvided() {

        Landlord landlord = new Landlord(
                1, "Mr Ajape", "08098765432"
        );

        landlord.setPhoneNumber("08123456789");

        assertEquals("08123456789", landlord.getPhoneNumber());
    }
}