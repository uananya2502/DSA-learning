package Tree;
class Node{
    int data ;
    Node left, right;
    Node(int data){
        this.data = data;
        right= left = null;
    }
}
public class BinarySearchTree {
    static Node insertB(Node root, int val){
        if(root == null) return new Node(val);
        if(val<root.data){
            root.left = insertB(root.left, val);
        }
        else if(val>root.data){
            root.right = insertB(root.right, val);
        }
        return root;
    }
    static Node insert(int[] arr){
        Node root = null;
        for(int val: arr){
            root = insertB(root, val);
        }
        return root;
    }
    static boolean search(Node root, int key){
        if(root == null) return false;

        if(root.data == key){
            return true;
        }
        if(root.data>key){
            return search(root.left, key);
        }
        return search(root.right, key);
    }
}
