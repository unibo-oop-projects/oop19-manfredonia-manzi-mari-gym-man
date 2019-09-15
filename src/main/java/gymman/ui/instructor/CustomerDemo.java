package gymman.ui.instructor;

public class CustomerDemo {
    String name;
    String surname;
    String codiceFiscale;
    String gender;
    String birthday;



    public CustomerDemo(String name, String surname, String codiceFiscale, String gender,
            String birthday) {
        super();
        this.name = name;
        this.surname = surname;
        this.codiceFiscale = codiceFiscale;
        this.gender = gender;
        this.birthday = birthday;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public String getCodiceFiscale() {
        return codiceFiscale;
    }
    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getBirthday() {
        return birthday;
    }
    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }


}
