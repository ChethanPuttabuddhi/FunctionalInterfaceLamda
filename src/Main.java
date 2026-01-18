import com.interview.preperation.Greet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Greet g = new Greet() {
            @Override
            public void greet() {
                System.out.println("Hi");
            }
        };

        // Functional interface to implement
        Greet g1 = () -> System.out.println("hello");

        g.greet();
        g1.greet();

        // Used in collections

        List<String> list = Arrays.asList("a", "b", "c");
        list.forEach( (item) -> {
            String x = item + "1";
            System.out.print(x);
        });
    }
}