package metodofor;

public class Main {
    public static void main(String[] args){

        forCrescente();
        System.out.println();
        forDecrescente();

    }

    public static void forCrescente(){
        for(int i = 0; i <= 100; i++){
            System.out.println(i);
        }
    }

    public static void forDecrescente(){
        for(int i=100; i>=0; i--){
            System.out.println(i);
        }
    }
}
