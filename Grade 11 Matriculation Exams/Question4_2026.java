public class Question4_2026 {
    public static void main(String[] args) {
        
    }


    public static int amount(SmartDivice[] devices)
    {
        int count = 0;
        int sum = 0;

        /*לולאה על המערך */
        for(int i = 0; i < devices.length; ++i)
        {
            /*נבדוק אם המכשיר גם פועל וגם נחשב עם אנרגיה גבוהה */
            if (devices[i].getIsActive() && devices[i].isHighEnergy() )
            {
                /*אם כן נקדם את COUNT */
                ++count;
                sum += devices[i].getWattage();
            }

        }
        
        System.out.println("the avereg is: " + sum / count);

        return count;
    }



    public static String[] getNamesDevices(SmartDivice[] devices)
    {
        
        int size = amount(devices);
        int idx = 0;
        String[] arr = new String[size];

        /*לולאה על כל המערך */
        for(int i = 0; i < devices.length; ++i)
            {
            /*אם המערך עונה על התנאים של צריכת חשמל גבוהה וגם פועל כרגע  */
            if (devices[i].getIsActive() && devices[i].isHighEnergy() )
            {
                /*נוסיף את השם שלו למערך */
                arr[idx] = devices[i].getDeviceName();
                ++idx;
            }

        }


        return  arr;
    }


}
