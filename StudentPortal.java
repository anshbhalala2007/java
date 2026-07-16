class StudentPortal{
    public static void main(String[] args) {
        
        Student s1 = new Student(101,"Kavya");
        Student s2 = new Student(102,"Jayraj");
        s1.enrollSemester("OOPS");
        s2.enrollSemester("DM");
        s1.checkScolarship();
        s2.checkScolarship();

        System.out.println(s1);
        System.out.println(s2);
        System.out.println("s1 equals s3? " + s1.equals(s2));
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());

        System.out.println("/n/n");
        System.out.println("24ce017-Kavya");


    }
}
class Student{
    private int id;
    private String name;
    
    class Course{
        String Coursename;

        Course(String Coursename){
            this.Coursename = Coursename;
        }

        @Override
        public String toString(){
            return Coursename;
        }
    }

    public Student(int id,String name){
        this.id = id;
        this.name = name;
    }

    public void enrollSemester(String semester){
        class SemesterEnrollment{
            void display(){
                System.out.println(name + " is enrolled in " + semester);
            }
    }
    SemesterEnrollment se = new SemesterEnrollment();
    se.display();
}

public void checkScolarship(){
    class Scolarship{
        public boolean isEligible(){
            return false;
        }
    };
    Scolarship scolarship = new Scolarship(){
    @Override
    public boolean isEligible(){
        return id%2 == 0;
    }
    
        
    };
    System.out.println( name + " scolarship is eligible: "  + scolarship.isEligible());
}

@Override
public boolean  equals(Object obj){
    if(this == obj) return true;
    if(obj instanceof Student){
        Student s = (Student) obj;
        return this.id == s.id && this.name.equals(s.name);
    }
    return false;
}

@Override
public int hashCode(){
    return id*93 + name.hashCode();
}

@Override
public String toString(){
    return "Student{name = '" + name + "', id =" + id +"'}";
}
}