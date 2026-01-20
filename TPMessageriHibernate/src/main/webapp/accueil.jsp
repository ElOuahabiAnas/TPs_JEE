<%@ page import="org.example.tpmessagerihibernate.DAO.DAOServices" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.tpmessagerihibernate.DAO.Message" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<%
    List<Message> messages = DAOServices.getPublicMessages(); // adapte cette ligne si besoin
    // request.setAttribute("LesMessages", messages);
%>
<html>
<head>
    <meta charset="UTF-8">
    <title>Messagerie interne</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }

        .header {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
        }

        .header-left, .header-right {
            display: flex;
            gap: 15px;
        }

        table {
            width: 100%;
            background-color: #fffbe6;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid #ccc;
            padding: 8px 10px;
        }

        th {
            background-color: #ffe680;
        }
    </style>
</head>
<body>
<div class="header">
    <div class="header-left">
        <a href="inscription.jsp">Inscription</a>
        <a href="connexion.jsp">Connexion</a>
    </div>
    <div class="header-right">
        <a href="sujet.jsp">Sujets</a>
    </div>
</div>

<h2>Liste des messages</h2>
<table>
    <tr>
        <th>Sujet</th>
        <th>Contenu</th>
    </tr>

    <%
        for ( Message msg : messages) {
    %>
    <tr>
        <td><%= msg.getSujet() %></td>
        <td><%= msg.getContenu() %></td>
    </tr>
    <% } %>
</table>

<%--
<c:forEach var="n" items="${requestScope.LesMessages}">
    ${n}
</c:forEach>
--%>

<%-- Message d’erreur ou de succès d'ajout d'utilisateur--%>
<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
<h1><p style="color:green;"><%= msg %></p></h1>
<%
    }
%>

</body>
</html>
