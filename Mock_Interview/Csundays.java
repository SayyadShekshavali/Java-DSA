import java.util.Scanner;
public class Csundays {
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
        String day=sc.nextLine().toLowerCase();
        int n=sc.nextInt();
        int nextSunday=0;
        switch(day){
            case "mon":
              nextSunday=6;
              break;
             case "tue":
              nextSunday=5;
              break;
               case "wed":
              nextSunday=4;
              break; 
               case "thur":
              nextSunday=3;
              break;
               case "fri":
              nextSunday=2;
              break;
               case "sat":
              nextSunday=1;
              break;
              default:
              nextSunday=0;
            }
            if(nextSunday>n){
                System.out.print(0);
            }else{
        System.out.print((n-nextSunday)/7+1);
            }
    }
}
