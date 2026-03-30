package dto;

public class UserScore {
    private int id;
    private String login;
    private int score;

    public UserScore(){}

    public UserScore(int id, String login, int score) {
        this.id = id;
        this.login = login;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public int getScore() {
        return score;
    }

    

    

    
}
