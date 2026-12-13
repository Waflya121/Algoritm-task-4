#include <iostream>
using namespace std;

class BubbleSorter {
private:
    int* arr;
    int n;
    long long swaps;

public:
    BubbleSorter(int* data, int size) {
        n = size;
        arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = data[i];
        swaps = 0;
    }

    ~BubbleSorter() {
        delete[] arr;
    }

    void sort() {
        for (int i = 0; i < n - 1; i++) {
            bool swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    void print() {
        for (int i = 0; i < n; i++) {
            if (i > 0) cout << ' ';
            cout << arr[i];
        }
        cout << '\n';
    }

    long long getSwaps() { return swaps; }
};

int main() {
    int n;
    cin >> n;

    int* data = new int[n];
    for (int i = 0; i < n; i++) cin >> data[i];

    BubbleSorter sorter(data, n);
    sorter.sort();

    sorter.print();
    cout << "Swaps: " << sorter.getSwaps() << '\n';

    delete[] data;
    return 0;
}
