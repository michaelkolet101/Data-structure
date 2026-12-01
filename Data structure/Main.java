import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
         
        Family f1 = new Family("kolet", 6); 
        
        
        Node<Family> FamilyList = new Node<Family>(f1);
        
        addLast(FamilyList, new Family("chen", 6));
        addLast(FamilyList, new Family("couhen", 5));
        addLast(FamilyList, new Family("dahn", 3));
        addLast(FamilyList, new Family("json", 4));
        addLast(FamilyList, new Family("danidin", 7));
        addLast(FamilyList, new Family("frog", 2));
        addLast(FamilyList, new Family("kan", 9));
        
        
        System.out.print(FamilyList);
        
        
        
       
         
    }
    
    
    public static Node<Integer> insertSorted(Node<Integer> head, int num)
    {
        Node<Integer> tmp = head;
        
         Node<Integer> newNode = new  Node<Integer>(num);
        
        if (tmp.getValue() > newNode.getValue())
        {
            newNode.setNext(tmp);
            head = newNode;
            return head;
        }
        
        while (tmp.getNext() != null)
        {
            if (tmp.getNext().getValue() >= num )
            {
                newNode.setNext( tmp.getNext() );
                tmp.setNext(newNode);
                return head;
            }
            
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
        
        
        
        
        return head;
    }
    
    
    public static boolean isSroted(Node<Integer> head)
    {
        Node<Integer> tmp = head;
        
        
        while (tmp.getNext() != null)
        {
            if (tmp.getValue() > tmp.getNext().getValue())
            {
                return false;
            }
            
            tmp = tmp.getNext();
        }
        
        return true;
    }
    
    /////////////////////////////////////////////////
    
    public static int countNodes(IntNode head)
    {
        IntNode tmp = head;
        int count = 0;
        
        while (tmp != null)
        {
            
            count = count + 1;
            tmp = tmp.getNext();
        }
        
        return count;
        
    }
    
    // /////////////////////////////////////////////////////
    
    public static void addLast(IntNode head, int num)
    {
        IntNode newNode = new IntNode(num);
        
        IntNode tmp = head;
        
        while (tmp.getNext() != null)
        {
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
    }
    
     public static void addLast(Node<Integer> head, int val)
    {
        Node<Integer> newNode = new Node<Integer>(val);
        
        Node<Integer> tmp = head;
        
        while (tmp.getNext() != null)
        {
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
    }
    
    public static void addLast(Node<Family> head, Family val)
    {
        Node<Family> newNode = new Node<Family>(val);
        
        Node<Family> tmp = head;
        
        while (tmp.getNext() != null)
        {
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
    }
    
    
    // //////////////////////////////////////////////////////////
    
    
    public static void deleteNode(IntNode head, int num)
    {
        IntNode tmp = head;
        
        
        
        while(tmp.getNext() != null)
        {
            if (tmp.getNext().getValue() == num)
            {
                tmp.setNext(   tmp.getNext().getNext()   );
                
            }
            
            tmp = tmp.getNext();
            
        }
        
    } 
    
    // ////////////////////////////////////////////////////////////////////
        
        public static void MultiplyingNodes(IntNode head, int num)
        {
            IntNode tmp = head;
            
            while(tmp != null)
            {
                tmp.setValue( tmp.getValue() * num );
                
                tmp = tmp.getNext();
            }
        }
        
    
    // /////////////////////////////////////////////////////////////////////
    
    public static boolean existInList(Node<Integer> head, int number)
    {
        Node<Integer> tmp = head;
            
            while(tmp != null)
            {
                if( tmp.getValue() == number )
                {
                    return true;
                }
                
                
                tmp = tmp.getNext();
            }
            
            return false;
            
            
    }
    
    // ///////////////////////////////////////////////////////////////////////
    
    
    public static  Node<Integer> deleteNode (Node<Integer> head, int numToDelete)
    {
        if (head == null)
        {
            return null;
        }
        
        if (head.getValue() == numToDelete)
        {
            return head.getNext();
        }
        
        Node<Integer> tmp = head;
        
        while(tmp.getNext() != null)
            {
                if( tmp.getNext().getValue() == numToDelete )
                {
                    tmp.setNext( tmp.getNext().getNext()  );
                    return head;
                }
                
                
                tmp = tmp.getNext();
            }
        
        
        return head;
    }
    
    // /////////////////////////////////////////////////
    
    public static Node<Integer> deleteAllInstances(Node<Integer> head, int num)
    {
        while ( existInList( head, num ) == true)
        {
           head = deleteNode(head, num);
        }
        
        return head;
    }

     // Answer to question 1
    public static Node<Integer> build()
    {
        Scanner myObj = new Scanner(System.in);
        
        Node<Integer> head = new Node<Integer>(myObj.nextInt());
        Node<Integer> last = head;
        
        for (int i = 0; i < 10; ++i)
        {
            Node<Integer> newNode = new Node<Integer>(myObj.nextInt());
            last.setNext(newNode);
            last = newNode;
            
        }
        myObj.close();
        return head;
        
        
    }
    
    
    // Answer to question 2
    public static Node<Integer> build(int from, int to, int len)
    {
        Random r = new Random();
        
        Node<Integer> head = new Node<Integer>(r.nextInt(to-from) + from);
        
        Node<Integer> last = head;
        
        for (int i = 1; i < len; ++i)
        {
            Node<Integer> newNode = new Node<Integer>(r.nextInt(to-from) + from);
            last.setNext(newNode);
            last = newNode;
            
        }
        
        return head;
        
        
    }
    
    
    // Answer to question 3
    
    public static Node<Integer> build(int arr[])
    {
        
        Node<Integer> head = new Node<Integer>(arr[0]);
        
        Node<Integer> last = head;
        
        for (int i = 1; i < arr.length; ++i)
        {
            Node<Integer> newNode = new Node<Integer>(arr[i]);
            last.setNext(newNode);
            last = newNode;
            
        }
        
        return head;
        
        
    }
    
    
    // Answer to question 4
    public static void show(Node<Integer> head)
    {
        System.out.println(head);
    }
    
    
    // Answer to question 5
    
    // in the main
    
    
    // Answer to question 6
    public static boolean exist(Node<Integer> head, int num)
    {
        Node<Integer> tmp = head;
        
        while (tmp != null)
        {
            if (tmp.getValue() == num)
            {
                return true;
            }
            
            tmp = tmp.getNext();
        }
        
        return false;
    }
    
    
    // Answer to question 7
    public static Node<Integer> getPosition(Node<Integer> head, int num)
    {
        Node<Integer> tmp = head;
        
        while (tmp != null)
        {
            if (tmp.getValue() == num)
            {
                return tmp;
            }
            
            tmp = tmp.getNext();
        }
        
        return null;
    }
    
    // Answer to question 8
    public static void getPosition(Node<Integer> head, int location, int newVal)
    {
        Node<Integer> tmp = head;
        int idx = 1;
        
        while (tmp != null)
        {
            if (idx == location)
            {
                tmp.setValue(newVal);
            }
            ++idx;
            
            tmp = tmp.getNext();
        }
        
    }
    
    
    // Answer to question 9
    public static Node<Integer> getMax(Node<Integer> head)
    {
         Node<Integer> tmp = head;
        int max = 0;
        Node<Integer> theMaxIs = null;
        
        while (tmp != null)
        {
            if (tmp.getValue() > max)
            {
                max = tmp.getValue();
                theMaxIs = tmp;
            }
            
            tmp = tmp.getNext();
        }
        
        return theMaxIs;
    }
    
    

    // Answer to question 10
    public static int listLength(Node<Integer> head)
    {
        Node<Integer> tmp = head;
        int len = 0;
        
        while (tmp != null)
        {
            ++len;
            
            tmp = tmp.getNext();
        }
        
        return len;
    }
    
    
    public static void swapInList(Node<Integer> head, int location)
    {
        Node<Integer> tmp = head;
        int idx = 1;
        
        while (tmp.getNext() != null)
        {
            if (idx == location )
            {
                int t = tmp.getNext().getValue();
                tmp.getNext().setValue(tmp.getValue());
                tmp.setValue(t);
            }
            ++idx;
            
            tmp = tmp.getNext();
        }
        
    }
    // Answer to question 11
    // Answer to question 12
    // Answer to question 13
    // Answer to question 14
    // Answer to question 15
    // Answer to question 16
    
    // Answer to question 17
    // Answer to question 18
    // Answer to question 19
    
      //////////// question 1///////////////////////
    
    public static int size(Queue<Integer> q)
    {
        int count = 0;
        
        Queue<Integer> q2 = new Queue<Integer>();
        
        while(q.isEmpty() == false)
        {
            q2.insert( q.remove() );
            ++count;
        }
        
        while(q2.isEmpty() == false)
        {
            q.insert( q2.remove() );
            
        }
        return count;
    }
    
    
    //////////// question 2 ///////////////////////
    public static int sumOfQ (Queue<Integer> q)
    {
        int sum = 0;
        
        Queue<Integer> tmp = new Queue<Integer>();
        
        while(q.isEmpty() == false)
        {
            sum += q.head();
            
            
            tmp.insert( q.remove() );
        }
        
        while(tmp.isEmpty() == false)
        {
            q.insert( tmp.remove() );
            
        }
        return sum;
    }
    
    
    //////////// question 3 ///////////////////////
    public static boolean exist (Queue<Integer> q , int num)
    {
        boolean ret = false;
        
        Queue<Integer> tmp = new Queue<Integer>();
        
        while(q.isEmpty() == false)
        {
            if ( num == q.head() )
            {
                ret = true;
            }
            
            tmp.insert( q.remove() );
        }
        
        while(tmp.isEmpty() == false)
        {
            q.insert( tmp.remove() );
            
        }
        return ret;
    }
    
    
    //////////// question 4 ///////////////////////
    public static Node<Integer> copySubQue(Queue<Integer> q , int k)
    {
        Queue<Integer> tmp = new Queue<Integer>();
        
        Node<Integer>List = null;
        
        while(q.isEmpty() == false && k > 0)
        {
            addLast( List, q.head() );
            
            --k;
            
            tmp.insert( q.remove() );
        }
        
        while(tmp.isEmpty() == false)
        {
            q.insert( tmp.remove() );
            
        }
        
        return List;
        
    }
    
    
    
    
    
    /////////////// addLast to Linker List help method ////////////////////
    
    
    
    //////// number of apperns in queue ///////////
    
    
    public static int countNumberInQ(Queue<Integer> q , int num)
    {
        Queue<Integer> tmp = new Queue<Integer>();
        
        int count = 0;
        
        while(!q.isEmpty())
        {
            if (q.head() == num)
            {
                ++count;
            }
            tmp.insert( q.remove() );
        }
        
        while(!tmp.isEmpty())
        {
            q.insert( tmp.remove() );
            
        }
        
        return count;
        
    }
    
    
    
    //////////// question 5 ///////////////////////
    
    public static Queue<Integer> difference(Queue<Integer> q)
    {
        Queue<Integer> q2 = new Queue<Integer>();
        Queue<Integer> tmp = new Queue<Integer>();
        
        int num = 0;
        
        while (size(q) > 1)
        {
            num = q.remove();
            
            q2.insert(num - q.head() );
            
            tmp.insert(num);
            
        }
        
        while(tmp.isEmpty() == false)
        {
            q.insert( tmp.remove() );
        }
        
        return q2;
        
        
    }



    //bugrout 2026 question 1
    public static Queue<Order> uniteOrders(Queue<Order> q)
    {
        Queue<Order> tmpQ = new Queue<Order>();
        Queue<Order> retQ = new Queue<Order>();

        while (!q.isEmpty())
        {
            while (!q.isEmpty())
            {
                retQ.insert(q.head());
                if (q.head().getId() ==retQ.head().getId())
                {
                    retQ.head().setCount(retQ.head().getCount() + q.head().getCount());
                    q.remove();
                }
                else
                {
                    tmpQ.insert(q.head());
                }
            }

            while (!tmpQ.isEmpty())
            {
                q.insert(tmpQ.remove());
            }
        }

        return retQ;
    }

}