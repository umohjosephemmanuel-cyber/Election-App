package Selection;


public class Voters {


    private String votersName;
    private int votersAge;
    private String votersId;


    public Voters(String votersName, int votersAge, String votersId) {
        this.votersName = votersName;
        this.votersAge = votersAge;
        this.votersId = votersId;
    }

    public String getVotersName() {
        return votersName;
    }

    public void setVotersName(String votersName){
        this.votersName = votersName;
    }

    public int getVotersAge() {
        return votersAge;
    }

    public void setVotersAge(int votersAge) {
        if(votersAge < 18) {
            throw new IllegalArgumentException("Voters age must be 18 years of Age and Above");
        }
        this.votersAge = votersAge;
    }

    public String getVotersId() {
        return votersId;
    }

    public void setVotersId(String votersId) {
        this.votersId = votersId;
    }
}
