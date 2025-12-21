

public class Trie {
    static class Node{
     Node[] children;
     boolean eow;
public Node(){
    children=new Node[26];
   for (int i = 0; i < 26; i++) {
    children[i]=null;   
   }
   eow=false;
}}
static Node root=new Node();
  public static void insert(String word){
    Node curr=root;
    for (int i = 0; i <word.length(); i++) {
        int idx=word.charAt(i)-'a';
        if(curr.children[idx]==null){
         curr.children[idx]=new Node();      
        }
        if(i==word.length()-1){
            curr.children[idx].eow=true;
        }
        curr=curr.children[idx];
    }
  }  
  public static boolean Search(String key){
    Node curr=root;
    for (int i = 0; i < key.length(); i++) {
    int idx=key.charAt(i)-'a';
        if(curr.children[idx]==null){
            return false;
        }   
        if(i==key.length()-1&&curr.children[idx].eow==false){
            return false;
        }
       curr=curr.children[idx];
    }
    return true;
  }

  public static boolean  WordBreak(String key){
     if (key.length()==0) return true;
    for(int i=1;i<=key.length();i++){
        String firstString=key.substring(0,i);
        String secondString=key.substring(i);
        if(Search(firstString)&&WordBreak(secondString)){
            return true;
        }
    return false;
  }
  public static boolean startWith(String prefix){
    for(int i=0;i<prefix.length();i++){
        int idx=prefix.charAt(i)-'a';
        if(root.children[idx]==null){
            return false;
        }
        root=root.children[idx];
    }
    return true;
  }
  public static int countNode(Node root){
    if(root==null)return 0;
 
    int count=0;
    for (int i = 0; i < 26; i++) {
        if(root.children[i]!=null){
            count+=countNode(root.children[i]);
        }
    }
    return count+1;
  }
public static void main(String[] args) {
    String words[]={"words","a","there","their","any"};
    String key="words";
    String prefix="a";
    String suffix="apple";
//     for(int i = 0; i <words.length; i++) {
//         insert(words[i]);
// }
for (int i = 0; i < suffix.length(); i++) {
 String suffix1=suffix.substring(i);
System.out.println(suffix1); 
insert(suffix1); 
}

// System.out.println(Search("a"));
// System.out.println(Search("an"));
// System.out.println(WordBreak(key));
// System.out.println(startWith(prefix));
System.out.println(countNode(root));
}
}