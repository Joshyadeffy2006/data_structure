import pattern;
import java.util.Scanner;
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(j>=i){
            System.out.print(j+1+" ");
            }
        }
        System.out.print("\n");
    }
}