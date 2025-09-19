package com.student.management;

public class Start {
    public static void main(String [] args) throws Exception{
        System.out.println("*************Welcome to the Student Management System***********");

        while(true){
            System.out.println("Press 1 to Add Student");
            System.out.println("Press 2 to Delete Student");
            System.out.println("Press 3 to Display Student");
            System.out.println("Press 4 to Exit Student");

            int c = Integer.parseInt(IO.readln("Enter the Number to perform Operation: "));

            if(c == 1){
                // ADD Student
                String name = IO.readln("Enter Student Name: ");
                String phone = IO.readln("Enter Student Phone: ");
                String city = IO.readln("Enter Student City: ");

                // Create Student Object to store Student
                Student st = new Student(name, phone, city);
                boolean answer = StudentDao.insertStudenttoDB(st);
                if(answer){
                    IO.println("Student Data Added Successfully...");
                } else{
                    IO.println("Something went Wrong");
                }
//                IO.println(st);

            } else if(c == 2){
                // Delete Students
                int userId = Integer.parseInt(IO.readln("Enter Student ID to delete: "));
                boolean del = StudentDao.deleteStudent(userId);
                if(del){
                    IO.println("Student Deleted Successfully...");
                } else {
                    IO.println("Something went Wrong");
                }

            }else if(c == 3){
                // Display Student
                StudentDao.showAllStudents();
            }else if(c == 4){
                // Exit the loop
                break;
            }

        }
        System.out.println("******************Thank you for Using Application!!!***********************");
    }
}
