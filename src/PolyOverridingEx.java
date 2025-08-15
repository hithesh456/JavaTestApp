class Employee {
    void work() {
        System.out.println("Employee is working.");
    }
    void sleep() {
        System.out.println("Employee is sleeping.");
    }
}
class Developer extends Employee {
    @Override
    void work() {
        System.out.println("Developer is writing code.");
    }
}
class Manager extends Employee {
    @Override
    void work() {
        System.out.println("Manager is managing the team.");
    }
}
public class PolyOverridingEx {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.work();
        emp.sleep();

        emp = new Developer();
        emp.work();
        emp.sleep();

        emp = new Manager();
        emp.work();
        emp.sleep();
    }
}

