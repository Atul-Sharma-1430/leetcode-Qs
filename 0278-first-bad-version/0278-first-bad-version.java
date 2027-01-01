/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int firstV = 1;
        int lastV = n;

        while (firstV <= lastV) {
            int currV = firstV + (lastV - firstV) / 2;

            if (isBadVersion(currV)) {
                lastV = currV - 1;
            } else {
                firstV = currV + 1;
            }
        }

        return firstV;
    }
}