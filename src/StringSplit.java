public class StringSplit {
    public static void main(String[] args) {
        String s = "PRAMOD.KRISHNEGOWDA ,DODDAHALLI";
        String [] arr1 = s.split("[,.;]+");///
        char [] arr4 = s.toCharArray();
        char []arr5 = s.replaceAll("[,.; ]","").toCharArray();
        String s1 = "A B C D";
        //char[] arr2 = s1.split(" ");
        for (int i=0;i<arr5.length;i++){
            System.out.print(arr5[i]+" ");
        }
        System.out.println();

        float ff = 10.200f;
        System.out.println(String.format("%.10f",ff));
        System.out.printf("%.10f",ff);
        System.out.println();
    }
}
