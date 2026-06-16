public class Main {
    public static void main(String[] args) {
        
        Student student1 = new Student("John", 55, "A1" );
        Student student2 = new Student("Pepa", 39, "B2");

        System.out.println("Name: " + student1.getName() + " Age: " +  student1.getAge() + " Proficiency Level "  +student1.getProficiencyLevel());
        System.out.println("Name: " + student2.getName() + " Age: " +  student2.getAge() + " Proficiency Level "  +student2.getProficiencyLevel());
    }
    }
