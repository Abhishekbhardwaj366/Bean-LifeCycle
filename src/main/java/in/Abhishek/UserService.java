package in.Abhishek;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

//@Component("userName")
public  class  UserService implements BeanNameAware{
    public UserService() {
        System.out.println("User Service called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is " + name);
    }
}
