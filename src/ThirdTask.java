#include <iostream>
using namespace std;

class InsertionSorter {
private:
    int* arr;
    int n;
    long long comparisons;
    long long shifts;
    long long insertions;

public:
    InsertionSorter(int* data, int size) {
        n = size;
        arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = data[i];
        comparisons = 0;
        shifts = 0;
        insertions = 0;
    }

    ~InsertionSorter() {
        delete[] arr;
    }

    void sort() {
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            insertions++;

            while (j >= 0) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }

    void print() {
        for (int i = 0; i < n; i++) {
            if (i > 0) cout << ' ';
            cout << arr[i];
        }
        cout << '\n';
    }

    long long getComparisons() { return comparisons; }
    long long getShifts() { return shifts; }
    long long getInsertions() { return insertions; }
};

int main() {
    int n;
    cin >> n;

    int* data = new int[n];
    for (int i = 0; i < n; i++) cin >> data[i];

    InsertionSorter sorter(data, n);
    sorter.sort();

    sorter.print();
    cout << "Comparisons: " << sorter.getComparisons() << '\n';
    cout << "Shifts: " << sorter.getShifts() << '\n';
    cout << "Insertions: " << sorter.getInsertions() << '\n';

    delete[] data;
    return 0;
}
