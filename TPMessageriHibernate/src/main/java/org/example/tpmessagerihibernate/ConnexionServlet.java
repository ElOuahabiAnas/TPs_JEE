package org.example.tpmessagerihibernate;

import org.example.tpmessagerihibernate.DAO.HashUtil;
import org.example.tpmessagerihibernate.DAO.DAOServices;
import org.example.tpmessagerihibernate.DAO.Personne;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "connexion", value = "/connexionServlet")
public class ConnexionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect("accueil.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String motDePasse = request.getParameter("password");

        if (nom == null || prenom == null || motDePasse == null ||
                nom.trim().isEmpty() || prenom.trim().isEmpty() || motDePasse.trim().isEmpty()) {
            response.sendRedirect("connexion.jsp?msg=Champs+obligatoires+manquants");
            return;
        }

        String motDePasseHache = HashUtil.hashPassword(motDePasse);
        System.out.println("le mottt de passe hashé est : "+motDePasseHache);

        Personne utilisateur = DAOServices.getUserByCredentials(nom, prenom, motDePasseHache);

        if (utilisateur != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", utilisateur);
            response.sendRedirect("compte.jsp");
        } else {
            response.sendRedirect("connexion.jsp?message=Identifiants incorrects");
        }
    }
}
