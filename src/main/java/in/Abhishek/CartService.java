package in.Abhishek;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component

public class CartService  implements /*InitializingBean*/ BeanNameAware, DisposableBean {
    Map<Integer, String> mp;


    public  CartService(){
        mp= new HashMap<>();
        System.out.println("CartService constructor Called ");
    }
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Initialization callback");
//        mp.put(1,"Aditya");
//        mp.put(2,"Ronit");
//    }
    public void start(){
        System.out.println("Initialization callback");
        mp.put(1,"Aditya");
        mp.put(2,"Ronit");
    }
@PostConstruct
    public void start2(){
        System.out.println("Initialization callback");
        mp.put(1,"Aditya");
        mp.put(2,"Ronit");
    }
    public  void  addToCart(){
        System.out.println("Added to cart");
    }
    public String getValue(int key){
        return mp.get(key);
    }

    @Override
    public void setBeanName(String name) {

    }

    @Override
    public void destroy() throws Exception {
        mp.clear();
        System.out.println("Bean is grtting destroy");

    }
}
