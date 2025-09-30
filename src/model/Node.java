package model;

public class Node
{
    Question data;
    Node next;

    public Node(Question data)
    {
        this.data = data;
        this.next = null;
    }
}
