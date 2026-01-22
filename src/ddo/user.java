package ddo;

public class user {

    private String user_name;
    private String user_email;
    private String password;
    private String cnfm_password;
    private char gender;

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getUser_email() {
        return user_email;
    }

    public void setUser_email(String user_email) {
        this.user_email = user_email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCnfm_password() {
        return cnfm_password;
    }

    public void setCnfm_password(String cnfm_password) {
        this.cnfm_password = cnfm_password;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "user [user_name=" + user_name +
               ", user_email=" + user_email +
               ", gender=" + gender + "]";
    }
}
