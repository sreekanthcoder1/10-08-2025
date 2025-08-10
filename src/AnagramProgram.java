import java.util.Arrays;

public class AnagramProgram {
    static void isAnagram(String s1,String s2){
        String copyof = s1.replace("\\s"," ");
        String copyof2 =s2.replace("\\s"," ");

        boolean status = false;

        if(copyof.length() != copyof2.length()){
            status =false;
        }
        else {
            char[] s1Array =  copyof.toLowerCase().toCharArray();
            char[] s1Array2 = copyof2.toLowerCase().toCharArray();
            Arrays.sort(s1Array);
            Arrays.sort(s1Array2);
            status =Arrays.equals(s1Array,s1Array2);
        }if(status){
            System.out.println(s1 +  "Strings are anagram: "+s2);
        }else {
            System.out.println("they are not the anagram");
        }

    }


public static void main(String[] args) {
        isAnagram("keEp", "peeK");
}


}
