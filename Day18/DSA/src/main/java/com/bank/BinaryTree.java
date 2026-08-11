package com.bank;

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
    void print(Node root){
        if(root==null)
            return;
        print(root.left);
        System.out.print(root.val+" ");
        print(root.right);
    }
    void search(Node root, int val){
        if(root==null)
            return;
        if(root.val==val){
            print(root);
            return;
        }
        search(root.left,val);
        search(root.right,val);
    }
}

public class BinaryTree {
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.print(root);
        root.search(root,3);
    }
}
