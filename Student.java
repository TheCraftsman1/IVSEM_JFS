class Student {
    String name;
    Student(String name){ this.name = name;}
    
}
class School{
    Student student;
    School(Student student){
        this.student = student;
    }
    void show(){
        System.out.println(student.name + " student at the school");
    }
}
class MainSchool{
    public static void main(String[] args) {
        Student s = new Student("Krishna");
        School school = new School(s);
        school.show();
    }
}
