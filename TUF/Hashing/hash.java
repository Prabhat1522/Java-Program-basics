import java.util.*;
public class hash
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        HashMap<Integer, Integer> hash = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int num = sc.nextInt();
            hash.put(num,hash.getOrDefault(num,0)+1);
        }

        // //precompute normal
        // int[] hash = new int[13];
        // for(int i=0;i<n;i++)
        // {
        //     hash[arr[i]] += 1;
        // }

        
        //using HashMap  printing the frequency map
        for(Map.Entry<Integer, Integer> entry : hash.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }

        int q = sc.nextInt();
        while(q-- > 0)
        {
            int number = sc.nextInt();
            // //fetch using normal
            // System.out.println(hash[number]);
            System.out.println(hash.getOrDefault(number,0));
        }
    }
}