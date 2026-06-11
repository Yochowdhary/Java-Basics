public class acess {

    public static void main(String[] args) {

        javaclass student = new javaclass();

        // calling static method and storing value
        student.rollNUmber = javaclass.roll();

        System.out.println("Student Roll Number: " + student.rollNUmber);
    }
}
