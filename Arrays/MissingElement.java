
import java.util.*;
public class MissingElement {
    // User function Template for Java


    // Function to find two elements in array
    ArrayList<Integer> findTwoElement(int arr[]) {
        int hash[]=new int[arr.length+1];
        
        for(int i=0; i<arr.length; i++){
            hash[arr[i]]++;
        }
        int repeat=-1;
        int miss=-1;
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=1; i<hash.length; i++){
             if(hash[i]==0){
                miss=i;
            }else
            if(hash[i]==2){
                repeat=i;
            }else if(miss!=-1 && repeat!=-1){
                break;
            }
        }
        ans.add(repeat);
        ans.add(miss);
        return ans;
    }


}
