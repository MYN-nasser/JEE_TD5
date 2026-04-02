import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
@WebServlet("/calcule")
public class HomePage extends HttpServlet {

    protected void doGet(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String filiere = (String) session.getAttribute("filiere");

        String langue = request.getParameter("langue");
        String couleur = request.getParameter("couleur");

        Cookie c_langue = new Cookie("langue_preferer",langue);
        Cookie c_couleur = new Cookie("couleur_preferer",couleur);

        response.addCookie(c_langue);
        response.addCookie(c_couleur);

        List<Double> note = new ArrayList<>();
        double moyenne = 0;

        if("informatique".equalsIgnoreCase(filiere)) {
            note.add(Double.parseDouble(request.getParameter("note_JEE")));
            note.add(Double.parseDouble(request.getParameter("note_GenieLogiciel")));
            note.add(Double.parseDouble(request.getParameter("note_BigData")));
            note.add(Double.parseDouble(request.getParameter("note_GestionProjet")));
            note.add(Double.parseDouble(request.getParameter("note_iot")));
            note.add(Double.parseDouble(request.getParameter("note_SecuriteReseaux")));

            moyenne= (note.get(0)*2 + note.get(1)*1.5 + note.get(2)*2 + note.get(3)*1 + note.get(4)*3 + note.get(5)*1.5 ) / 11;


        }else if("economique".equalsIgnoreCase(filiere)){
            note.add(Double.parseDouble(request.getParameter("note_Comptabilite")));
            note.add(Double.parseDouble(request.getParameter("note_Fiscalite")));
            note.add(Double.parseDouble(request.getParameter("note_Management")));
            note.add(Double.parseDouble(request.getParameter("note_Marketing")));
            note.add(Double.parseDouble(request.getParameter("note_Probabilite")));
            note.add(Double.parseDouble(request.getParameter("note_Français")));

            moyenne= (note.get(0)*3 + note.get(1)*2 + note.get(2)*1.5 + note.get(3)*1.5 + note.get(4)*2 + note.get(5)*1) / 11;

        }

        if (moyenne!=0){
            session.setAttribute("moyenne",moyenne);
            request.getRequestDispatcher("resultat.jsp").forward(request, response);
        }else {
            // si le calcul a échoué, on peut renvoyer vers la saisie
            response.sendRedirect("note.jsp");
        }
    }

}
