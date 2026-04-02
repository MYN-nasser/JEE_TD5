import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/login")
public class login_logic extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String emailSaisi = request.getParameter("email");
        String mdpSaisi = request.getParameter("mdp");

        HttpSession session = request.getSession();

        String email_inscrit = (String) session.getAttribute("email");
        String mdp_inscrit = (String) session.getAttribute("password");
        String get_filiere = (String) session.getAttribute("filiere");

        if(emailSaisi !=null && emailSaisi.equals(email_inscrit) && mdpSaisi !=null && mdpSaisi.equals(mdp_inscrit)){
            session.setAttribute("email",email_inscrit);
            session.setAttribute("password",mdp_inscrit);
            session.setAttribute("filiere",get_filiere);
            request.getRequestDispatcher("HomePage.jsp").forward(request, response);
        }
        else request.getRequestDispatcher("inscription.jsp");
    }


}