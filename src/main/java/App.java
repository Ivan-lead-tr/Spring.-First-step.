import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());

        HelloWorld bean1 =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean1.getMessage());

        boolean comparison = bean == bean1;
        System.out.println(comparison);

        Cat catbean1 = (Cat) applicationContext.getBean("cat");
        System.out.println(catbean1.getMessage());

        Cat catbean2 = (Cat) applicationContext.getBean("cat");
        System.out.println(catbean2.getMessage());

        boolean comparison1 = catbean1 == catbean2;
        System.out.println(comparison1);

    }
}