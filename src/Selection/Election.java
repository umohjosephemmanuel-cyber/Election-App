package Selection;

public class Election {


    private String voterName;
    private int voterAge;
    private String voterId;
    private String voterCandidateName;
    private String voterCandidateParty;
    private String voterCandidateState;
    private String voterCandidatePosition;


    public Election(String voterName, int voterAge, String voterId, String voterCandidateName, String voterCandidateParty, String voterCandidateState, String voterCandidatePosition) {
       this.voterName = voterName;
       this.voterAge = voterAge;
       this.voterId = voterId;
       this.voterCandidateName = voterCandidateName;
       this.voterCandidateParty = voterCandidateParty;
       this.voterCandidateState = voterCandidateState;
       this.voterCandidatePosition = voterCandidatePosition;
    }

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(String voterName) {
        this.voterName = voterName;
    }

    public int getVoterAge() {
        return voterAge;
    }

    public void setVoterAge(int voterAge) {
        this.voterAge = voterAge;
    }

    public String getVoterId() {
        return voterId;
    }

    public void setVoterId(String voterId) {
        this.voterId = voterId;
    }

    public String getVoterCandidateName() {
        return voterCandidateName;
    }

    public void setVoterCandidateName(String voterCandidateName) {
        this.voterCandidateName = voterCandidateName;
    }

    public String getVoterCandidateParty() {
        return voterCandidateParty;
    }

    public void setVoterCandidateParty(String voterCandidateParty) {
        this.voterCandidateParty = voterCandidateParty;
    }

    public String getVoterCandidateState() {
        return voterCandidateState;
    }

    public void setVoterCandidateState(String voterCandidateState) {
        this.voterCandidateState = voterCandidateState;
    }

    public String getVoterCandidatePosition() {
        return voterCandidatePosition;
    }

    public void setVoterCandidatePosition(String voterCandidatePosition) {
        this.voterCandidatePosition = voterCandidatePosition;
    }
}
