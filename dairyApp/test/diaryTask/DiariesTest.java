package diaryTask;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DiariesTest {

    private Diaries diaries;

    @BeforeEach
    public void setUp() {
        diaries = new Diaries();

    }

    @Test
    public void testThatIStoreDiary_AndItsStored(){
        diaries.add("Merlin" , "incorrectPassword");

        assertEquals(1 , diaries.getNumberOfDiary());

    }

    @Test
    public void testThatMoreThanOnePersonStoreTheirDiary_AndItsStored(){
        diaries.add("Merlin" , "incorrectPassword");
        assertEquals(1 , diaries.getNumberOfDiary());

        diaries.add("BatMan" , "incorrectPassword");
        assertEquals(2 , diaries.getNumberOfDiary());

    }

    @Test
    public void testThatIStoreDiary_AndItsStored_IWantToGetItBack_IGotIt(){
        diaries.add("Merlin" , "incorrectPassword");

        Diary mydiary = diaries.findByUsername("Merlin");
        assertEquals("Merlin", mydiary.getUsername());

    }

    @Test
    public void testThatIStoreDiary_AndItsStored_IWantToGetItBack_IPassInTheUsername_ItThrowsAnException(){
        diaries.add("Merlin" , "incorrectPassword");

        assertThrows(IllegalArgumentException.class , () -> diaries.findByUsername("Matthew"));
    }

    @Test
    public void testThatIStoreDiary_AndItsStored_IWantToDelete_ItsDeleted(){
        diaries.add("Merlin" , "incorrectPassword");
        assertEquals(1 , diaries.getNumberOfDiary());

        Diary mydiary = diaries.findByUsername("Merlin");
        assertEquals("Merlin", mydiary.getUsername());

        diaries.delete("Merlin" , "incorrectPassword");
        assertEquals(0 , diaries.getNumberOfDiary());

    }

}