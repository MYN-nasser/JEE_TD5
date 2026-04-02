import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/inscription")
public class inscription_logic extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name=request.getParameter("username");
        String email=request.getParameter("email");
        String password=request.getParameter("mdp");
        String vrpassword=request.getParameter("vrmdp");
        String filiere = request.getParameter("filiere");

        if (password != null && password.equals(vrpassword)) {
            HttpSession session = request.getSession();
            session.setAttribute("username",name);
            session.setAttribute("email",email);
            session.setAttribute("filiere",filiere);
            session.setAttribute("password",password);

            request.getRequestDispatcher("HomePage.jsp").forward(request,response);
        }else {

            request.setAttribute("erreur", "Les mots de passe ne correspondent pas.");
            request.getRequestDispatcher("inscription.jsp").include(request, response);
        }

    }


}
