import java.util.Scanner;

public class test {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number not other");
        String input = sc.nextLine();
        try{
            int num = Integer.parseInt(input);
            System.out.println("Value of x : "+ num);

        }catch(Exception e){
            System.out.println(e);
        }



    }
    
}
