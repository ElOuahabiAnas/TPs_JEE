<%@ page import="java.util.List" %>
<%@ page import="org.example.tpmessagerihibernate.DAO.DAOServices" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%

    List<String> sujets = DAOServices.getPublicSubjects();

%>

<html>
<head>

    <title>Liste des Sujets</title>
    <style>
        body {
            font-family: Arial, sans-serif;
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
</div>
<h2>Liste des Sujets</h2>
<table>
    <tr>
        <th>Sujet</th>
    </tr>
    <%

        for (String sujet : sujets) {
    %>
    <tr>
        <td><%= sujet %></td>
    </tr>
    <% } %>
</table>

</body>
</html>
