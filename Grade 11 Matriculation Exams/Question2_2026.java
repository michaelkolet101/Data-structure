class Question2_2026
{
    
    public static void main(String[] args) {
        
        
        int[] arr = {34,56,67,78,123,45,23,12,45}; 

        int answer = longestIncrease(arr);

        System.out.println(answer);
    }



    public static int longestIncrease(int[]arr)
    {
        /*נמצא את הרצף הכי גודל */
        /*נגדיר משתנה זמני TMP שימצא את הרצפים שביניים */
        int tmp = 1;

        /*משתנה MAXLEN שיחזיק בכל פעם את הרצף הכי ארוך */
        int maxLen = 0;
        
        /*נעבור על המערך בלולאה */
        for(int i = 0; i < arr.length - 1; ++i)
        {
            /*נבדוק בכל איבר אם האיבר הבא גדול יותר */
            if(arr[i] < arr[i + 1])
                {
                    /*אם כן נגדיל את TMP */
                    ++tmp;
                    
                }
                /*אם לא אז נבדוק אם TMP יותר גדול מהרצף המקסימלי MAXLEN*/
                else if(tmp > maxLen)
                {
                    /*אם כן נעדכן את MAXLEN להיות שווה ל TMP ונאפס את TMP */
                    maxLen = tmp;
                    tmp = 1;
                }
                /*אחרת רק נאפס את TMP */
                else{
                    tmp = 1;
                }
            

        }
        

        /*נחזיר את MAXLEN */
        return maxLen;
    }




}




