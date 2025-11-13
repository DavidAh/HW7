
package lambdafunctionalinterfaces;

import java.util.List;


@FunctionalInterface
   interface FunctionalInterfaceObj<T> {
      T operation(List<T> nums);
   }


public class LambdaFunctionalInterfacesObj
{

    public static Integer AddInts(List<Integer> integers)
    {

        FunctionalInterfaceObj<Integer> sumListInts = list -> {

            int sum = 0;
            for (int number : list) 
            {
                sum += number;
            }
            return sum;
        };

        int listSum = sumListInts.operation(integers);

        System.out.println("sum of integers = " + listSum);

        return listSum;
    
    }


    public static String ConcatStrings(List <String> strings)
    {
        String returnString;

        FunctionalInterfaceObj<String> concatStrings = list -> {

            String concatString = "";
            for (String str : list) 
            {
                concatString = concatString.concat(str);
            }
            return concatString;
        };

        returnString = concatStrings.operation(strings);

        System.out.println("Concated String = " + returnString);


        return returnString;

    }



    public static Double addDoubles(List<Double> doubles) 
    {
        Double returnDoub;

        FunctionalInterfaceObj<Double> sumList = list -> {

            Double sum = 0.0;
            for (Double number : list) 
            {
                sum += number;
            }
            return sum;
        };

        returnDoub = sumList.operation(doubles);

        System.out.println("sum of doubles = " + returnDoub);
    
        return returnDoub;

    }
}