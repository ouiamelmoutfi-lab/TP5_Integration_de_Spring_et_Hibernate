import dao.IDao;
import entities.Product;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import java.util.List;

public class Presentation2 {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(HibernateConfig.class)) {

            IDao<Product> productDao = context.getBean(IDao.class);

            Product product = new Product("Produit 1", 100.0);
            productDao.create(product);
            System.out.println("Produit sauvegardé : " + product.getName() + " (" + product.getPrice() + ")");

            List<Product> products = productDao.findAll();
            System.out.println("Liste des produits en base (" + products.size() + ") :");
            for (Product p : products) {
                System.out.println("  - " + p);
            }
        }
    }
}
