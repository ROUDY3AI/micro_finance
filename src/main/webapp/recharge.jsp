<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Simulation de Recharge - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Poppins', sans-serif; background: #f8f9fa; display: flex; align-items: center; min-height: 100vh; }
        .payment-card { border: none; border-radius: 20px; max-width: 450px; width: 100%; margin: auto; }
        .bank-header { background: #4e54c8; color: white; border-radius: 20px 20px 0 0; padding: 20px; text-align: center; }
        .btn-pay { background: #4e54c8; color: white; border: none; padding: 12px; border-radius: 10px; font-weight: 600; }
    </style>
</head>
<body>

<div class="card payment-card shadow-lg">
    <div class="bank-header">
        <h5 class="mb-0">💳 Simulation de Paiement Sécurisé</h5>
        <small>Plateforme de Test StudentLoan</small>
    </div>
    <div class="card-body p-4">
        <div class="text-center mb-4">
            <span class="text-muted small">Montant à transférer</span>
            <h2 class="fw-bold text-primary" id="displayAmount">0.00 dh</h2>
        </div>

        <form action="recharge" method="post">
            <div class="mb-3">
                <label class="form-label small fw-bold">Somme à recharger (dh)</label>
                <input type="number" name="amount" class="form-control" placeholder="Ex: 500" required 
                       oninput="document.getElementById('displayAmount').innerText = this.value + ' dh'">
            </div>

            <div class="mb-3">
                <label class="form-label small fw-bold">Numéro de Carte (Simulation)</label>
                <input type="text" class="form-control" placeholder="4242 4242 4242 4242" maxlength="19">
            </div>

            <div class="row">
                <div class="col-6 mb-3">
                    <label class="form-label small fw-bold">Expiration</label>
                    <input type="text" class="form-control" placeholder="MM/YY">
                </div>
                <div class="col-6 mb-3">
                    <label class="form-label small fw-bold">CVV</label>
                    <input type="password" class="form-control" placeholder="123">
                </div>
            </div>

            <div class="alert alert-info small">
                ℹ️ <strong>Mode Test :</strong> Aucune donnée bancaire n'est réellement vérifiée. Cliquez sur valider pour créditer votre solde virtuel.
            </div>

            <button type="submit" class="btn btn-pay w-100 shadow">Confirmer la recharge</button>
            <a href="dashboard.jsp" class="btn btn-link w-100 text-muted mt-2 text-decoration-none small">Annuler et retourner au dashboard</a>
        </form>
    </div>
</div>

</body>
</html>