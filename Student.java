public class Student {
    private String name;
    private int age;
    private String proficiencyLevel; 
    
    public Student (String name, int age, String proficiencyLevel) {
        this.name = name;
        this.age = age;
        this.proficiencyLevel = proficiencyLevel;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setProficiencyLevel(String proficiencyLevel) {
        this.proficiencyLevel = proficiencyLevel;
    }

    public String getProficiencyLevel() {
        return this.proficiencyLevel;
    }
    
}
