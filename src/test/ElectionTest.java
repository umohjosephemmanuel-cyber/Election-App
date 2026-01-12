package test;

import Selection.Election;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ElectionTest {


    @Test
    public void testVoterNameIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterName("Daniel");
        assertEquals("Daniel", election.getVoterName());
    }

    @Test
    public void testVoterAgeIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterAge(20);
        assertEquals(20, election.getVoterAge());
    }


    @Test
    public void testVoterIdIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterId("054321");
        assertEquals("054321", election.getVoterId());
    }


    @Test
    public void TestThatVoterCandidateNameIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterName("Sanwoolu");
        assertEquals("Sanwoolu", election.getVoterName());
    }

    @Test
    public void TestThatVoterCandidatePartyIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterCandidateParty("APC");
        assertEquals("APC", election.getVoterCandidateParty());
    }


    @Test
    public void TestThatVoterCandidateStateIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterCandidateState("Lagos State");
        assertEquals("Lagos State", election.getVoterCandidateState());
    }


    @Test
    public void TestThatVoterCandidatePositionIsCollected() {
        Election election = new Election("Daniel", 20, "054321", "Sanwoolu", "APC", "Lagos State", "Lagos State Governorship");
        election.setVoterCandidatePosition("Lagos State Governorship");
        assertEquals("Lagos State Governorship", election.getVoterCandidatePosition());
    }
}
