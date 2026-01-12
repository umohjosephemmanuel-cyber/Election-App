package test;


import Selection.Voters;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class VotersTest {


    @Test
    public void TestThatVotersNameIsCollected() {
        Voters voters = new Voters("Daniel", 20, "054321");
        voters.setVotersName("Daniel");
        assertEquals("Daniel", voters.getVotersName());
    }


    @Test
    public void TestThatVotersAgeIsCollected() {
        Voters voters = new Voters("Daniel", 20, "054321");
        voters.setVotersAge(20);
        assertEquals(20, voters.getVotersAge());
    }


    @Test
    public void TestThatVotersIdIsCollected() {
        Voters voters = new Voters("Daniel", 20, "054321");
        voters.setVotersId("054321");
        assertEquals("054321", voters.getVotersId());
    }
}
