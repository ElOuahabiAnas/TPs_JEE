<%@ page import="org.example.tpmessagerihibernate.DAO.Personne" %>
<%@ page import="org.example.tpmessagerihibernate.DAO.DAOServices" %>
<%@ page import="org.example.tpmessagerihibernate.DAO.Message" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Compte </title>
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
</head>
<body>
<%
    Personne user = (Personne) session.getAttribute("user");
    int id = user.getId();
    List<Message> messages = DAOServices.getUserMessages(id);
%>
<div class="header">
    <div class="header-left">
        <a href="connexionServlet">Deconnexion</a>
    </div>

</div>
<h2>Liste des messages de <%= user.getNom() %></h2>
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

</body>
</html>
