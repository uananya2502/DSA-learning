package Tree;

import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left, right;
    
    Node(int data){
        this.data=data;
        left=right=null;
    }

}
public class Tree{
    
    static Node createTree(int[] arr, int i){
        if(i>=arr.length){
            return null;
        }
        Node root = new Node(arr[i]);

        root.left = createTree(arr, 2*i + 1);
        root.right = createTree(arr, 2*i + 2);

        return root;
    }
    static Node createTree(Integer[] arr) {
        if(arr.length==0 && arr[0]==null)
            return null;
        Node root = new Node(arr[0]);

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int i =1;

        while(!q.isEmpty() && i < arr.length){
            Node curr = q.remove();

            if(arr.length>i && arr[i]!=null){
                curr.left = new Node(arr[i]);
                q.add(curr.left);
            }
            i++;

            if(arr.length>i && arr[i]!=null){
                curr.right = new Node(arr[i]);
                q.add(curr.right);
            }
            i++;
        }
        return null;
    }
    // level Order
    static void levelOrder(Node root){
        if(root==null) return;
        Queue<Node> q = new LinkedList<>();
        q.add(root);


        while(!q.isEmpty()){
            Node curr = q.remove();

            System.out.print(curr.data + " ");

            if(curr.left!=null){
                q.add(curr.left);

            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }
    }
    public static int count(Node root){
        if(root == null) return 0;

        int l = count(root.left);
        int r = count(root.right);

        return 1 + l +r;

    }

    public static void preorder(Node root){
        if(root == null ) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root){
        if(root ==null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data + " ");
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root ==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data + " ");
    }

    public static boolean search(Node root, int key){
        if(root == null) return false;

        if(root.data == key) return true;
        return search(root.left, key) || search(root.right, key);
    }

    public static int maxi(Node root){
        if(root == null){
            return Integer.MIN_VALUE;
        }
        int left = maxi(root.left);
        int right = maxi(root.right);

        return Math.max(root.data, Math.max(left, right));
    }
    public static int mini(Node root){
        if(root == null){
            return Integer.MAX_VALUE;
        }
        int left = mini(root.left);
        int right = mini(root.right);

        return Math.min(root.data, Math.min(left, right));
    }

    public static void main(String[] args){

    }

}