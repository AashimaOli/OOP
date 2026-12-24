
package Git.practice;

public class Student2 {

    private String name;
    private int age;


    public Student2(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public String getName() {
        return name;
    }
   
    
    public void setName(String name) {
        this.name = name;
    }


    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    public static void main(String[] args) {
        Student2 s = new Student2("Aashima", 21);

        System.out.println(s.getName());
        System.out.println(s.getAge());

        s.setName("Anita");
        s.setAge(22);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}

