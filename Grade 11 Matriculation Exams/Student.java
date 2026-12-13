public class Student {
   private String name;
   private int id;
   private int[] courseIDs;

   public Student(String name, int id, int[] courseIDs)
   {
        this.name = name;
        this.id = id;
        this.courseIDs = courseIDs;
   }

   public String getName()
   {
        return this.name;
   }

   public int getId()
   {
    return this.id;
   }

   public int[] getCourseIds()
   {
    return this.courseIDs;
   }


   public int mutual(Student other)
   {
    int count = 0;
    
    /*נעשה לולאה על כל המערך של הקורסים של הסטודנט שלנו */
    for(int i = 0; i < this.courseIDs.length; ++i)
    {
        /*לולאה שרצה על המערך של הסטודנט האחר עד שמוצאת אם יש את אותו הקורס */
        for (int j = 0; j < other.getCourseIds().length; ++j)
            {
            /*על כל איבר נבדוק האם קיים במערך של הסטודנט האחר */
            if (this.courseIDs[i] == other.getCourseIds()[j])
            {
                /*אם מוצאת נגדיל את ה COUNT */
                count++;
            }

        }

    }
    
    return count;
   }


   public boolean sameCourses(Student other)
   {
        return this.courseIDs.length == other.courseIDs.length && this.courseIDs.length == mutual(other);
   }




}
