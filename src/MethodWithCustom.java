class Student {
    int id = 0;
    String name = "Xgare";
    public void read(){
        System.out.println("Read Method");
    }
}
public class MethodWithCustom {
    public static void main(String[] args) {
        print(10);
        Student stu = new Student();
        stu.id = 30;
        stu.name = "Scofeild";
        print(stu);
        Student x = getObject();
        print(x);
    }
    public static void print(int x){
        System.out.println(x);
    }
    public static void print(Student stu){
        System.out.println(stu.id);
        System.out.println(stu.name);
        stu.read();
    }
    public static Student getObject() {
        Student stu = new Student();
        stu.id = 40;
        stu.name = "gram";
        return stu;
    }
}