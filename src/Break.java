public class Break {
    public static void main(String[] args) {

        for (int i=1;i<10;i++){
            System.out.println("i-->"+i);
            for (int j=i;j<10;j++){
                System.out.println("j-->"+j);
                if(i==j){
                    System.out.println(i+" "+j);
                    continue;
                }
                //System.out.println("");
            }
        }
    }
}
