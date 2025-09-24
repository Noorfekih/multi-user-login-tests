Feature: je souhaite tester la page de connexion de site AtollPalme
  ETQ utilisateur je souhaite tester la connexion au site AtollPalme et l accees au produit

  @SingleUser
  Scenario: je verifie la page d authentification
    Given je me connecte sur l application Atoll Palme avec Email "name@gmail.com" et Password "PWDuser"
    Then je me redirige vers la page products

  @LoginAllUsers
  Scenario: Verifier la redirection pour tous les utilisateurs du fichier Excel
    Given je me connecte sur l application Atoll Palme avec un Email et un Password
    Then je me redirige vers la page products

