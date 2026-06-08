package org.example;

public class arrays {
    /*
    Array is used to store multiple values
    of the same data type

    Each element is retrieved using index.
    Index always starts from '0'.
    Highest Index is ArrayLength-1.
     */

    int[] z= {1,2,3,4,5};

    public static void main(String[] args) {
        int z = 5;

        int[] y = new int[6];

        y[0] = 2;
        y[1] = 4;
        y[2] = 6;
        y[3] = 8;
        y[4] = 10;
        y[5] = 12;
        System.out.println(y);

        float[] b = {1.2f,9.5f,0.9f,7.2f};

        arrays arr = new arrays();

        System.out.println("=============");
        for(int i = 0;i<arr.z.length;i++){
            System.out.println(arr.z[i]);
        }
        System.out.println("=============");

        System.out.println(y[0]);
        System.out.println(y[1]);
        System.out.println(y[2]);
        System.out.println(y[3]);
        System.out.println(y[4]);

        int len=y.length;

        for(int x=0;x<y.length;x++){
            System.out.println(y[x]);
        }

      //  methods m = new methods();
     //   m.a();
    }
}
