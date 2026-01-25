    import java.util.*;
    public class Sum3 {
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            
            //input n
            int n=sc.nextInt();
            int[] nums=new int[n];
            for(int i=0;i<n;i++){
                nums[i]=sc.nextInt();    
            }
            HashSet<List<Integer>> sets=new HashSet<>();
            int k=0;
            Arrays.sort(nums);
           
            for(int i=0;i<n-2;i++){
               
            int l=i+1,r=n-1;    
                while(l<r){
                    int sum=nums[i]+nums[l]+nums[r];
                    if(sum==k){
                    sets.add(Arrays.asList(nums[i],nums[l],nums[r]));
                    
                    l++;
                    r--;
                     while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                    }else if(sum>k){
                        r--;
                    }else{
                        l++;
                    }
                }
            }
            for(List<Integer> num:sets){
                System.out.print(num);
            }
        }
    }
