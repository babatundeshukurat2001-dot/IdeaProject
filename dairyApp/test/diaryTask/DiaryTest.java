package diaryTask;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary myDiary;
    @BeforeEach
    public void setUp() {
        myDiary = new Diary("shuksbaby" , "opeyemi");
        assertFalse(myDiary.isLocked());

    }

    @Test
    public void testThatICreateMyDiary_AndItIsLocked_IOpenIt_ItOpens() {
        assertFalse(myDiary.isLocked());

        myDiary.unLockDiary("opeyemi");
        assertTrue(myDiary.isLocked());

    }

    @Test
    public void testThatICreateMyDiary_AndItIsLocked_IOpenIt_AndInputedTheWrongPassword_ItThrowsAnException_AndDoNotOpen() {
        assertFalse(myDiary.isLocked());

        assertThrows(IllegalArgumentException.class , () -> myDiary.unLockDiary("correctpassword"));
        assertFalse(myDiary.isLocked());

    }
    @Test
    public void testThatICreateMyDiary_AndItIsLocked_IOpenIt_ItOpens_ILockIt_ItLocks() {
        assertFalse(myDiary.isLocked());

        myDiary.unLockDiary("opeyemi");
        assertTrue(myDiary.isLocked());

        myDiary.lockDiary();
        assertFalse(myDiary.isLocked());

    }

    @Test
    public void testThatIHaveADiary_IUnlockIt_ICreateAnEntry_ItWasCreated() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");

        assertEquals(1 , myDiary.getNumberOfRegisteredEntries());

    }

    @Test
    public void testThatIHaveADiary_IDidNotUnlockIt_ICreateAnEntry_ItThrowsAnException_AndWasNotCreated() {
        assertThrows(IllegalArgumentException.class, () -> myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful"));

        assertEquals(0 , myDiary.getNumberOfRegisteredEntries());

    }

    @Test
    public void testThatIHaveADiary_IUnlockIt_MoreThanOnePersonCreateAnEntry_ItWasCreated() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals(1 , myDiary.getNumberOfRegisteredEntries());

        Entry bobby = myDiary.createEntry("Worst day" , "I'm broke");
        assertEquals(2 , myDiary.getNumberOfRegisteredEntries());

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IWantToGetMyEntryDetails_IGetIt() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals(bob , myDiary.findEntryById(bob.getId()));

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_ILockMyDiary_IWantToGetMyEntryDetails_ItThrowsAnException_IDidNotGetIt() {
        myDiary.unLockDiary("opeyemi");
        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");

        myDiary.lockDiary();
        assertThrows(IllegalArgumentException.class , () -> myDiary.findEntryById(bob.getId()));

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IWantToGetMyEntryDetails_IPassInTheWrongId_IDidNotGetIt() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertThrows(IllegalArgumentException.class , () -> myDiary.findEntryById(24688));

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IWantToUpdateMyEntryDetails_IGotItUpdated() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals("Beautiful day" , bob.getTitle());

        myDiary.updateEntry(bob.getId() , "Graduation" , "I'm so glad");
        assertEquals("Graduation" , bob.getTitle());

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IWantToUpdateMyEntryDetails_IPassInTheWrongId_IThrowsAnException_ItDidWasNotUpdated() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals("Beautiful day" , bob.getTitle());

        assertThrows(IllegalArgumentException.class , () -> myDiary.updateEntry(20005 , "Graduation" , "I'm so glad"));
        assertEquals("Beautiful day" , bob.getTitle());

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IDeletedIt_ItWasGone() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals(1 , myDiary.getNumberOfRegisteredEntries());

        Entry bobby = myDiary.createEntry("Worst day" , "I'm broke");
        assertEquals(2 , myDiary.getNumberOfRegisteredEntries());

        myDiary.deleteEntry(bob.getId());
        assertEquals(1 , myDiary.getNumberOfRegisteredEntries());

    }

    @Test
    public void testThatIUnlockMyDiary_ICreateAnEntry_ItWasCreated_IDeletedIt_AndIPassedInTheWrongId_ItThrowsAnException_ItDidNotDelete() {
        myDiary.unLockDiary("opeyemi");

        Entry bob = myDiary.createEntry("Beautiful day" , "I saw what made me happy and that make my day so beautiful");
        assertEquals(1 , myDiary.getNumberOfRegisteredEntries());

        Entry bobby = myDiary.createEntry("Worst day" , "I'm broke");
        assertEquals(2 , myDiary.getNumberOfRegisteredEntries());

        assertThrows(IllegalArgumentException.class , () -> myDiary.deleteEntry(3456));
        assertEquals(2 , myDiary.getNumberOfRegisteredEntries());

    }

}