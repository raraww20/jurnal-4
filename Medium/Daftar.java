public class Daftar {
    Node root;

    public Daftar(){
        this.root = null;
    }

    Node insertA (Node root, String hero, int power){
        if (root == null){
            root = new Node (hero, power);
            return root;
        }else {
            if (power < root.power){
                root.left = insertA (root.left, hero, power);
                return root;
            }else {
                root.right = insertA (root.right, hero, power);
                return root;
            }
        }
    }

    void insert (String hero, int power){
        root = insertA (root, hero, power);
    }

    Node search(Node root, int power) {
        if (root == null || root.power == power) {
            return root;
        }

        if (power < root.power) {
            return search(root.left, power);
        } else {
            return search(root.right, power);
        }
    }

    Node search(int power) {
        return search(root, power);
    }

    Node minValue(Node root) {
        Node curr = root;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr;
    }

    Node deleteRec(Node root, int power) {
        if (root == null) return root;

        if (power < root.power) {
            root.left = deleteRec(root.left, power);
        } else if (power > root.power) {
            root.right = deleteRec(root.right, power);
        } else {
            // CASE 1: no child
            if (root.left == null && root.right == null) {
                return null;
            }
            // CASE 2: one child
            else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            Node temp = minValue(root.right);
            root.power = temp.power;
            root.hero = temp.hero;
            root.right = deleteRec(root.right, temp.power);
        }
        return root;
    }

    void delete(int power) {
        root = deleteRec(root, power);
        System.out.println("Berhasil menghapus Hero");
    }

    void banner (){
        System.out.println ("\n=============================");
        System.out.println ("=        HERO RANK S        =");
        System.out.println ("=============================");
    }

    
}
