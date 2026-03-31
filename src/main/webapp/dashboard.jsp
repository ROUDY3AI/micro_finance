<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de Bord - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background-color: #f4f7f6; }
        .navbar { background: linear-gradient(to right, #667eea, #764ba2); }
        .card-balance { 
            background: linear-gradient(135deg, #00b09b 0%, #96c93d 100%); 
            color: white; border: none; border-radius: 15px; 
        }
        .sidebar-link { text-decoration: none; color: #4e54c8; font-weight: 600; }
        .sidebar-link:hover { color: #764ba2; }
        .rounded-4 { border-radius: 1.2rem !important; }
    </style>
</head>
<body>

<!-- Barre de navigation -->
<nav class="navbar navbar-dark shadow-sm mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="home">StudentLoan</a>
        <div class="d-flex text-white align-items-center">
            <span class="me-3">Bonjour, ${sessionScope.user.prenom}</span>
            <a href="logout" class="btn btn-outline-light btn-sm">Déconnexion</a>
        </div>
    </div>
</nav>

<div class="container">
    <!-- Messages d'alerte (Succès / Erreur) -->
    <c:if test="${param.msg == 'repay_success'}">
        <div class="alert alert-success alert-dismissible fade show rounded-4 shadow-sm" role="alert">
            ✅ Prêt remboursé avec succès ! Votre solde a été mis à jour.
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>
    <c:if test="${param.error == 'no_money_to_repay'}">
        <div class="alert alert-danger alert-dismissible fade show rounded-4 shadow-sm" role="alert">
            ❌ Solde insuffisant pour effectuer ce remboursement. Veuillez recharger votre compte.
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>

    <div class="row">
        <!-- Colonne de gauche : Infos utilisateur et Solde -->
        <div class="col-md-4">
            <div class="card shadow-sm mb-4 p-3 border-0 rounded-4">
                <div class="card-body text-center">
                    <img src="https://ui-avatars.com/api/?name=${sessionScope.user.prenom}+${sessionScope.user.nom}&background=764ba2&color=fff" class="rounded-circle mb-3" width="80">
                    <h5 class="fw-bold">${sessionScope.user.prenom} ${sessionScope.user.nom}</h5>
                    <p class="text-muted small">${sessionScope.user.ecole}</p>
                    <hr>
                    <!-- Portefeuille Virtuel -->
                    <div class="card card-balance p-4 shadow-sm">
                        <small class="text-uppercase" style="font-size: 0.7rem; letter-spacing: 1px;">Solde Disponible</small>
                        <h2 class="fw-bold my-2">${sessionScope.user.solde} dh</h2>
                        <a href="recharge.jsp" class="btn btn-light btn-sm text-primary fw-bold rounded-pill px-4 mt-2 shadow-sm">
                           💳 Recharger
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Colonne de droite : Actions et Listes -->
        <div class="col-md-8">
            <h3 class="fw-bold mb-4">Que voulez-vous faire aujourd'hui ?</h3>
            
            <div class="row">
                <div class="col-md-6 mb-4">
                    <div class="card shadow-sm border-0 rounded-4 p-3 h-100">
                        <div class="card-body">
                            <h5 class="fw-bold text-primary">Besoin d'argent ?</h5>
                            <p class="text-muted small">Publiez une demande de prêt pour financer vos projets ou études.</p>
                            <a href="newloan.jsp" class="btn btn-primary w-100 rounded-pill">Faire une demande</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 mb-4">
                    <div class="card shadow-sm border-0 rounded-4 p-3 h-100">
                        <div class="card-body">
                            <h5 class="fw-bold text-success">Envie d'aider ?</h5>
                            <p class="text-muted small">Prêtez de l'argent à d'autres étudiants et gagnez leur gratitude.</p>
                            <a href="browse" class="btn btn-success w-100 text-white rounded-pill">Voir les demandes</a>
                        </div>
                    </div>
                </div>
            </div>   

            <!-- Liste des demandes de l'utilisateur -->
            <div class="card shadow-sm border-0 rounded-4 mt-2">
                <div class="card-header bg-white py-3 fw-bold d-flex justify-content-between align-items-center" style="border-radius: 1.2rem 1.2rem 0 0;">
                    <span>Mes demandes de prêt</span>
                    <span class="badge bg-primary rounded-pill">${myLoans.size()}</span>
                </div>
                <div class="card-body">
                    <c:if test="${empty myLoans}">
                        <p class="text-center text-muted py-4">Vous n'avez pas encore publié de demande.</p>
                    </c:if>
                    
                    <c:if test="${not empty myLoans}">
                        <div class="table-responsive">
                            <table class="table table-hover align-middle">
                                <thead>
                                    <tr class="text-muted small text-uppercase">
                                        <th>Titre</th>
                                        <th>Montant</th>
                                        <th>Statut / Action</th>
                                        <th>Date</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${myLoans}" var="loan">
                                        <tr>
                                            <td class="fw-bold text-dark">${loan.titre}</td>
                                            <td><span class="fw-bold text-primary">${loan.montant} dh</span></td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${loan.statut == 'OUVERTE'}">
                                                        <span class="badge bg-warning text-dark px-3 rounded-pill">En attente</span>
                                                    </c:when>
                                                    <c:when test="${loan.statut == 'FINANCEE'}">
                                                        <div class="d-flex align-items-center">
                                                            <span class="badge bg-success px-3 rounded-pill">Reçu !</span>
                                                            <a href="repay?id=${loan.id}" class="btn btn-sm btn-outline-danger ms-2 rounded-pill small" 
                                                               onclick="return confirm('Confirmez-vous le remboursement de ${loan.montant} dh ?')">
                                                               Rembourser
                                                            </a>
                                                        </div>
                                                    </c:when>
                                                    <c:when test="${loan.statut == 'REMBOURSEE'}">
                                                        <span class="badge bg-secondary px-3 rounded-pill">Remboursé</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="badge bg-info px-3 rounded-pill">${loan.statut}</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="small text-muted">${loan.dateCreation}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- JS de Bootstrap pour faire fonctionner les alertes fermables -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>