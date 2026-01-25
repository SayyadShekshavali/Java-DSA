public class ValidMount {
    public static void main(String[] args) {
        int[] mountains={5,4,3,2,1};
        int maxidx=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<mountains.length;i++){
            if(max<Math.max(mountains[i],max)){
            max=Math.max(mountains[i],max);
            maxidx=mountains[i];
        }}
        if(maxidx==0||max==mountains.length)System.out.println("false");
        int left=maxidx-1;
        int right=maxidx+1;
        while(left!=0||right!=mountains.length){
            if(max<mountains[left]||max<mountains[right])System.out.println("false");
            left--;
            right++;
        }
        System.out.println("True");
    }
}
