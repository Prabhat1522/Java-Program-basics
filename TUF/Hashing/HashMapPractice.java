import java.util.HashMap;

public class HashMapPractice {
    public static void main(String[] args) {
        HashMap<String,Integer> hashMap = new HashMap<>();
        hashMap.put("One", 1);
        hashMap.put("Two", 2);
        hashMap.put("#", 4);
        hashMap.put("One", 10);
        hashMap.put("one", 10);

        //System.out.println(hashMap.keySet());
        System.out.println(hashMap.get("One"));
        System.out.println(hashMap.getOrDefault("One", 30));

        // String keyset[]={"v","z"};
        // int i=0;
        // for(String k:keyset){
        //     hashMap.put(k, i);
        //     i++;
        // }

        // for(String key:hashMap.keySet()){
        //     System.out.println(hashMap.get(key));
        // }

        //System.out.println(hashMap.get("One"));
        //System.out.println(hashMap.get("#"));


    }
}
