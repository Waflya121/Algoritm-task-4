import java.util.*;

class SortedArray {
    int[] arr;
    int size;
    int capacity;

    SortedArray(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    int find(int x) {
        int left = 0, right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == x) return mid;
            if (arr[mid] < x) left = mid + 1;
            else right = mid - 1;
        }
        return left;
    }

    void add(int x) {
        int pos = find(x);
        if (pos < size && arr[pos] == x) return;

        for (int i = size; i > pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos] = x;
        size++;
    }

    boolean contains(int x) {
        int pos = find(x);
        return pos < size && arr[pos] == x;
    }

    void remove(int x) {
        int pos = find(x);
        if (!(pos < size && arr[pos] == x)) return;

        for (int i = pos; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    int countRange(int L, int R) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] >= L && arr[i] <= R) count++;
        }
        return count;
    }

    void print() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + (i == size - 1 ? "" : " "));
        }
        System.out.println();
    }
}

public class FirstTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        SortedArray sa = new SortedArray(n + q + 10);

        for (int i = 0; i < n; i++) {
            sa.add(sc.nextInt());
        }

        for (int i = 0; i < q; i++) {
            String cmd = sc.next();
            if (cmd.equals("ADD")) {
                sa.add(sc.nextInt());
            } else if (cmd.equals("CONTAINS")) {
                System.out.println(sa.contains(sc.nextInt()) ? "YES" : "NO");
            } else if (cmd.equals("REMOVE")) {
                sa.remove(sc.nextInt());
            } else if (cmd.equals("COUNT_RANGE")) {
                System.out.println(sa.countRange(sc.nextInt(), sc.nextInt()));
            } else if (cmd.equals("PRINT")) {
                sa.print();
            }
        }
    }
}
