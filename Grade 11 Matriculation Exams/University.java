



public class University {
    
    Student[] arr;

    public University(Student[] arr)
    {
        this.arr = arr;
    }


    public boolean common(Student student)
    {
        /*נעבור על כל הסטודנטים אחד אחד */
        for(int i = 0; i < arr.length; ++i)
        {
            /*אם למישהו יש את אותם קורסים בדיוק נחזיר אמת */
            if (this.arr[i].sameCourses(student ))
            {
                return true;
            }

        }
        /*אם יצאנו מהמערך נחזיר שקר */
        return false;
    }
}
