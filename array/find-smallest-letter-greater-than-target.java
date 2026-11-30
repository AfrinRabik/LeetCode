class Solution 
{
    public char nextGreatestLetter(char[] letters, char target)
    {
        for(int i=0;i<letters.length;i++)
      {
        if(letters[i]>target)
        {
            target=letters[i];
            return target;
            
        }
        
        
      }
       return letters[0]; 
    }
}