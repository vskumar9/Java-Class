import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class sample {

    byte byteValue = 123;
    short shortValue = 2;
    int intValue = 2;
    long longValue = 2;
    float floatValue = 2;
    double doubleValue = 2;
    char charValue = '2';
    boolean booleanValue = true;

    String val = "sanjeev";

    String[] valu = {"sanjeev","sachin","saurav"};
    String[] arr = new String[3];
    int[] values = {1,2,3,4,5};

    List<String> list = new ArrayList<String>();

    Map<String,String> map = new HashMap<String,String>();

    Set<String> set = new HashSet<String>();

    //List<String> list = new ArrayList<String>();
    //Map<String,String> map = new HashMap<String,String>();

    public static void main(String[] args) {
//        sample s = new sample();
//        System.out.println(s.byteValue);
//        System.out.println(s.shortValue);
//        System.out.println(s.intValue);
//        System.out.println(s.longValue);
//        System.out.println(s.floatValue);
//        System.out.println(s.doubleValue);
//        System.out.println(s.charValue);
//        System.out.println(s.booleanValue);
//        System.out.println(s.val);

        Hello helloLambda = () -> System.out.println("Hello");
        Hello abusca = () -> {
            System.out.println("newibudf. ");
        };

        Predicate<Integer> IsEven = num -> num % 2 == 0;

        List<Integer> num = Arrays.asList(4, 1, 3, 5, 7);


        helloLambda.sayHello();

        abusca.sayHello();
//        String[] arr = new String[10];
//
//        for(int i=0;i<arr.length;i++){
//            arr[i] = i+"";
//        }
//
//        for(String str:arr){;
//            System.out.println(str);
//        }
//
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> evens = numbers.stream()
                .filter(IsEven)
                .collect(Collectors.toList());
        System.out.println(evens);

        Stream<Integer> stream = Stream.iterate(0, n -> n + 1);
        System.out.println(stream.toString());




// Square each number
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println(squares);



// [1, 4, 9, 16, 25, 36]

// Sum all elements
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
// 21

// Filter, transform, and sort
        List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Charlie");
        List<String> result = names.stream()
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

    }

}

@FunctionalInterface
interface Hello {
    void sayHello();
}

@FunctionalInterface
interface Multi {
    int Multiple(int val);
}