import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class SubmitServlet extends HttpServlet {

protected void doPost(HttpServletRequest req,HttpServletResponse res)
throws ServletException,IOException{

res.setContentType("text/html");

String sid=req.getParameter("student_id");
String aid=req.getParameter("assignment_id");
String answer=req.getParameter("answer");

try{

Connection con=DBConnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"insert into submissions(student_id,assignment_id,answer) values(?,?,?)"
);

ps.setInt(1,Integer.parseInt(sid));
ps.setInt(2,Integer.parseInt(aid));
ps.setString(3,answer);

ps.executeUpdate();

res.getWriter().println("Assignment Submitted Successfully");

}catch(Exception e){
e.printStackTrace();
}

}
}