public class Question3_2026 {
    public static void main(String[] args) {
        
        // boolean answer =  isStep(1234);

        // System.out.println(answer);

        theStep(10000);

    }


    public static boolean isStep(int num)
    {
        /*רוצים לבדוק אם ספרת האחדות גדולה יותר מהספרה שמשמאל */
        /*לדוגמא 1234  */

        
        /*לולאה */
        while (num > 0)
             {
            
                /* N נגדיר משתנה ונכניס לו את ספרת האחדות */
                int n = num % 10;

                /*נוריד את ספרת האחדות בכלל מהמספר */
                num = num / 10;

                /* אם ספרת האחדות החדשה פלוס אחד שווה ל N*/
                if ((num % 10) + 1 != n )
                {
                    /*אם לא אז נחזיר שקר */
                    return false;
                }


         }
        
                /*נחזיר אמת */
                return true;
                
        }





        public static void theStep(int num)
        {
            /*לולאה מ 10 ועד NUM  */
            for(int i = 10; i <= num; ++i)
            {
                /*אם המספר מספר מדרגה  */
                if (isStep(i))
                {
                    /*נדפיס אותו */
                    System.out.println(i);
                }

            }
        }





}
