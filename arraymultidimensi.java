package byannalfr;

public class arraymultidimensi {
    public static void main(String[] args) {
        int matriksA[][] = {
            {7,4,6},
            {2,4,3}
        };
        int matriksB[][] = {
            {9,6,3},
            {1,1,9}
        };
        System.out.println("Matriks A");
        for (int i = 0; i < matriksA.length; i++) {
            for (int j = 0; j < matriksA[i].length; j++) {
                System.out.print(matriksA[i][j] + " ");
            }
            System.out.println();
        
        }
        System.out.println("Matriks B");
        for (int k = 0; k < matriksB.length; k++) {
            for (int j = 0; j < matriksB[k].length; j++) {
                System.out.print(matriksB[k][j] + " ");
            }
            System.out.println();
        }
}
}
        
