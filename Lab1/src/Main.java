public class Main {
    public static void main(String[] args) {
        //первый массив из нечетных чисел
        int[] w = new int[8];
        int itr = 0;
        for(short i=17; 3 <= i; i--){
            if(i%2==1){
                w[itr] = (int) i;
                itr = itr + 1;
            }
        }
        //второй массив из случайных чисел
        float[] x = new float[16];
        for(short i=0; i<16; i++){
            x[i] = (float) rand(-9.0, 9.0);
        }
        //третий массив для заполнения
        double [][] n = new double[8][16]; 

        //заполнение массива n
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 16; j++){
                int tp = (int) w[i];
                switch (tp){
                    case 13 -> n[i][j] = metod1(x[j]);
                    case 3,7,9,11 -> n[i][j] = metod2(x[j]);
                    default -> n[i][j] = metod3(x[j]); 
                }
            }
        }
    //вывод массива после обработки
    metod_exit(n);
    }
    //метод для рандомных чисел в диапазоне (-9.0, 8.0)
    public static double rand(double min, double max) {
        return ((Math.random() * (max - (min))) + min);
    }

    //Методы для заполнения массива по заданым значениям
    public static double metod1(float x1) {
        return Math.pow(Math.exp(x1/2.0), ((Math.sin(Math.log(Math.abs(x1))))/(2.0 - Math.atan(Math.sin(x1)))));
    }

    public static double metod2(float x2) {
        return Math.log(Math.pow(Math.sin(Math.sin(Math.log(Math.abs(x2)))),2.0));
    }

    public static double metod3(float x3) {
        return Math.pow((3.0/4.0) / (Math.atan((3.0/4.0) * Math.pow((x3-0.5)/(17.0),2.0))-1.0),3.0);
    }

    //метод для вывода массива с его обработкой
    public static void metod_exit(double[][] x4){
        for (byte i = 0; i < 8; i++){
            for (byte j=0; j < 16; j++){
                System.out.printf("%-10.5f | ", x4[i][j]);
            }
            System.out.println();
        }
    }
}