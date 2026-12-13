#include <iostream>
#include <string>
using namespace std;

class SortedArray {
private:
    int* arr;
    int size;
    int capacity;

    int binarySearch(int x) {
        int left = 0, right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == x) return mid;
            if (arr[mid] < x) left = mid + 1;
            else right = mid - 1;
        }
        return left;
    }

public:
    SortedArray(int startCapacity) {
        capacity = startCapacity;
        if (capacity < 1) capacity = 1;
        arr = new int[capacity];
        size = 0;
    }

    ~SortedArray() {
        delete[] arr;
    }

    void ensureCapacity() {
        if (size < capacity) return;
        capacity *= 2;
        int* newArr = new int[capacity];
        for (int i = 0; i < size; i++) newArr[i] = arr[i];
        delete[] arr;
        arr = newArr;
    }

    void add(int x) {
        int pos = binarySearch(x);
        if (pos < size && arr[pos] == x) {
            return;
        }
        ensureCapacity();
        for (int i = size; i > pos; i--) {
            arr[i] = arr[i - 1];
        }
        arr[pos] = x;
        size++;
    }

    bool contains(int x) {
        int pos = binarySearch(x);
        return (pos < size && arr[pos] == x);
    }

    void remove(int x) {
        int pos = binarySearch(x);
        if (!(pos < size && arr[pos] == x)) {
            return;
        }
        for (int i = pos; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    int countRange(int L, int R) {
        int left = 0, right = size;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] < L) left = mid + 1;
            else right = mid;
        }
        int start = left;

        left = 0; right = size;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] <= R) left = mid + 1;
            else right = mid;
        }
        int finish = left;

        return finish - start;
    }

    void print() {
        for (int i = 0; i < size; i++) {
            if (i > 0) cout << ' ';
            cout << arr[i];
        }
        cout << '\n';
    }
};

int main() {
    int n, q;
    cin >> n >> q;

    SortedArray sa(n + q + 1);

    for (int i = 0; i < n; i++) {
        int x;
        cin >> x;
        sa.add(x);
    }

    for (int i = 0; i < q; i++) {
        string cmd;
        cin >> cmd;

        if (cmd == "ADD") {
            int x; cin >> x;
            sa.add(x);
        } else if (cmd == "CONTAINS") {
            int x; cin >> x;
            if (sa.contains(x)) cout << "YES\n";
            else cout << "NO\n";
        } else if (cmd == "REMOVE") {
            int x; cin >> x;
            sa.remove(x);
        } else if (cmd == "COUNT_RANGE") {
            int L, R; cin >> L >> R;
            cout << sa.countRange(L, R) << '\n';
        } else if (cmd == "PRINT") {
            sa.print();
        }
    }

    return 0;
}
