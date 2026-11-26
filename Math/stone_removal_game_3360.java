class Solution {
    public boolean canAliceWin(int n) {
        int temp = n;
        int remove = 10;
        int turn = 0;
        while (temp >= remove) {
            temp -= remove;
            remove--;
            turn++;
        }
        return turn % 2 == 1;
    }
}S