package test;


import Selection.Candidate;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CandidateTest {

    @Test
    public void TestFirstCandidateNameIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setFirstCandidateName("Bola Ahmed");
        assertEquals("Bola Ahmed", candidate.getFirstCandidateName());
    }


    @Test
    public void TestFirstCandidateIdIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setFirstCandidateId("01555");
        assertEquals("01555", candidate.getFirstCandidateId());
    }


    @Test
    public void TestFirstCandidatePartyIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setFirstCandidateParty("APC");
        assertEquals("APC", candidate.getFirstCandidateParty());
    }

    @Test
    public void TestFirstCandidatePositionIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setFirstCandidatePosition("Presidency");
        assertEquals("Presidency", candidate.getFirstCandidatePosition());
    }

    @Test
    public void TestSecondCandidateNameIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setSecondCandidateName("Sanwoolu");
        assertEquals("Sanwoolu", candidate.getSecondCandidateName());
    }


    @Test
    public void TestSecondCandidateIdIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setSecondCandidateId("02999");
        assertEquals("02999", candidate.getSecondCandidateId());
    }

    @Test
    public void TestSecondCandidatePartyIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setSecondCandidateParty("APC");
        assertEquals("APC", candidate.getSecondCandidateParty());
    }

    @Test
    public void TestSecondCandidatePositionIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setSecondCandidatePosition("Lagos State Governorship");
        assertEquals("Lagos State Governorship", candidate.getSecondCandidatePosition());
    }

    @Test
    public void TestThirdCandidateNameIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setThirdCandidateName("Ibrahim");
        assertEquals("Ibrahim", candidate.getThirdCandidateName());
    }

    @Test
    public void TestThirdCandidateIdIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setThirdCandidateId("03444");
        assertEquals("03444", candidate.getThirdCandidateId());
    }


    @Test
    public void TestThirdCandidatePartyIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setThirdCandidateParty("APC");
        assertEquals("APC", candidate.getThirdCandidateParty());
    }

    @Test
    public void TestThirdCandidatePositionIsCreated(){
        Candidate candidate = new Candidate("Bola Ahmed", "01555", "APC", "Presidency", "Sanwoolu", "02999", "APC", "Lagos State Governorship", "Ibrahim", "03444", "APC", "Lagos State LocalGovernmentChairman");
        candidate.setThirdCandidatePosition("Lagos State LocalGovernmentChairman");
        assertEquals("Lagos State LocalGovernmentChairman", candidate.getThirdCandidatePosition());
    }
}
