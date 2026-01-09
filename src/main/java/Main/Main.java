package main.java.Main;

import main.java.Builder.CharacterBuilder;
import main.java.Command.*;
import main.java.Composite.*;
import main.java.Core.Character;
import main.java.Core.Party;
import main.java.DAO.CharacterDAO;
import main.java.Decorator.FireResistance;
import main.java.Decorator.Invisibility;
import main.java.Decorator.Telepathy;
import main.java.Settings.GameSettings;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static CharacterDAO dao = new CharacterDAO();
    private static GameSettings settings = GameSettings.getInstance();
    private static Party currentParty = null;

    public static void main(String[] args) {
        afficherBanniere();

        creerPersonnagesDeBase();

        boolean continuer = true;
        while (continuer) {
            afficherMenuPrincipal();
            int choix = lireChoix(1, 9);

            switch (choix) {
                case 1:
                    creerPersonnage();
                    break;
                case 2:
                    ajouterCapacites();
                    break;
                case 3:
                    validerPersonnage();
                    break;
                case 4:
                    afficherTousPersonnages();
                    break;
                case 5:
                    gererEquipe();
                    break;
                case 6:
                    gererHierarchie();
                    break;
                case 7:
                    combattre();
                    break;
                case 8:
                    combatAvance();
                    break;
                case 9:
                    trierPersonnages();
                    break;
                case 10:
                    configurerJeu();
                    break;
                case 11:
                    continuer = false;
                    System.out.println("\n Au revoir !\n");
                    break;
            }

            if (continuer) {
                pause();
            }
        }

        scanner.close();
    }

    private static void afficherBanniere() {
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║       GÉNÉRATEUR DE PERSONNAGES - JEU DE RÔLE               ║");
        System.out.println("╚═════════════════════════════════════════════════════════════╝\n");
    }

    private static void afficherMenuPrincipal() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                      MENU PRINCIPAL                           ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Créer un personnage                                       ║");
        System.out.println("║  2. Ajouter des capacités spéciales                           ║");
        System.out.println("║  3. Valider un personnage                                     ║");
        System.out.println("║  4. Afficher tous les personnages                             ║");
        System.out.println("║  5. Gérer l'équipe (simple)                                   ║");
        System.out.println("║  6. Gérer la hiérarchie (Armée/Division/Escouade)             ║");
        System.out.println("║  7. Combat simple (comparaison)                               ║");
        System.out.println("║  8. Combat avancé (avec actions)                              ║");
        System.out.println("║  9. Trier les personnages                                     ║");
        System.out.println("║  10. Configurer le jeu                                        ║");
        System.out.println("║  11. Quitter                                                  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        System.out.print("\nVotre choix : ");
    }

    private static void combatAvance() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║               SYSTÈME DE COMBAT AVANCÉ                        ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (dao.count() < 2) {
            System.out.println("️ Il faut au moins 2 personnages pour un combat !");
            return;
        }

        CombatInvoker combat = new CombatInvoker();

        // Sélection des combattants
        System.out.println("Sélectionnez le premier combattant:");
        Character combattant1 = choisirPersonnage("Combattant 1");
        if (combattant1 == null) return;
        combat.addParticipant(combattant1);

        System.out.println("\nSélectionnez le second combattant:");
        Character combattant2 = choisirPersonnage("Combattant 2");
        if (combattant2 == null) return;

        if (combattant1.getName().equals(combattant2.getName())) {
            System.out.println("⚠️ Un personnage ne peut pas combattre contre lui-même !");
            return;
        }
        combat.addParticipant(combattant2);

        combat.startCombat();

        // Boucle de combat
        boolean combatEnCours = true;
        while (combatEnCours) {
            System.out.println("\n═══════════════════════════════════════════════════════════════");
            System.out.println("QUE FAIRE ?");
            System.out.println("1. " + combattant1.getName() + " attaque " + combattant2.getName());
            System.out.println("2. " + combattant2.getName() + " attaque " + combattant1.getName());
            System.out.println("3. " + combattant1.getName() + " se défend");
            System.out.println("4. " + combattant2.getName() + " se défend");
            System.out.println("5. Utiliser une capacité spéciale");
            System.out.println("6. Soigner un personnage");
            System.out.println("7. Afficher l'historique");
            System.out.println("8. Annuler la dernière action");
            System.out.println("9. Terminer le combat");
            System.out.print("\nVotre choix : ");

            int choix = lireChoix(1, 9);

            GameCommand command = null;

            switch (choix) {
                case 1:
                    command = new AttackCommand(combattant1, combattant2);
                    break;
                case 2:
                    command = new AttackCommand(combattant2, combattant1);
                    break;
                case 3:
                    command = new DefendCommand(combattant1);
                    break;
                case 4:
                    command = new DefendCommand(combattant2);
                    break;
                case 5:
                    System.out.print("Qui lance la capacité (1 ou 2) ? ");
                    int lanceur = lireChoix(1, 2);
                    System.out.print("Nom de la capacité : ");
                    String capacite = scanner.nextLine();
                    System.out.print("Sur qui (1=soi, 2=adversaire) ? ");
                    int cible = lireChoix(1, 2);

                    Character caster = (lanceur == 1) ? combattant1 : combattant2;
                    Character target = (cible == 1) ? caster :
                            (caster == combattant1 ? combattant2 : combattant1);
                    command = new SpecialAbilityCommand(caster, target, capacite);
                    break;
                case 6:
                    System.out.print("Qui soigne (1 ou 2) ? ");
                    int soigneur = lireChoix(1, 2);
                    System.out.print("Qui est soigné (1 ou 2) ? ");
                    int soigne = lireChoix(1, 2);

                    Character healer = (soigneur == 1) ? combattant1 : combattant2;
                    Character healed = (soigne == 1) ? combattant1 : combattant2;
                    command = new HealCommand(healer, healed);
                    break;
                case 7:
                    combat.showHistory();
                    break;
                case 8:
                    combat.undoLastAction();
                    break;
                case 9:
                    combatEnCours = false;
                    break;
            }

            if (command != null) {
                combat.executeAction(command);
            }
        }

        combat.endCombat();

        // Options post-combat
        System.out.println("\n1. Rejouer le combat");
        System.out.println("2. Sauvegarder l'historique");
        System.out.println("3. Retour au menu");
        System.out.print("\nVotre choix : ");
        int postChoix = lireChoix(1, 3);

        switch (postChoix) {
            case 1:
                combat.replayCombat();
                break;
            case 2:
                System.out.println("\n" + combat.saveHistory());
                break;
        }
    }

    private static void creerPersonnage() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              CRÉATION D'UN NOUVEAU PERSONNAGE        1        ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.print("Nom du personnage : ");
        String nom = scanner.nextLine();

        System.out.print("Point de Vie : ");
        int vie = lireEntier();

        System.out.print("Force (0-100) : ");
        int force = lireEntier();

        System.out.print("Agilité (0-100) : ");
        int agilite = lireEntier();

        System.out.print("Intelligence (0-100) : ");
        int intelligence = lireEntier();

        System.out.print("Chance (0-100) : ");
        int chance = lireEntier();

        System.out.print("Charisme (0-100) : ");
        int charisme = lireEntier();

        try {
            CharacterBuilder builder = new CharacterBuilder();
            Character personnage = builder
                    .setName(nom)
                    .setHealth(vie)
                    .setStrength(force)
                    .setAgility(agilite)
                    .setIntelligence(intelligence)
                    .setLuck(chance)
                    .setCharisma(charisme)
                    .build();

            dao.save(personnage);
            System.out.println("\nPersonnage créé avec succès !");
            System.out.println(personnage.getDescription());
        } catch (Exception e) {
            System.out.println("\nErreur : " + e.getMessage());
        }
    }

    private static void ajouterCapacites() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              AJOUTER DES CAPACITÉS SPÉCIALES                  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (dao.count() == 0) {
            System.out.println("Aucun personnage disponible. Créez-en un d'abord !");
            return;
        }

        Character personnage = choisirPersonnage("À quel personnage ajouter des capacités ?");
        if (personnage == null) return;

        boolean continuer = true;
        Character personnageAmeliore = personnage;

        while (continuer) {
            System.out.println("\n─────────────────────────────────────────────");
            System.out.println("Personnage actuel :");
            System.out.println(personnageAmeliore.getDescription());
            System.out.println("\n─────────────────────────────────────────────");
            System.out.println("Capacités disponibles :");
            System.out.println("  1. Résistance au Feu (+10 Force, +25 Puissance)");
            System.out.println("  2. Invisibilité (+15 Agilité, +20 Puissance)");
            System.out.println("  3. Télépathie (+20 Intelligence, +30 Puissance)");
            System.out.println("  4. Terminer et sauvegarder");
            System.out.print("\nVotre choix : ");

            int choix = lireChoix(1, 4);

            switch (choix) {
                case 1:
                    personnageAmeliore = new FireResistance(personnageAmeliore);
                    System.out.println("Résistance au Feu ajoutée !");
                    break;
                case 2:
                    personnageAmeliore = new Invisibility(personnageAmeliore);
                    System.out.println("Invisibilité ajoutée !");
                    break;
                case 3:
                    personnageAmeliore = new Telepathy(personnageAmeliore);
                    System.out.println("Télépathie ajoutée !");
                    break;
                case 4:
                    continuer = false;
                    break;
            }
        }

        dao.save(personnageAmeliore);
        System.out.println("\nPersonnage amélioré sauvegardé !");
        System.out.println(personnageAmeliore.getDescription());
    }

    private static void validerPersonnage() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                VALIDATION D'UN PERSONNAGE                     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (dao.count() == 0) {
            System.out.println("Aucun personnage disponible !");
            return;
        }

        Character personnage = choisirPersonnage("Quel personnage valider ?");
        if (personnage == null) return;

        System.out.println("\nRègles du jeu :");
        System.out.println("  - Maximum de points de stats : " + settings.getMaxStatPoints());
        System.out.println("  - Toutes les stats doivent être positives");
        System.out.println("  - Le nom ne doit pas être vide");
        System.out.println("\nValidation en cours...\n");

        boolean valide = settings.isValid(personnage);

        if (valide) {
            System.out.println("\nLe personnage est VALIDE !");
        } else {
            System.out.println("\nLe personnage est INVALIDE !");
        }
    }

    private static void afficherTousPersonnages() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              LISTE DE TOUS LES PERSONNAGES                    ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        List<Character> tous = dao.findAll();

        if (tous.isEmpty()) {
            System.out.println("Aucun personnage créé pour le moment.");
            return;
        }

        System.out.println("Nombre total : " + tous.size() + "\n");
        for (int i = 0; i < tous.size(); i++) {
            System.out.println((i + 1) + ". " + tous.get(i).getDescription());
        }
    }

    private static void gererEquipe() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  GESTION DE L'ÉQUIPE                          ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.println("1. Créer une nouvelle équipe");
        System.out.println("2. Ajouter un membre à l'équipe");
        System.out.println("3. Retirer un membre de l'équipe");
        System.out.println("4. Afficher l'équipe");
        System.out.println("5. Statistiques de l'équipe");
        System.out.print("\nVotre choix : ");

        int choix = lireChoix(1, 5);

        switch (choix) {
            case 1:
                System.out.print("\nNom de l'équipe : ");
                String nomEquipe = scanner.nextLine();
                currentParty = new Party(nomEquipe);
                System.out.println("Équipe '" + nomEquipe + "' créée !");
                break;

            case 2:
                if (currentParty == null) {
                    System.out.println("Créez d'abord une équipe !");
                    return;
                }
                if (dao.count() == 0) {
                    System.out.println("Aucun personnage disponible !");
                    return;
                }
                Character aAjouter = choisirPersonnage("Quel personnage ajouter ?");
                if (aAjouter != null) {
                    currentParty.addMember(aAjouter);
                }
                break;

            case 3:
                if (currentParty == null || currentParty.getMemberCount() == 0) {
                    System.out.println("L'équipe est vide !");
                    return;
                }
                System.out.print("Nom du personnage à retirer : ");
                String nomRetirer = scanner.nextLine();
                currentParty.removeMemberByName(nomRetirer);
                break;

            case 4:
                if (currentParty == null) {
                    System.out.println("Aucune équipe créée !");
                    return;
                }
                currentParty.displayTeam();
                break;

            case 5:
                if (currentParty == null || currentParty.getMemberCount() == 0) {
                    System.out.println("L'équipe est vide !");
                    return;
                }
                System.out.println("\nSTATISTIQUES DE L'ÉQUIPE");
                System.out.println("─────────────────────────────────────────────");
                System.out.println("Nom : " + currentParty.getName());
                System.out.println("Membres : " + currentParty.getMemberCount());
                System.out.println("Puissance totale : " + currentParty.getTotalPower());
                System.out.println("Puissance moyenne : " +
                        (currentParty.getTotalPower() / currentParty.getMemberCount()));
                break;
        }
    }




    private static void combattre() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  SIMULATION DE COMBAT                         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (dao.count() < 2) {
            System.out.println("Il faut au moins 2 personnages pour un combat !");
            return;
        }

        System.out.println("Choisissez le premier combattant :");
        Character combattant1 = choisirPersonnage("Combattant 1");
        if (combattant1 == null) return;

        System.out.println("\nChoisissez le second combattant :");
        Character combattant2 = choisirPersonnage("Combattant 2");
        if (combattant2 == null) return;

        if (combattant1.getName().equals(combattant2.getName())) {
            System.out.println("Un personnage ne peut pas combattre contre lui-même !");
            return;
        }

        System.out.println("\n DÉBUT DU COMBAT !");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("1 " + combattant1.getName());
        System.out.println("   " + combattant1.getDescription());
        System.out.println();

        System.out.println("2 " + combattant2.getName());
        System.out.println("   " + combattant2.getDescription());
        System.out.println();

        System.out.println("═══════════════════════════════════════════════════════════════");

        int power1 = combattant1.getPowerLevel();
        int power2 = combattant2.getPowerLevel();

        System.out.println("\n Calcul des puissances...");
        System.out.println("   " + combattant1.getName() + " : " + power1 + " points");
        System.out.println("   " + combattant2.getName() + " : " + power2 + " points");
        System.out.println();

        if (power1 > power2) {
            int difference = power1 - power2;
            System.out.println(" VAINQUEUR : " + combattant1.getName() + " !");
            System.out.println("   Victoire avec " + difference + " points d'avance");
        } else if (power2 > power1) {
            int difference = power2 - power1;
            System.out.println(" VAINQUEUR : " + combattant2.getName() + " !");
            System.out.println("   Victoire avec " + difference + " points d'avance");
        } else {
            System.out.println(" MATCH NUL !");
            System.out.println("   Les deux combattants ont la même puissance !");
        }

        System.out.println("\n═══════════════════════════════════════════════════════════════");
    }

    private static void trierPersonnages() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  TRI DES PERSONNAGES                          ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        if (currentParty == null || currentParty.getMemberCount() == 0) {
            System.out.println(" Créez une équipe avec des membres d'abord !");
            return;
        }

        System.out.println("Comment voulez-vous trier ?");
        System.out.println("1. Par puissance (décroissant)");
        System.out.println("2. Par nom (alphabétique)");
        System.out.print("\nVotre choix : ");

        int choix = lireChoix(1, 2);

        System.out.println();
        List<Character> tries;

        if (choix == 1) {
            tries = currentParty.sortByPower();
            System.out.println(" Personnages triés par PUISSANCE (décroissant) :\n");
        } else {
            tries = currentParty.sortByName();
            System.out.println(" Personnages triés par NOM (alphabétique) :\n");
        }

        for (int i = 0; i < tries.size(); i++) {
            Character c = tries.get(i);
            System.out.println((i + 1) + ". " + c.getDescription());
        }
    }

    private static void configurerJeu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                  CONFIGURATION DU JEU                         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        settings.displayRules();

        System.out.println("\nQue voulez-vous modifier ?");
        System.out.println("1. Maximum de points total");
        System.out.println("2. Minimum par statistique");
        System.out.println("3. Maximum par statistique");
        System.out.println("4. Retour au menu");
        System.out.print("\nVotre choix : ");

        int choix = lireChoix(1, 4);

        if (choix == 4) {
            System.out.println(" Configuration annulée.");
            return;
        }

        System.out.print("\nNouvelle valeur : ");
        int valeur = lireEntier();

        try {
            switch (choix) {
                case 1:
                    settings.setMaxStatPoints(valeur);
                    break;
                case 2:
                    settings.setMinStatValue(valeur);
                    break;
                case 3:
                    settings.setMaxStatValue(valeur);
                    break;
            }
        } catch (Exception e) {
            System.out.println(" Erreur : " + e.getMessage());
        }
    }

    private static Army currentArmy = null;

    private static void gererHierarchie() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║            GESTION HIÉRARCHIQUE DES UNITÉS                    ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.println("1. Créer une nouvelle armée");
        System.out.println("2. Ajouter une division à l'armée");
        System.out.println("3. Créer et ajouter une escouade à une division");
        System.out.println("4. Ajouter un personnage à une escouade");
        System.out.println("5. Afficher la hiérarchie complète");
        System.out.println("6. Afficher les statistiques de l'armée");
        System.out.println("7. Trouver un personnage dans l'armée");
        System.out.println("8. Retirer une unité");
        System.out.println("9. Retour au menu");
        System.out.print("\nVotre choix : ");

        int choix = lireChoix(1, 9);

        switch (choix) {
            case 1:
                creerArmee();
                break;
            case 2:
                ajouterDivision();
                break;
            case 3:
                ajouterEscouade();
                break;
            case 4:
                ajouterPersonnageEscouade();
                break;
            case 5:
                afficherHierarchie();
                break;
            case 6:
                afficherStatistiquesArmee();
                break;
            case 7:
                trouverPersonnage();
                break;
            case 8:
                retirerUnite();
                break;
        }
    }

    private static void creerArmee() {
        System.out.print("\nNom de l'armée : ");
        String nom = scanner.nextLine();

        System.out.print("Nombre maximum de divisions (défaut: 3) : ");
        String maxStr = scanner.nextLine();
        int maxDivisions = maxStr.isEmpty() ? 3 : Integer.parseInt(maxStr);

        currentArmy = new Army(nom, maxDivisions);

        System.out.print("Faction (optionnel) : ");
        String faction = scanner.nextLine();
        if (!faction.isEmpty()) {
            currentArmy.setFaction(faction);
        }

        System.out.println("\n✓ Armée '" + nom + "' créée avec succès !");
    }

    private static void ajouterDivision() {
        if (currentArmy == null) {
            System.out.println(" Créez d'abord une armée !");
            return;
        }

        System.out.print("\nNom de la division : ");
        String nom = scanner.nextLine();

        System.out.print("Nombre maximum d'escouades (défaut: 5) : ");
        String maxStr = scanner.nextLine();
        int maxSquads = maxStr.isEmpty() ? 5 : Integer.parseInt(maxStr);

        Division division = new Division(nom, maxSquads);
        currentArmy.add(division);
    }

    private static void ajouterEscouade() {
        if (currentArmy == null || currentArmy.getChildren().isEmpty()) {
            System.out.println("⚠️ Créez d'abord une armée avec au moins une division !");
            return;
        }

        System.out.println("\nDivisions disponibles:");
        List<Unit> divisions = currentArmy.getChildren();
        for (int i = 0; i < divisions.size(); i++) {
            System.out.println((i + 1) + ". " + divisions.get(i).toString());
        }

        System.out.print("\nChoisir une division : ");
        int choix = lireChoix(1, divisions.size());
        Division division = (Division) divisions.get(choix - 1);

        System.out.print("Nom de l'escouade : ");
        String nom = scanner.nextLine();

        System.out.print("Nombre maximum de membres (défaut: 10) : ");
        String maxStr = scanner.nextLine();
        int maxMembers = maxStr.isEmpty() ? 10 : Integer.parseInt(maxStr);

        Squad squad = new Squad(nom, maxMembers);
        division.add(squad);
    }

    private static void ajouterPersonnageEscouade() {
        if (currentArmy == null) {
            System.out.println(" Créez d'abord une armée !");
            return;
        }

        if (dao.count() == 0) {
            System.out.println(" Aucun personnage disponible !");
            return;
        }

        // Trouver toutes les escouades
        List<Squad> squads = new ArrayList<>();
        for (Unit division : currentArmy.getChildren()) {
            for (Unit squad : division.getChildren()) {
                squads.add((Squad) squad);
            }
        }

        if (squads.isEmpty()) {
            System.out.println("⚠️ Aucune escouade disponible ! Créez-en une d'abord.");
            return;
        }

        System.out.println("\nEscouades disponibles:");
        for (int i = 0; i < squads.size(); i++) {
            Squad s = squads.get(i);
            System.out.println((i + 1) + ". " + s.getHierarchyPath() +
                    " [" + s.getMemberCount() + "/" + s.getMaxMembers() + "]");
        }

        System.out.print("\nChoisir une escouade : ");
        int choix = lireChoix(1, squads.size());
        Squad squad = squads.get(choix - 1);

        Character perso = choisirPersonnage("Quel personnage ajouter ?");
        if (perso != null) {
            CharacterUnit unit = new CharacterUnit(perso);
            squad.add(unit);
        }
    }

    private static void afficherHierarchie() {
        if (currentArmy == null) {
            System.out.println("⚠️ Aucune armée créée !");
            return;
        }

        currentArmy.display(0);
    }

    private static void afficherStatistiquesArmee() {
        if (currentArmy == null) {
            System.out.println("⚠️ Aucune armée créée !");
            return;
        }

        currentArmy.displayStatistics();
    }

    private static void trouverPersonnage() {
        if (currentArmy == null) {
            System.out.println("⚠️ Aucune armée créée !");
            return;
        }

        System.out.print("\nNom du personnage à chercher : ");
        String nom = scanner.nextLine();

        Character found = currentArmy.findCharacter(nom);
        if (found != null) {
            System.out.println("\n✓ Personnage trouvé !");
            System.out.println(found.getDescription());
        } else {
            System.out.println("\n✗ Personnage '" + nom + "' introuvable dans l'armée");
        }
    }

    private static void retirerUnite() {
        if (currentArmy == null) {
            System.out.println("⚠️ Aucune armée créée !");
            return;
        }

        System.out.println("\nQue voulez-vous retirer ?");
        System.out.println("1. Une division");
        System.out.println("2. Une escouade");
        System.out.println("3. Un personnage");
        System.out.print("\nVotre choix : ");

        int type = lireChoix(1, 3);

        switch (type) {
            case 1:
                List<Unit> divisions = currentArmy.getChildren();
                if (divisions.isEmpty()) {
                    System.out.println("⚠️ Aucune division dans l'armée");
                    return;
                }
                System.out.println("\nDivisions:");
                for (int i = 0; i < divisions.size(); i++) {
                    System.out.println((i + 1) + ". " + divisions.get(i).getName());
                }
                System.out.print("\nChoisir : ");
                int d = lireChoix(1, divisions.size());
                currentArmy.remove(divisions.get(d - 1));
                break;

            case 2:
                // Liste toutes les escouades
                List<Squad> allSquads = new ArrayList<>();
                List<Division> parentDivisions = new ArrayList<>();
                for (Unit div : currentArmy.getChildren()) {
                    for (Unit sq : div.getChildren()) {
                        allSquads.add((Squad) sq);
                        parentDivisions.add((Division) div);
                    }
                }
                if (allSquads.isEmpty()) {
                    System.out.println("⚠️ Aucune escouade disponible");
                    return;
                }
                System.out.println("\nEscouades:");
                for (int i = 0; i < allSquads.size(); i++) {
                    System.out.println((i + 1) + ". " + allSquads.get(i).getHierarchyPath());
                }
                System.out.print("\nChoisir : ");
                int s = lireChoix(1, allSquads.size());
                parentDivisions.get(s - 1).remove(allSquads.get(s - 1));
                break;

            case 3:
                System.out.print("Nom du personnage : ");
                String nom = scanner.nextLine();
                Character found = currentArmy.findCharacter(nom);
                if (found == null) {
                    System.out.println("✗ Personnage introuvable");
                    return;
                }
                // Trouver et retirer le personnage
                for (Unit div : currentArmy.getChildren()) {
                    for (Unit sq : div.getChildren()) {
                        Squad squad = (Squad) sq;
                        for (Unit member : squad.getChildren()) {
                            CharacterUnit cu = (CharacterUnit) member;
                            if (cu.getCharacter().getName().equals(nom)) {
                                squad.remove(member);
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }

    private static void creerPersonnagesDeBase() {
        System.out.println(" Création des personnages de base...\n");

        CharacterBuilder builder = new CharacterBuilder();

        try {
            Character warrior = builder
                    .setName("Thorin le Guerrier")
                    .setHealth(150)
                    .setStrength(80)
                    .setAgility(50)
                    .setIntelligence(30)
                    .setLuck(40)
                    .setCharisma(60)
                    .build();
            dao.save(warrior);

            Character mage = builder.reset()
                    .setName("Gandalf le Sage")
                    .setHealth(100)
                    .setStrength(30)
                    .setAgility(40)
                    .setIntelligence(95)
                    .setLuck(70)
                    .setCharisma(85)
                    .build();
            dao.save(mage);

            Character rogue = builder.reset()
                    .setName("Shadow l'Assassin")
                    .setHealth(120)
                    .setStrength(50)
                    .setAgility(95)
                    .setIntelligence(45)
                    .setLuck(80)
                    .setCharisma(35)
                    .build();
            dao.save(rogue);

            Character archer = builder.reset()
                    .setName("Legolas l'Archer")
                    .setHealth(130)
                    .setStrength(60)
                    .setAgility(90)
                    .setIntelligence(55)
                    .setLuck(75)
                    .setCharisma(70)
                    .build();
            dao.save(archer);

            System.out.println("✓ " + dao.count() + " personnages de base créés avec succès !");
            System.out.println("   - Thorin le Guerrier (Tank robuste)");
            System.out.println("   - Gandalf le Sage (Mage puissant)");
            System.out.println("   - Shadow l'Assassin (Agile et chanceux)");
            System.out.println("   - Legolas l'Archer (Équilibré et précis)");
            System.out.println("\n Vous pouvez utiliser ces personnages ou en créer de nouveaux !\n");

        } catch (Exception e) {
            System.out.println("✗ Erreur lors de la création des personnages de base : " + e.getMessage());
        }
    }

    private static Character choisirPersonnage(String message) {
        List<Character> tous = dao.findAll();

        if (tous.isEmpty()) {
            System.out.println(" Aucun personnage disponible !");
            return null;
        }

        System.out.println("\n" + message);
        System.out.println("─────────────────────────────────────────────");
        for (int i = 0; i < tous.size(); i++) {
            System.out.println((i + 1) + ". " + tous.get(i).getName() +
                    " (Puissance: " + tous.get(i).getPowerLevel() + ")");
        }
        System.out.print("\nNuméro du personnage : ");

        int choix = lireChoix(1, tous.size());
        return tous.get(choix - 1);
    }

    private static int lireChoix(int min, int max) {
        while (true) {
            int choix = lireEntier();
            if (choix >= min && choix <= max) {
                return choix;
            }
            System.out.print(" Choix invalide. Entrez un nombre entre " + min + " et " + max + " : ");
        }
    }

    private static int lireEntier() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print(" Veuillez entrer un nombre valide : ");
            }
        }
    }

    private static void pause() {
        System.out.println("\n[Appuyez sur Entrée pour continuer...]");
        scanner.nextLine();
    }
}