public class BinarySearch {
    // Iterative (your code)
    static int binarySearchIter(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        while(start <= end) {
            int mid = start + (end - start)/2;
            if(target == arr[mid]) return mid;
            else if(target < arr[mid]) end = mid - 1;
            else start = mid + 1;
        }
        return -1;
    }

    // Recursive
    static int binarySearchRec(int[] arr, int target, int start, int end) {
        if(start > end) return -1;
        int mid = start + (end - start)/2;
        if(target == arr[mid]) return mid;
        else if(target < arr[mid])
            return binarySearchRec(arr, target, start, mid-1);
        else
            return binarySearchRec(arr, target, mid+1, end);
    }
}
