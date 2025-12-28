package model;

public class ProfileBean {
    private String studentId;
    private String name;
    private String programme;
    private String hobby;
    private String email;

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getProgramme() { return programme; }
    public void setProgramme(String programme) { this.programme = programme; }

    public String getHobby() { return hobby; }
    public void setHobby(String hobby) { this.hobby = hobby; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
