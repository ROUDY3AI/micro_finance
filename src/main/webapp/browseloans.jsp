<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Soutenir un étudiant - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background: #f4f7f6; }
        .navbar { background: linear-gradient(to right, #667eea, #764ba2); }
        .card { border: none; border-radius: 15px; transition: 0.3s; }
        .card:hover { transform: translateY(-5px); box-shadow: 0 10px 20px rgba(0,0,0,0.1) !important; }
        .badge-amount { background: #e3f2fd; color: #0d47a1; font-size: 1.1rem; font-weight: 700; }
        .btn-lend { background: #764ba2; border: none; color: white; border-radius: 10px; padding: 10px; }
        .btn-lend:hover { background: #4e54c8; color: white; }
    </style>
</head>
<body>

<nav class="navbar navbar-dark shadow-sm mb-5">
    <div class="container">
        <a class="navbar-brand fw-bold" href="home">StudentLoan</a>
        <a href="home" class="btn btn-outline-light btn-sm">Mon Tableau de Bord</a>
    </div>
</nav>

<div class="container">
    <div class="row mb-4">
        <div class="col-md-8">
            <h2 class="fw-bold">Place de Marché Étudiante 🤝</h2>
            <p class="text-muted">Découvrez les projets de vos camarades et prêtez-leur main forte.</p>
        </div>
    </div>

    <div class="row">
        <c:forEach items="${loansList}" var="loan">
            <div class="col-md-4 mb-4">
                <div class="card shadow-sm h-100 p-3">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <span class="badge badge-amount p-2">${loan.montant} dh</span>
                            <small class="text-muted">Par ${loan.emprunteur.prenom}</small>
                        </div>
                        <h5 class="fw-bold text-dark">${loan.titre}</h5>
                        <p class="text-muted small" style="min-height: 50px;">
                            ${loan.description}
                        </p>
                        <hr>
                        <div class="mb-3">
                            <small class="d-block text-muted text-uppercase fw-bold" style="font-size: 0.7rem;">École / Université</small>
                            <span class="fw-semibold">${loan.emprunteur.ecole}</span>
                        </div>
                        
                        <!-- Le bouton de prêt (on s'occupera du lien plus tard) -->
                        <a href="lend?id=${loan.id}" class="btn btn-lend w-100 shadow-sm mt-2">
                            Prêter de l'argent
                        </a>
                    </div>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty loansList}">
            <div class="col-12 text-center py-5">
                <div class="card p-5 shadow-sm">
                    <h4 class="text-muted">Aucune demande n'est disponible pour le moment.</h4>
                    <p>Revenez plus tard ou publiez votre propre demande !</p>
                </div>
            </div>
        </c:if>
    </div>
</div>

</body>
</html>