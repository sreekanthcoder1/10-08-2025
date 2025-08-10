import java.util.HashMap;

public class UsingAnagram {
    static void isAnagrram(String s1,String  s2) {
        String copyOf = s1.replace("\\s"," ");
        String copyof2 =s2.replace("\\s"," ");
        boolean status =true;

        if(copyOf.length() != copyof2.length()){
            status = false;
        }
        else {
            HashMap<Character, Integer> map = new HashMap<>();

            for (int i = 0; i < copyOf.length(); i++) {

                char character = copyOf.charAt(i);
                int charCount  = 0;

                if (map.containsKey(character)) {

                    charCount = map.get(character);
                }

                    map.put(character, --charCount);
                }
            for (int value : map.values()) {
                System.out.println(value);
            }
        }
            if(status){
                System.out.println("two Strings are anagram");
            }
            else {
                System.out.println("this are not anagram");
            }
        }


        public static void main (String[]args){
            isAnagrram("keep", "peek");
        }
    }

