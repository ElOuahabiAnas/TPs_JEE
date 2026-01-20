package org.example.tpmessagerihibernate;

import org.example.tpmessagerihibernate.DAO.HashUtil;
import org.example.tpmessagerihibernate.DAO.DAOServices;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.Console;
import java.io.IOException;

@WebServlet(name = "inscription", value = "/inscriptionServlet")
public class InscriptionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String motDePasse = request.getParameter("motDePasse");

        if (nom == null || prenom == null || motDePasse == null ||
                nom.trim().isEmpty() || prenom.trim().isEmpty() || motDePasse.trim().isEmpty()) {
            response.sendRedirect("inscription.jsp?msg=Champs+obligatoires+manquants");
            return;
        }

        String motDePasseHache = HashUtil.hashPassword(motDePasse);
        System.out.println("lors d'inscriptionnnnnn le password hashé : " +motDePasseHache);

        if (DAOServices.registerUser(nom, prenom, motDePasseHache)) {
            response.sendRedirect("accueil.jsp?msg=Inscription+reussie");
        } else {
            response.sendRedirect("accueil.jsp?msg=Inscription+non+reussie");
        }
    }
}
