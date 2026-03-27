public class Pattern6 {
    public static void main(String[] args) {
        int i=1;
        while(i<=4){
            int j=4;
            while (j>=i){
                System.out.print(" ");
                j--;

            }
            j=1;
            while(j<=2*i-1){
                System.out.print("X");
                j++;
            }
            System.out.println();
            i++;
        }

    }
}
