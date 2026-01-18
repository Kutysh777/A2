public class Student extends Person {
    private float GPA;
    private String Major;

    public Student(int ID, String name, String email, String password,float GPA, String Major) {
        super(ID, name, email, password);

        this.GPA = GPA;
        this.Major = Major;
    }
//    public void setValues(int ID, String name, String email, String password,float GPA,String Major){
//        this.GPA=GPA;
//        this.Major=Major;
//    }
    public String getValues(){
        String infoStudent = "ID:" +  ID + "  Name:" +  name + "  Email:" + email + "  Password:" + password + "  GPA:" + GPA + "  Major:" + Major;
        return infoStudent;
    }
    public String getMajor() {
        return Major;
    }
    public float getGPA() {
        return GPA;
    }

    public void setGPA(float GPA) {
        this.GPA = GPA;
    }

    public void setMajor(String major) {
        Major = major;
    }

    @Override
    public String toString() {
        return getValues();
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Student) {
            Student other = (Student) obj;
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