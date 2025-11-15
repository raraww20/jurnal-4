public class Tree {
    Node root;

    public Tree (){
        this.root = null;
    }

    public void preOrder(Node root){   
        preOrderTransversal(root);

    }

    public void preOrderTransversal (Node root){
        if (root != null){
            System.out.println ("HERO = " + root.hero);
            System.out.println ("POWER = " + root.power);
            System.out.println ("-----------------------------");
            preOrderTransversal(root.left);
            preOrderTransversal(root.right);
        }
    }

     public void inOrder(Node root){   
        inOrderTransversal(root);

    }

    void inOrderTransversal(Node root){
        if (root != null){
            inOrder(root.left);
            System.out.println ("HERO = " + root.hero);
            System.out.println ("POWER = " + root.power);
            System.out.println ("-----------------------------");
            inOrder(root.right);
        }
    }

     public void postOrder(Node root){   
        postOrderTransversal(root);

    }

    void postOrderTransversal(Node root){
        if (root != null){
            postOrder(root.left);
            postOrder(root.right);
            System.out.println ("HERO = " + root.hero);
            System.out.println ("POWER = " + root.power);
            System.out.println ("-----------------------------");
            
        }
    }

    void bfs(Node root){
        if (root == null) return;

        Queue queue = new Queue();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node curr = queue.dequeue();

            System.out.println("HERO = " + curr.hero);
            System.out.println("POWER = " + curr.power);
            System.out.println("-----------------------------");

            if (curr.left != null) queue.enqueue(curr.left);
            if (curr.right != null) queue.enqueue(curr.right);
        }
    }
}
