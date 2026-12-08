package LogicBuilding;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ChemicalFactory {

    public static Map<Character, Integer> getFrequency(String str){
        Map<Character, Integer> map = new HashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        return map;
    }

    public static boolean isExplosive(String x, String y){
        if(y.length() != x.length() * 2){
            return false;
        }
        Map<Character, Integer> map1 = getFrequency(x);
        Map<Character, Integer> map2 = getFrequency(y);

        for(char ch : map1.keySet()){
            int expected = map1.get(ch) * 2;
            if(map2.getOrDefault(ch, 0) != expected){
                return false;
            }
        }
        return map1.keySet().containsAll(map2.keySet());
    }

    public static int countPairs(String[] chemicals){
        int count = 0;
        for(int i = 0; i < chemicals.length; i++){
            for(int j = i + 1; j < chemicals.length; j++){
                if(isExplosive(chemicals[i], chemicals[j]) || isExplosive(chemicals[j], chemicals[i])){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of chemicals:");
        int n = sc.nextInt();
        String[] chemicals = new String[n];
        System.out.println("Enter chemical names:");
        for(int i = 0; i < n; i++){
            chemicals[i] = sc.next();
        }
        int result = countPairs(chemicals);
        System.out.println("Number of explosive pairs: " + result);
        sc.close();
    }
}
