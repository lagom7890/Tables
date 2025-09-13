import java.util.Scanner;

public class dirichlet_matrix {

        public static void main(String[] args){

            Scanner ip = new Scanner(System.in);
            System.out.println("Please input the N: ");
            double N = ip.nextDouble();
            int curr = 1;
            System.out.println("Please input the index: ");
            int index = ip.nextInt();
            int curi = 1;
            while (curr <= N){

                while (curi <= index){

                    long result = (long) Math.pow(curr,curi);
                    System.out.printf("%-10d", result);
                    //对齐方式

                    if (curi == index){
                        System.out.println(" ");
                    }

                    curi = curi + 1;
                }
                curi = 1;
                curr = curr + 1;
            }

        }


}
