package com.student.management;

import module java.sql;

import javax.swing.plaf.nimbus.State;

public class StudentDao {
    public static boolean insertStudenttoDB(Student st){
        boolean f = false;
        try{
            // JDBC code
            Connection con = Conn.createC();
            String q = "INSERT INTO students(sname, sphone, scity) VALUES (?,?,?)";

            //Prepared Statement
            PreparedStatement pstmt = con.prepareStatement(q);
            // Set the value of parameters
            pstmt.setString(1,st.getStudentName());
            pstmt.setString(2, st.getStudentPhone());
            pstmt.setString(3, st.getStudentCity());

            // Execute
            pstmt.executeUpdate();
            f = true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return f;
    }

    public static boolean deleteStudent(int userId) {
        boolean f = false;
        try{
            // JDBC code
            Connection con = Conn.createC();
            String q = "DELETE FROM students WHERE sid = ?";

            //Prepared Statement
            PreparedStatement pstmt = con.prepareStatement(q);
            // Set the value of parameters
            pstmt.setInt(1,userId);


            // Execute
            pstmt.executeUpdate();
            f = true;

        } catch (Exception e){
            e.printStackTrace();
        }
        return f;
    }

    public static void showAllStudents() {
        try{
            // JDBC code
            Connection con = Conn.createC();
            String q = "SELECT * FROM students;";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(q);
            while(rs.next()){
                int id = rs.getInt(1);
                String name = rs.getString(2);
                String phone = rs.getString(3);
                String city = rs.getString("scity");

                IO.println("ID : " +id);
                System.out.println("Name -> "+ name);
                System.out.println("Phone -> "+phone);
                System.out.println("City -> " + city);
                System.out.println("***********************");
            }




        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
