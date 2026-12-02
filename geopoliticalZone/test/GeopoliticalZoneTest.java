import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNull;

public class GeopoliticalZoneTest {

    GeopoliticalZoneFinder finder = new GeopoliticalZoneFinder();

    @Test
    public void testThat_OgunState_BelongsToSouthWest() {

        GeopoliticalZone result = finder.findZone("Ogun");

        assertEquals(GeopoliticalZone.SOUTH_WEST, result);
    }

    @Test
    public void testThat_KanoBelongs_ToNorthWest() {

        GeopoliticalZone result = finder.findZone("Kano");

        assertEquals(GeopoliticalZone.NORTH_WEST, result);
    }

    @Test
    public void testThat_AbiaBelongs_ToSouthEast() {

        GeopoliticalZone result = finder.findZone("Abia");

        assertEquals(GeopoliticalZone.SOUTH_EAST, result);
    }

    @Test
    public void testThat_RiversBelongs_ToSouthSouth() {

        GeopoliticalZone result = finder.findZone("Rivers");

        assertEquals(GeopoliticalZone.SOUTH_SOUTH, result);
    }

    @Test
    public void testThat_AdamawaBelongs_ToNorthEast() {

        GeopoliticalZone result = finder.findZone("Adamawa");

        assertEquals(GeopoliticalZone.NORTH_EAST, result);
    }

    @Test
    public void testThat_BenueBelongs_ToNorthCentral() {

        GeopoliticalZone result = finder.findZone("Benue");

        assertEquals(GeopoliticalZone.NORTH_CENTRAL, result);
    }

    @Test
    public void testForInvalidState() {

        GeopoliticalZone result = finder.findZone("London");

        assertNull(result);
    }

    @Test
    public void testForEmptyState() {

        GeopoliticalZone result = finder.findZone("");

        assertNull(result);
    }
}
