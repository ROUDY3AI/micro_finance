<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Administration - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background-color: #f1f3f9; }
        .sidebar { background: #2c3e50; min-height: 100vh; color: white; position: fixed; }
        .main-content { margin-left: 16.6%; }
        .stat-card { border-radius: 15px; border: none; transition: 0.3s; }
        .stat-card:hover { transform: translateY(-5px); }
        .rounded-4 { border-radius: 1.2rem !important; }
    </style>
</head>
<body>

<div class="container-fluid">
    <div class="row">
        <!-- Barre latérale (Sidebar) -->
        <div class="col-md-2 sidebar p-4 shadow">
            <h4 class="fw-bold mb-4 text-warning">AdminPanel</h4>
            <hr>
            <p class="small text-uppercase text-muted fw-bold" style="font-size: 0.7rem;">Navigation</p>
            <nav class="nav flex-column">
                <a href="home" class="nav-link text-white px-0 mb-2">🏠 Vue Étudiant</a>
                <a href="browse" class="nav-link text-white px-0 mb-2">🤝 Place de Marché</a>
                <hr>
                <a href="logout" class="nav-link text-danger px-0 fw-bold">Déconnexion</a>
            </nav>
        </div>

        <!-- Contenu Principal -->
        <div class="col-md-10 main-content p-5">
            <div class="d-flex justify-content-between align-items-center mb-5">
                <h2 class="fw-bold m-0">Gestion de la Plateforme</h2>
                <span class="badge bg-dark p-2 px-3 rounded-pill text-uppercase" style="letter-spacing: 1px;">Mode Administrateur</span>
            </div>

            <!-- Cartes de statistiques -->
            <div class="row mb-5">
                <div class="col-md-3">
                    <div class="card stat-card bg-primary text-white p-3 shadow-sm">
                        <small class="text-uppercase opacity-75">Utilisateurs</small>
                        <h3 class="fw-bold m-0">${allUsers.size()}</h3>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="card stat-card bg-success text-white p-3 shadow-sm">
                        <small class="text-uppercase opacity-75">Volume Total</small>
                        <h3 class="fw-bold m-0">${totalVolume} dh</h3>
                    </div>
                </div>
                <div class="col-md-3">
                    <div class="card stat-card bg-warning text-dark p-3 shadow-sm">
                        <small class="text-uppercase opacity-75">Prêts Actifs</small>
                        <h3 class="fw-bold m-0">${activeLoans}</h3>
                    </div>
                </div>
            </div>

            <!-- Liste des Étudiants -->
            <div class="card shadow-sm border-0 rounded-4 mb-5">
                <div class="card-header bg-white fw-bold py-3">Liste des Étudiants Inscrits</div>
                <div class="card-body">
                    <table class="table table-hover align-middle">
                        <thead>
                            <tr class="text-muted small">
                                <th>Nom Complet</th>
                                <th>Email Universitaire</th>
                                <th>École</th>
                                <th>Solde Virtuel</th>
                                <th>Rôle</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${allUsers}" var="u">
                                <tr>
                                    <td class="fw-bold">${u.nom} ${u.prenom}</td>
                                    <td>${u.email}</td>
                                    <td>${u.ecole}</td>
                                    <td class="fw-bold text-success">${u.solde} dh</td>
                                    <td>
                                        <span class="badge ${u.role == 'ADMIN' ? 'bg-danger' : 'bg-info'} rounded-pill">
                                            ${u.role}
                                        </span>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- Liste de TOUS les prêts de la plateforme -->
            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-header bg-white fw-bold py-3">Toutes les Demandes de Prêt</div>
                <div class="card-body">
                    <table class="table table-hover align-middle">
                        <thead>
                            <tr class="text-muted small">
                                <th>Titre</th>
                                <th>Montant</th>
                                <th>Emprunteur</th>
                                <th>Prêteur</th>
                                <th>Statut</th>
                                <th>Action Admin</th> <!-- Colonne pour ton nouveau bouton -->
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${allLoans}" var="l">
                                <tr>
                                    <td class="fw-bold">${l.titre}</td>
                                    <td class="text-primary fw-bold">${l.montant} dh</td>
                                    <td>${l.emprunteur.nom} ${l.emprunteur.prenom}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${l.preteur != null}">
                                                <span class="text-muted small">${l.preteur.nom}</span>
                                            </c:when>
                                            <c:otherwise><span class="text-muted italic small">En attente</span></c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <span class="badge bg-light text-dark border rounded-pill">${l.statut}</span>
                                    </td>
                                    <!-- INSERTION DU BOUTON DE SUPPRESSION ICI -->
                                    <td>
                                        <a href="adminAction?action=deleteLoan&id=${l.id}" 
                                           class="btn btn-sm btn-danger px-3 rounded-pill" 
                                           onclick="return confirm('Attention ! Supprimer définitivement cette demande de prêt ?')">
                                           🗑️ Supprimer
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>