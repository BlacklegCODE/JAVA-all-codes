#include <iostream>
#include <queue>
using namespace std;

int main() {
    queue<int> q;
    int n, x;

    cout << "Enter number of processes: ";
    cin >> n;

    for (int i = 1; i <= n; i++) {
        cin >> x;
        q.push(x);
    }

    while (!q.empty()) {
        cout << "Process: " << q.front() << endl;
        q.pop();
    }

    return 0;
}
