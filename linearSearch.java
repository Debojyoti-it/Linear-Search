import java.util.Scanner;
public class array_linearSearch {
    public static void linear_search(int arr[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the element you want to search:");
        int v=sc.nextInt();
        for(int i=0;i<(arr.length);i++){
            if(arr[i]==v){
                System.out.println("The element is found at index:"+i);
            }
        }
        sc.close();
    } 

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        linear_search(arr);
        sc.close();
    }
}
