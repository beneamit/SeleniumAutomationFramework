import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestDemo {

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Before Method....");
    }

    @AfterMethod
    public void afterMethod(){

        System.out.println("After Method....");
    }

    @Test
    public void testMethod(){
        System.out.println("This is test method...");
    }

    @Test
    public void testMethod2(){
        System.out.println("This is second method added..");
    }
}
