# Gestion de Station-Service

Application Java pour la gestion complète d'une station-service, incluant la gestion des carburants, pompes, citernes, employés et ventes.

## Fonctionnalités

### Modules principaux

1. **Gestion des carburants**
   - Ajouter, modifier, supprimer des carburants
   - Liste des carburants avec prix par litre
   - Recherche par nom

2. **Gestion des pompes**
   - Ajouter, modifier, supprimer des pompes
   - Activer/désactiver des pompes
   - Lister les pompes par carburant

3. **Suivi des citernes**
   - Gestion des citernes (capacité, quantité actuelle)
   - Approvisionnement des citernes
   - Alerte automatique pour les citernes avec niveau bas (< 20%)
   - Calcul automatique du niveau de remplissage

4. **Gestion des employés**
   - Ajouter, modifier, supprimer des employés
   - Gestion des informations (nom, prénom, matricule, poste, date d'embauche, téléphone)
   - Recherche par matricule ou poste

5. **Vente journalière**
   - Enregistrement des ventes avec mise à jour automatique des citernes
   - Historique des ventes
   - Ventes du jour
   - Filtrage par carburant, employé ou pompe

6. **Rapports de consommation**
   - Rapport journalier
   - Rapport mensuel
   - Rapport par carburant
   - Rapport par employé
   - Rapport par pompe

## Structure du projet

```
projet java avance/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── station/
│   │   │           ├── Main.java
│   │   │           ├── dao/
│   │   │           │   ├── CarburantDAO.java
│   │   │           │   ├── PompeDAO.java
│   │   │           │   ├── CiterneDAO.java
│   │   │           │   ├── EmployeDAO.java
│   │   │           │   └── VenteDAO.java
│   │   │           ├── entity/
│   │   │           │   ├── Carburant.java
│   │   │           │   ├── Pompe.java
│   │   │           │   ├── Citerne.java
│   │   │           │   ├── Employe.java
│   │   │           │   └── Vente.java
│   │   │           ├── service/
│   │   │           │   ├── CarburantService.java
│   │   │           │   ├── PompeService.java
│   │   │           │   ├── CiterneService.java
│   │   │           │   ├── EmployeService.java
│   │   │           │   ├── VenteService.java
│   │   │           │   └── RapportService.java
│   │   │           └── util/
│   │   │               └── EntityManagerUtil.java
│   │   └── resources/
│   │       └── META-INF/
│   │           └── persistence.xml
```

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MySQL Server 8.0+

## Configuration de la base de données

1. Créer une base de données MySQL (ou laisser l'application la créer automatiquement)
2. Modifier le fichier `src/main/resources/META-INF/persistence.xml` pour configurer vos identifiants :

```xml
<property name="javax.persistence.jdbc.user" value="votre_utilisateur"/>
<property name="javax.persistence.jdbc.password" value="votre_mot_de_passe"/>
```

## Installation et exécution

1. Cloner ou télécharger le projet
2. Naviguer vers le répertoire du projet
3. Compiler avec Maven :
```bash
mvn clean install
```

4. Exécuter l'application :
```bash
mvn exec:java -Dexec.mainClass="com.station.Main"
```

Ou directement avec le JAR compilé :
```bash
java -jar target/gestion-station-service-1.0-SNAPSHOT.jar
```

## Utilisation

L'application dispose d'une interface console interactive avec les menus suivants :

- **Menu principal** : Accès à tous les modules
- **Gestion des carburants** : CRUD complet sur les carburants
- **Gestion des pompes** : CRUD et activation/désactivation
- **Gestion des citernes** : CRUD, approvisionnement et alertes
- **Gestion des employés** : CRUD et recherche
- **Gestion des ventes** : Enregistrement et historique
- **Rapports** : Différents types de rapports statistiques

## Schéma de la base de données

### Tables

- **carburant** : Liste des carburants disponibles
- **pompe** : Pompes de distribution
- **citerne** : Citernes de stockage
- **employe** : Employés de la station
- **vente** : Historique des ventes

### Relations

- Une pompe est associée à un carburant
- Une citerne est associée à un carburant
- Une vente est associée à un carburant, une pompe et un employé

## Technologies utilisées

- Java 17
- Maven (gestion de dépendances)
- Hibernate JPA (ORM)
- MySQL (base de données)
- SLF4J (logging)

## Auteur

Projet réalisé dans le cadre d'un cours de Java avancé.
