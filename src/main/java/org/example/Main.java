package org.example;

public class Main {

    public static int squareNumbersSum(int n) {
        int sum=0;
        for (int i =0; i<=n;i++) {
            sum+=i*i;
            System.out.print("Loop iteration " +i+ ": "+sum+"\t");
        }
        System.out.println();
        return sum;

    }
    public static int squareNumbersSumRecursive(int n) {
        if(n==1) {
            System.out.println("Recursive calculation :"+ n);
            return 1;
        }
        System.out.println("Recursive alculation step:"+n);
        return squareNumbersSumRecursive(n-1)+n*n;
    }
    public static void main(String[] args) {
        //loops - classic decision
        int res=squareNumbersSum(4);
        System.out.println("Result using loops = "+ res);
        //recursive
        System.out.println("Result using recursion = "+squareNumbersSumRecursive(4) );
    }

}