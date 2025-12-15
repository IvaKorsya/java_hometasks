import java.util.Arrays;

public class ArraysEx {
    public static void main(String[] args) {
        // Практика #1
        int a1[] = {1,2,3,4,5};
        int a2[] = {6,7,8,9,10};
        a1 = a2;
        a2[0] = 76;
        System.out.println("a1[0] = " + a1[0]); // 76 (обе ссылки указывают на один массив)
        
        // Практика #2
        
        // 1. toString()
        int[] arr = {5, 3, 8, 1, 9};
        System.out.println("toString: " + Arrays.toString(arr));
        
        // 2. binarySearch() - для отсорт масссива
        Arrays.sort(arr);
        int index = Arrays.binarySearch(arr, 8);
        System.out.println("binarySearch(8): index = " + index);
        
        // 3. equals()
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {1, 2, 4};
        System.out.println("equals(arr1, arr2): " + Arrays.equals(arr1, arr2));
        System.out.println("equals(arr1, arr3): " + Arrays.equals(arr1, arr3));
        
        // 4. compare()
        System.out.println("compare(arr1, arr2): " + Arrays.compare(arr1, arr2));
        System.out.println("compare(arr1, arr3): " + Arrays.compare(arr1, arr3));
        
        // 5. sort()
        int[] unsorted = {5, 2, 9, 1, 7};
        System.out.println("До sort: " + Arrays.toString(unsorted));
        Arrays.sort(unsorted);
        System.out.println("После sort: " + Arrays.toString(unsorted));
    }
}
