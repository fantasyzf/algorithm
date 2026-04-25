public class test_2d_array_address {
    public static void main(String[] args) {
        // 一维数组
        int[] arr = new int[5];
        System.out.println(arr);
        // 二维数组
        test_arr();
    }

    public static void test_arr() {
        int[][] arr = { { 1, 2, 3 }, { 3, 4, 5 }, { 6, 7, 8 }, { 9, 9, 9 } };
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
    }
}
