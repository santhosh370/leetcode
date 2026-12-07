
class Solution {
    public boolean isPalindrome(String s1) {

        int left = 0;
        int right = s1.length() - 1;

        while(left < right) {

            if(!Character.isLetterOrDigit(s1.charAt(left))) {
                left++;
                continue;
            }

            if(!Character.isLetterOrDigit(s1.charAt(right))) {
                right--;
                continue;
            }

            if(Character.toLowerCase(s1.charAt(left)) !=
               Character.toLowerCase(s1.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
