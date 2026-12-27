# TP 5 — Intégration de Spring et Hibernate

Projet Java / Maven illustrant l'intégration de **Spring Framework 5** (`spring-context`, `spring-orm`, `spring-tx`) avec **Hibernate 5** (`LocalSessionFactoryBean`, `HibernateTransactionManager`) et **MariaDB**.

## Structure du projet

```text
TP5_Spring_Hibernate/
├── pom.xml
├── src/main/
│   ├── java/
│   │   ├── entities/Product.java
│   │   ├── dao/IDao.java
│   │   ├── metier/ProductDaoImpl.java
│   │   ├── util/HibernateConfig.java
│   │   ├── TestHibernate.java
│   │   └── Presentation2.java
│   └── resources/
│       └── application.properties
└── captures/
    ├── 01-configuration.png
    ├── 02-persistance.png
    └── 03-mariadb.png
```



## Vérifier la configuration (`TestHibernate`)

`TestHibernate` démarre le contexte Spring (`AnnotationConfigApplicationContext`) et vérifie la disponibilité de `SessionFactory` et de `HibernateTransactionManager`.

![Vérification de SessionFactory et HibernateTransactionManager](captures/01-configuration.png)

## Enregistrer un produit (`Presentation2`)

`Presentation2` récupère le bean `IDao<Product>`, enregistre `Produit 1` (`100.0`) puis affiche la liste des produits persistés.

![Exécution de Presentation2](captures/02-persistance.png)

## Vérification dans MariaDB

La table `product` créée par Hibernate contient bien la ligne insérée (`id = 1`, `name = Produit 1`, `price = 100`).

![Vérification de la table product dans MariaDB](captures/03-mariadb.png)
