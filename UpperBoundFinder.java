public class UpperBoundFinder {

    static int upperBound(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] > target) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    public static void main(String[] args) {
        System.out.println(upperBound(new int[]{1, 2, 4, 6, 6, 8}, 6)); 
        System.out.println(upperBound(new int[]{1, 2, 4, 6, 6, 8}, 7)); 
    }
}

