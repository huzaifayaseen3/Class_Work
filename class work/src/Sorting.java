public class Sorting {
    // Bubble Sort
    static void bubbleSort(int[] arr) {
        for(int i=0; i<arr.length-1; i++)
            for(int j=0; j<arr.length-1-i; j++)
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
    }

    // Selection Sort
    static void selectionSort(int[] arr) {
        for(int i=0; i<arr.length-1; i++) {
            int minIdx = i;
            for(int j=i+1; j<arr.length; j++)
                if(arr[j] < arr[minIdx]) minIdx = j;
            int temp = arr[i]; arr[i] = arr[minIdx]; arr[minIdx] = temp;
        }
    }

    // Insertion Sort
    static void insertionSort(int[] arr) {
        for(int i=1; i<arr.length; i++) {
            int key = arr[i];
            int j = i-1;
            while(j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }

    static void print(int[] arr) {
        for(int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        bubbleSort(arr.clone());    // Don't modify original
        selectionSort(arr.clone());
        insertionSort(arr.clone());
    }
}
