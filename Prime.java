public class Prime {
public static void main(String[] args){
    int n=30;
      int count=0;
    int[] primes=new int[n];
    int k=0;
    for(int i=2;i<n;i++){
        boolean isPrime = false;
        for(int j=2;j*j<=i;j++){
            if(i%j==0){
             isPrime=true;
             break;
            }
        }
        if(!isPrime){
            primes[k++]=i;
        } 
    }
    // for(int i=0;i<k;i++){
    //     System.out.print(primes[i]+" ");
    // }
    int target=1500;
    for(int i=0;i<k && target > 1;i++){
        while(target%primes[i]==0){
            System.out.print(primes[i]+" ");
            target=target/primes[i];
            
        }
    }

}    
}
