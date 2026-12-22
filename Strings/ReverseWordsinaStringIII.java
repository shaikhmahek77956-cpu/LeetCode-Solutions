class Solution 
{
    public String reverseWords(String s) 
    {
        int start = 0;
        String result = "";
        for (int end = 0; end <= s.length(); end++) 
        {
            if (end == s.length() || s.charAt(end) == ' ') 
            {
                for (int i = end - 1; i >= start; i--) 
                {
                    result = result + s.charAt(i);
                }
                if (end < s.length()) 
                {
                    result = result + ' ';

                }
                start = end + 1;
            }

        }
        return result;
        
    }
}
