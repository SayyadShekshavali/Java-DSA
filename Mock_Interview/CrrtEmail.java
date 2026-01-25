import java.util.*;
public class CrrtEmail {
    public static void main(String[] args) {
        HashSet<String> set=new HashSet<>();
        String[] emails={"test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"};
    for(String email:emails){
        String[] parts=email.split("@");
        String local=parts[0];
        String domain=parts[1];
        if(local.contains("+")){
            local=local.substring(0,local.indexOf('+'));
        }
        local=local.replace(".","");
        set.add(local+"@"+domain);
    }
    System.out.print(set.size());
    }};
