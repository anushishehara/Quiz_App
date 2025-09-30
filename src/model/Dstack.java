package model;

public class Dstack
{
    private Node top;

    private static class Node
    {
        Question data;
        Node next;

        public Node(Question data)
        {
            this.data = data;
            this.next = null;
        }
    }
    public Dstack()
    {
        top = null;
    }

    public boolean isEmpty()
    {
        return top == null;
    }

    public void push(Question q)
    {
        Node newNode = new Node(q);
        newNode.next = top;
        top = newNode;
    }

    public Question pop()
    {
        if (isEmpty())
        {
            return null;
        }
        Question q = top.data;
        top = top.next;
        return q;
    }
    public Question peek()
    {
        if (isEmpty())
        {
            return null;
        }
        return top.data;
    }

    public int getSize()
    {
        int count = 0;
        Node temp = top;
        while (temp != null)
        {
            count++;
            temp = temp.next;
        }
        return count;
    }
}
