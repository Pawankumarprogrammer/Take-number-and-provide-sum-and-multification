import java.util.*;
public class method {

    //writte a method sum of nn number
    
    public int sum_of_n_number(int num){

        int sum=0;
        for(int i=1;i<=num;i++){
            sum+=i;
        }
        return sum;

    }
    public int multi_of_n_number(int num){
        int multi=1;

        for (int i=1;i<=num;i++){
            multi=multi*i;
        }
        return multi;
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number to sub of number=");
        
        int num=sc.nextInt();

        //Create method class object

        method m=new method();

        int result1=m.sum_of_n_number(num);
        System.out.println(result1);

        int result2=m.multi_of_n_number(num);
        System.out.println(result2);


        
    }
}
