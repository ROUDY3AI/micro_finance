<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Nouvelle Demande - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background: #f4f7f6; padding-top: 50px; }
        .card { border: none; border-radius: 20px; }
        .btn-primary { background: linear-gradient(to right, #667eea, #764ba2); border: none; }
    </style>
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <a href="dashboard.jsp" class="btn btn-link text-decoration-none text-muted mb-3">← Retour au tableau de bord</a>
            <div class="card shadow-lg p-4">
                <h2 class="fw-bold text-center mb-4" style="color: #4e54c8;">Créer une demande de prêt</h2>
                <p class="text-muted text-center">Expliquez pourquoi vous avez besoin d'aide financière.</p>
                
                <form action="createLoan" method="post">
                    <div class="mb-3">
                        <label class="form-label fw-bold">Titre de la demande</label>
                        <input type="text" name="titre" class="form-control" placeholder="Ex: Achat de livres, Loyer Janvier..." required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-bold">Montant souhaité (dh)</label>
                        <input type="number" name="montant" class="form-control" step="0.01" min="10" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-bold">Description détaillée</label>
                        <textarea name="description" class="form-control" rows="4" placeholder="Détaillez votre besoin pour rassurer les prêteurs..." required></textarea>
                    </div>
                    
                    <button type="submit" class="btn btn-primary w-100 py-3 mt-3 shadow">Publier ma demande</button>
                </form>
            </div>
        </div>
    </div>
</div>

</body>
</html>