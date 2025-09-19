import module java.sql;

public class DemoJdbcMysql {

    /*
     > Import packages
     > Load and Register
     > Create connection
     > Create Statement
     > Execute Statement
     > Process the Results
     > Close the Connection to avoid memory leaks
    */
    public static void main(String [] args) throws Exception{
        try{
            // Declare the data here to add in the database in variable
            int sid = 7;
            String sname = "Jasmine";
            int smarks = 98;
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            String sql = "SELECT * FROM student";
            String query2 = "INSERT INTO student VALUES (5,'John',78)";
            String query3 = "UPDATE student set sname = 'Max' WHERE sid = 5";
            String query4 = "DELETE FORM student WHERE sid=5";
            String query5 = "INSERT INTO student VALUES (?,?,?)";

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","root");
            PreparedStatement st = con.prepareStatement(query5);
            st.setInt(1,sid);
            st.setString(2,sname);
            st.setInt(3,smarks);
            st.execute();



            /*
            System.out.println("Connection Established");
            Statement st = con.createStatement();

//            boolean status = st.execute(query2);
//            st.execute(query3);
//            System.out.println(status);
            /*


            /* ----> This is the fetching data operations
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                String name = rs.getString("sname");
                System.out.println(name);
            }

            while(rs.next()){
                System.out.print(rs.getInt(1)+"-> ");
                System.out.print(rs.getString(2)+"-> ");
                System.out.println(rs.getInt(3)+"-> ");

            }

            */
            con.close();
            System.out.println("Connnection Closed");


        } catch (Exception e){
            e.printStackTrace();
        }
    }

}