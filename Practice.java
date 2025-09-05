public class Practice {
    /*
    public static void checkLowerCase(String str){
        int count =0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isLowerCase(ch) &&(ch=='a')||(ch=='e')||(ch=='i')||(ch=='o')||(ch=='u')){
                count++;
            }
        }
        System.out.println("The number of lowercase vowels is : " + count);
    }
    public static void main(String args[]){
        String str="Hello , im priya ranganath";
        checkLowerCase(str);
    }

     */
/*
    public static void main(String args[]){
        String str="Priya";
        String str1="Hello";
        String str2="Priya";
        System.out.println(str.equals(str1) + " " + str.equals(str2));
    }

 */


    public static void main(String args[]){
        String str="ApnaCollege".replace("1"," ");
        System.out.println(str);
    }
}
