class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits; // No carry needed, return immediately
            }
            digits[i] = 0; // Digit was 9, becomes 0 and carry continues left
        }
        
        // If we reach here, every digit was 9 (e.g., [9, 9, 9])
        int[] res = new int[digits.length + 1];
        res[0] = 1;
        return res;
    }
}