package Filter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Filterproblems {
    public static void main(String args[]){
        int[] arr=new int[10];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        List<Integer> list= Arrays.stream(arr)
                .filter(i->i%2==0)
                .boxed()
                .collect(Collectors.toList());
        System.out.println(list);



        List<Integer> list1=Arrays.asList(1,2,3,4,5,3,4,2,5).stream()
                .sorted()
                .collect((Collectors.toList()));
        System.out.println(list1);



        List<String> names=Arrays.asList("srikanth","yaswanth","vivek","Awer")
                .stream()
                .filter(name->name.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println(names);

        List<Integer> num=Arrays.asList(11,12,30,40,5,6,7,8,9,10,2,3,4,5,6,7,8,9,110);
        List<Integer> evns=num.stream()
                .filter(i->i%2==0 && i>10)
                .collect(Collectors.toList());
        System.out.println(evns);
        System.out.println(num);

        List<Integer>duplicates=num.stream()
                .filter(n1-> Collections.frequency(num, n1)>1)
                .collect(Collectors.toList());
        System.out.println(duplicates);
    }
}
