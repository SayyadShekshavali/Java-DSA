import java.util.*;
public class prac {
       public static void main(String[] args) {
	    Scanner input=new Scanner(System.in);
	    int A=input.nextInt();
	      int B=input.nextInt();
		int count=0;
      for(int i=1;i<=A;i++){
          for(int j=1;j<=B;j++){
              if(i!=j){
                  count++;
              }
          }
      }
      System.out.print(count);
    }
}
