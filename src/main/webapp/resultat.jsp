<%--
  Created by IntelliJ IDEA.
  User: mohamedyassinenasser
  Date: 1/4/2026
  Time: 23:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>résultat</title>
</head>

<%
    String couleur = "black";
    String langue = "fr";
    Cookie[] cookies = request.getCookies();
    if (cookies!=null){
        for (Cookie c: cookies){
            if (c.getName().equals("langue_preferer"))
                langue=c.getValue();
            if (c.getName().equals("couleur_preferer"))
                couleur=c.getValue();
        }
    }
    Double moyenne = (Double) session.getAttribute("moyenne");
%>
<body>
    <h1>votre Résultat</h1>

    <div>
        <% if (moyenne >= 10) { %>
            <h1 style="color: <%= couleur %>;">
                <% if (langue.equals("en")) { %>
                Congratulations!
                <% } else if (langue.equals("ar")) { %>
                تهانينا
                <% } else { %>
                Félicitations !
                <% } %>
            </h1>
        <p style="color: <%= couleur %>;">Votre moyenne est de : <%= moyenne %></p>

        <% } else { %>
        <h1 style="color: black;">Rattrapage</h1>
        <p>Désolé, votre moyenne est de <%= moyenne %>. Vous devez repasser les examens.</p>
        <% } %>
    </div>
</body>
</html>
