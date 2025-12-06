package Basics;

import java.util.Arrays;

/*
--------------------------------------
SORTING – LEETCODE REVISION
--------------------------------------
✔ Sorting = arranging elements in order (ascending or descending)
✔ Common algorithms:
    1) Bubble Sort       → O(n^2), stable
    2) Selection Sort    → O(n^2), unstable
    3) Insertion Sort    → O(n^2), stable
    4) Merge Sort        → O(n log n), stable
    5) Quick Sort        → O(n log n) avg, O(n^2) worst, unstable
    6) Heap Sort         → O(n log n), unstable
✔ Use built-in methods for interviews: Arrays.sort() → Dual-pivot quicksort for primitives

--------------------------------------
BUILDING & RUNNING OPTIONS:
--------------------------------------
1) Compile: javac Sort_12.java
2) Run:     java Basics.Sort_12
3) IDE:     Any IDE (IntelliJ, VSCode) auto-build & run
4) Jar:     jar cfe Sort_12.jar Basics.Sort_12 Sort_12.class
5) Command-line input: can use Scanner to read array inputs
--------------------------------------
*/

public class Sort_12 {

    // --------------------- 1) Bubble Sort ---------------------
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {  // Swap if out of order
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // --------------------- 2) Selection Sort ---------------------
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // --------------------- 3) Insertion Sort ---------------------
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // --------------------- 4) Merge Sort ---------------------
    public static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    // --------------------- 5) Quick Sort ---------------------
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];  // last element as pivot
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    // --------------------- MAIN METHOD ---------------------
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 3, 1};
        System.out.println("Original Array: " + Arrays.toString(arr));

        int[] arr1 = arr.clone();
        bubbleSort(arr1);
        System.out.println("Bubble Sort:    " + Arrays.toString(arr1));

        int[] arr2 = arr.clone();
        selectionSort(arr2);
        System.out.println("Selection Sort: " + Arrays.toString(arr2));

        int[] arr3 = arr.clone();
        insertionSort(arr3);
        System.out.println("Insertion Sort: " + Arrays.toString(arr3));

        int[] arr4 = arr.clone();
        mergeSort(arr4, 0, arr4.length - 1);
        System.out.println("Merge Sort:     " + Arrays.toString(arr4));

        int[] arr5 = arr.clone();
        quickSort(arr5, 0, arr5.length - 1);
        System.out.println("Quick Sort:     " + Arrays.toString(arr5));

        // --------------------- Built-in Java sort ---------------------
        int[] arr6 = arr.clone();
        Arrays.sort(arr6);  // Dual-pivot quicksort for primitives
        System.out.println("Arrays.sort():  " + Arrays.toString(arr6));
    }
}
