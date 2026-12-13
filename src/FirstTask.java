public class BinarySearcher {

    private final int[] arr;

    public BinarySearcher(int[] data) {
        this.arr = new int[data.length];
        System.arraycopy(data, 0, arr, 0, data.length);
    }

    public int lastIndexAtMost(int x) {
        int lo = 0, hi = arr.length - 1, ans = -1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] <= x) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans == -1 ? -1 : ans + 1;
    }
}
