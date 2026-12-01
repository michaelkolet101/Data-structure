public class Test2026q2
{
    public static void main(String[] args)
    {
        Node<Integer> numHead = new Node<Integer>(2);
        for (int i = 0; i < 7; ++i)
        {
            addLast(numHead, i);
        }


        System.out.println(numHead);

        Node<Character> charHead = new Node<Character>('+');

        addLast(charHead, '+');
        addLast(charHead, '+');
        addLast(charHead, '+');
        addLast(charHead, '+');
        addLast(charHead, '+');
        addLast(charHead, '+');
        

        System.out.println(charHead);

        System.out.println(eval(charHead, numHead, 4));

        
        
    }

    public static int eval(Node<Character> charHead, Node<Integer> numHead, int len)
    {
      int sum = numHead.getValue();
        numHead = numHead.getNext();

      while (len > 0 && numHead != null && charHead != null)
      {
        if (charHead.getValue() == '+')
        {
            sum += numHead.getValue();
        }
        else{
            sum -= numHead.getValue();
        }
        len--;
        numHead = numHead.getNext();
        charHead = charHead.getNext();
      }
      
      
        return sum;



    }


    public static boolean match(Node<Character> charHead, Node<Integer> numHead, int len ,int val)
    {
        
        while (numHead != null && charHead != null)
        {
            
            if (eval(charHead, numHead, len) == val)
            {
                return true;
            }

            numHead = numHead.getNext();
            charHead = charHead.getNext();
        }

        return false;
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

     public static void addLast(Node<Character> head, char val)
    {
        Node<Character> newNode = new Node<Character>(val);
        
        Node<Character> tmp = head;
        
        while (tmp.getNext() != null)
        {
            tmp = tmp.getNext();
        }
        
        tmp.setNext(newNode);
    }
}