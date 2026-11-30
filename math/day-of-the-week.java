class Solution 
{
    public String dayOfTheWeek(int day, int month, int year)
    {
        String[] week={"Saturday","Sunday","Monday","Tuesday","Wednesday","Thursday","Friday"};
        if(month==1)
        {
            month=13;
            year=year-1;
        }
        if(month==2)
        {
            month=14;
            year=year-1;
        }
        
        int k=year%100;
        int J=year/100;
        int h=(day+((13*(month+1))/5)+k+(k/4)+(J/4)+5*J)%7;
        return week[h];
    }
}