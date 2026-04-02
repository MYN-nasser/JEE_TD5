<%--
  Created by IntelliJ IDEA.
  User: mohamedyassinenasser
  Date: 1/4/2026
  Time: 15:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Home Page</title>


  <form action="calcule" method="get" >
    Entrer Votre langue préferer :
    <select name="langue">
      <option value="fr">français</option>
      <option value="en">Englais</option>
      <option value="ar">Arabe</option>
    </select> <br>
    Entrer Votre couleur préferer : <input type="color" name="couleur"><br><br>
    <h1> table des matières </h1>
    <table border="1">

    <tr>
      <th>Matière</th>
      <th>Coefficient</th>
      <th>Note</th>
    </tr>

      <%
        String filiere= (String) session.getAttribute("filiere");
        if("informatique".equals(filiere)){
      %>

      <tr>
        <td>JEE</td>
        <td>2</td>
        <td><input type="number" name="note_JEE" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>Genie Logiciel</td>
        <td>1.5</td>
        <td><input type="number" name="note_GenieLogiciel" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>BigData</td>
        <td>2</td>
        <td><input type="number" name="note_BigData" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>Gestion du projet</td>
        <td>1</td>
        <td><input type="number" name="note_GestionProjet" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>Système de dustribution ioT</td>
        <td>3</td>
        <td><input type="number" name="note_iot" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>Sécurité Réseaux</td>
        <td>1.5</td>
        <td><input type="number" name="note_SecuriteReseaux" min="0" max="20" required step="any"></td>
      </tr>


      <% } else if ("economique".equals(filiere)) { %>
      <tr>
        <td>comptabilité</td>
        <td>3</td>
        <td><input type="number" name="note_Comptabilite" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>fiscalité</td>
        <td>2</td>
        <td><input type="number" name="note_Fiscalite" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>management</td>
        <td>1.5</td>
        <td><input type="number" name="note_Management" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>marketing</td>
        <td>1.5</td>
        <td><input type="number" name="note_Marketing" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>probabilité</td>
        <td>2</td>
        <td><input type="number" name="note_Probabilite" min="0" max="20" required step="any"></td>
      </tr>
      <tr>
        <td>Fraçais</td>
        <td>1</td>
        <td><input type="number" name="note_Français" min="0" max="20" required step="any"></td>
      </tr>
      <%
        }
      %>
    </table>
    <input type="submit" value="Valider mes notes">
  </form>


</head>
<body>

</body>
</html>




