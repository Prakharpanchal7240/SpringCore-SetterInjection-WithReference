package springcore.setterwithref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        
    	ApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
    	Employee bean = context.getBean("employee", Employee.class);
    	System.out.println(bean);
    	
    }
}
