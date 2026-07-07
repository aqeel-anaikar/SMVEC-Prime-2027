import java.util.Scanner;

public class hi {
    public static boolean isprime(int n){
        for (int i = 2; i*i <=n; i++) {
            if (n%i==0)return false;
        }return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int k = 0; k < n; k++) {
            int z  = sc.nextInt();  
            int i =z, j = z;
            
            while (true) {
                if (isprime(--i)) {
                    System.out.println(i);break;
                }else if (isprime(++j)) {
                    System.out.println(j);break;
                }
            }
        }
    }
}







// public static boolean isUnique(int n){
//     int[] arr = new int[10];
//     while (n!=0) {
//         arr[n%10]++;
//         n/=10;
//     }for (int i : arr) {
//         if (i>1) return false;
//     }return true;
// }
// int count= 0;
// for (int i = 109; i <= 123; i++) {
//     if (isUnique(i)) count++;
// }System.out.println(count);

// Scanner sc= new Scanner(System.in);
// int n=sc.nextInt();
// int zeroes=0;
// int[] arr= new int[n];
// for(int i=0;i<n;i++){
//     arr[i]= sc.nextInt();
//     if(arr[i]==0){
//         zeroes++;
//     }
// }
// for(int i=0;i<zeroes;i++){
//     arr[i]=0;
// }
// for(int i=zeroes;i<n;i++){
//     arr[i]=1;
// }
// for(int i:arr){
//     System.out.print(i+" ");
// }

// Scanner sc  = new Scanner(System.in);
// int n = sc.nextInt();
// boolean flag = true;
// for(int i=2;i*i<=n;i++){
//     if (n%i == 0){
//         System.out.println("Not a prime");
//         flag =false;break;
//     }
// }if (flag)
//     System.out.println("Prime");

// int[] arr = {10,2,3,15,30,25};
// int min = arr[0],max =arr[0];
// for (int i : arr) {
//     if (i>max) max = i;
//     if (i<min) min = i;
// }System.out.println("Min = "+min+"Max = "+max);



// int n = 135;
// int sum = 0;
// while (n!=0) {
//     sum+=n%10;
//     n/=10;
// }System.out.println(sum);