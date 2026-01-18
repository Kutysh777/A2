public class Teacher extends Person {
    private String Teaching_disciplines;

    public Teacher(int ID, String name, String email, String password,String Teaching_disciplines) {

        super(ID, name, email, password);

        this.Teaching_disciplines = Teaching_disciplines;
    }

    public void setTeaching_disciplines(String teaching_disciplines) {
        Teaching_disciplines = teaching_disciplines;
    }

    public String getValues(){
        String infoTeacher = "ID:" + ID + "  Name:" + name + "  Email:" + email + "  Password:" + password + "  Teaching_disciplines:" + Teaching_disciplines;
        return infoTeacher;
    }

    public String getTeaching_disciplines() {
        return Teaching_disciplines;
    }

    @Override
    public String toString() {
        return getValues();
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Teacher) {
            Teacher other = (Teacher) obj;
            if (this.ID == other.ID) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ID;
    }

}