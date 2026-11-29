package Random;
public class Exercise {
    public static void main(String[] args) {
        System.out.println(printResult());
    }
    
    public static String printResult(){
        // Write your logic here to return expected patter as string
        String finalS = "";
        for(int i = 1; i<=4; i++) {
            String s = "";
            // System.out.print(i + " ");
            for(int j=1; j <= i; j++) {
                s =s + "*";               
                
            }
            finalS = finalS + s +"\n";
            
            
        }
        return finalS;
        
    }
}