public class StatementsEx {
    public static void main(String[] args) {
        boolean b = false;
        if(b) {
            System.out.println("iam inside if condition");
        }
        else {
            System.out.println("iam inside else condition");
        }
        int age = 22;
        if(age>=18 && age<=25) {
            System.out.println("iam teen ager");
        }
        else if (age>25 && age<40){
            System.out.println("iam in middle age");
        } else if (age>50) {
            System.out.println("iam old age");

        }
    }
}
