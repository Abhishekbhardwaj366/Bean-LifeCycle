package in.Abhishek;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context =new AnnotationConfigApplicationContext(AppConfig.class);
//        OrderService order= context.getBean(OrderService.class);
//
//        order.placeOrder();
        CartService cart= context.getBean(CartService.class);
        System.out.println(cart.getValue(1));

        context.close();

    }
}