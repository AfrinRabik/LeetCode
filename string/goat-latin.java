class Solution 
{
    public String toGoatLatin(String sentence) 
    {
         String[] words = sentence.split(" ");
        String vowels = "aeiouAEIOU";
        StringBuilder result = new StringBuilder();
        StringBuilder suffix = new StringBuilder("a");

        for (String word : words) {
            if (vowels.indexOf(word.charAt(0)) != -1) {
                result.append(word);
            } else {
                result.append(word.substring(1)).append(word.charAt(0));
            }

            result.append("ma").append(suffix).append(" ");
            suffix.append("a");
        }

        return result.toString().trim();
    }
}