public class hi {
    public static int move(int cr,int cc,int r, int c){
        if (cr==r && cc==c)return 1;
        else if (cc>c || cr>r) return 0;
        return move(cr+1, cc, r, c)+move(cr, cc+1, r, c);
    }
    
    public static void main(String[] args) {
        int m = 5, n =5;
        System.out.println(move(0,0,m-1,n-1));
    }
}
// 0 1 1 2 3 5 8 13 
        // public static boolean ishack(int target, int n){
        //     if (n == target) return true;
        //     else if (n>target) return false;
        //     else{
        //         if (ishack(target, n*10)) return true;
        //         if (ishack(target, n*20)) return true;
        //     }return false;
        // }
// int n = 3000;
// int ac = 1;
// System.out.println(ishack(n,ac)?"Yes":"No");