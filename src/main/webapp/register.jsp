<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Inscription - StudentLoan</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-body">
                    <h2 class="text-center mb-4">Créer un compte étudiant</h2>
                    
                    <form action="register" method="post">
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Nom</label>
                                <input type="text" name="nom" class="form-control" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Prénom</label>
                                <input type="text" name="prenom" class="form-control" required>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email Universitaire</label>
                            <input type="email" name="email" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Mot de passe</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>
                        <hr>
                        <div class="mb-3">
                            <label class="form-label">École / Université</label>
                            <input type="text" name="ecole" class="form-control" placeholder="Ex: USMS, OFPPT..." required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Numéro de carte étudiant</label>
                            <input type="text" name="numCarte" class="form-control" required>
                        </div>
                        
                        <button type="submit" class="btn btn-success w-100 mt-3">S'inscrire</button>
                    </form>
                    <div class="mt-3 text-center">
                        <a href="login.jsp">Déjà inscrit ? Connectez-vous</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>