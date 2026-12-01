
    public class Test2026q1 {
    
        
    

    public static void main(String[] args)
    {
        Order order1 = new Order(1, 1);
        Order order2 = new Order(2, 14);
        Order order3 = new Order(3, 15);
        Order order4 = new Order(1, 3);
        Order order5 = new Order(2, 10);
        Order order6 = new Order(3, 15);
        Order order7 = new Order(1, 1);
        Order order8 = new Order(2, 13);
        Order order9 = new Order(3, 15);
        Order order10 = new Order( 5, 40);
        
        Queue<Order> queue = new Queue<Order>();
        
        queue.insert(order1);
        queue.insert(order2);
        queue.insert(order3);
        queue.insert(order4);
        queue.insert(order5);
        queue.insert(order6);
        queue.insert(order7);
        queue.insert(order8);
        queue.insert(order9);
        queue.insert(order10);
        

        System.out.println(queue);

        // Queue<Order> unitedQueue = uniteOrders(queue);

        // System.out.println("united queue is: \n");
        // System.out.println(unitedQueue);
       
        Queue<Integer>preperd = preferredClients(queue);


        Queue<Integer> numsQ = new Queue<Integer>();
        for (int i = 0; i < 10; ++i)
        {
            numsQ.insert(i * 2);
        }


        System.out.println(preperd);
    }

    //bugrout 2026 question 1
    public static Queue<Order> uniteOrders(Queue<Order> q)
    {
        //נגדיר תור חדש להזמנות מאוחדות 
        Queue<Order> retOrder = new Queue<Order>();

        while (!q.isEmpty())
        {
            //ניקח את ההזמנה הראשונה מהתור המקורי ונשמור אותה לתוך משתנה
            Order o = q.remove();

            //נבדוק אם יש את אותו ID של ההזמנה הזו בתוך התור נעדכן את הכמות ונסיר מהתור.
            o = updatOrder(q, o);

            //נכניס את ההזמנה המעודכנת לתור החדש
            retOrder.insert(o);

            //נחזור שוב על הפעולה
        }

        return retOrder;
        


    }


    // פעולת עזר שמקבלת תור הזמנות והזמנה ומעדכנת את הכמות של ההזמנה עם מוצאת אותה בתור
    public static Order updatOrder(Queue<Order> q, Order o)
    {
        //נגדיר תור עזר
        Queue<Order> tmpQ = new Queue<Order>();

        //לולאה כל עוד התור המקורי לא ריק
        while (!q.isEmpty())
        {
            //אם הID של ההזמנה הראשונה בתור נמצאת אז נעדכן את ההזמנה שלנו ונמחק מהתור
            if (q.head().getId() == o.getId())
            {
                
                o.setCount(o.getCount() + q.head().getCount());
                
                q.remove();
            }
            // אחרת נעביר לתור עזר
            else{
                tmpQ.insert(q.remove());
            }
            
        }

        //נחזיר את התור לקדמותו ללא ההזמנה שכבר עברנו עליה
        while (!tmpQ.isEmpty()) {
            q.insert(tmpQ.remove());
        }
        
        //נחזיר את ההזמנה המעודכנת
        return o;
    }

public static Queue<Integer> preferredClients(Queue<Order> q)
{
    Queue<Order>tmp = new Queue<Order>();
    
    Queue<Integer>retQ = new Queue<Integer>();
    
    q = uniteOrders(q);

    //נעבור בלולאה על התור Q
    while(!q.isEmpty()) 
    {    
        //במידה והכמות מעל עשר ניקח את ה ID ונוסיף לתור של ה ID
        if (q.head().getCount() >= 10)
        {
            retQ.insert(q.head().getId());
     
            //נמחק את ההזמנה מהתור
            q.remove();

        }
        //אחרת נכניס את ה הזמנה ל TMP
        else{
            tmp.insert(q.remove());
        }
    }

    // לולאה כל עוד TMP לא ריק
    while (!tmp.isEmpty()){
     
        //נעביר מTMP את ה ID לתור החדש ונמחק את ההזמנה בכל פעם
        retQ.insert(tmp.head().getId());

        tmp.remove();
    }

    //נחזיר את התור החדש של ה ID
    return retQ;

}

}
