public class Main {
    public static void main (String[] args){
        Daftar pilihan = new Daftar();
        Tree tree = new Tree();

        pilihan.insert ("Drive Knight", 8400);
        pilihan.insert ("Child Emperor", 9200);
        pilihan.insert ("Flashy Flash", 7600);
        pilihan.insert ("Metal Bat", 7200);
        pilihan.insert ("Superalloy Darkshine", 8000);
        pilihan.insert ("Silver Fang", 9600);
        pilihan.insert ("King", 8800);
        pilihan.insert ("Tanktop Master", 7000);
        pilihan.insert ("Genos", 7400);
        pilihan.insert ("Watchdog Man", 7800);
        pilihan.insert ("Pig God", 8200);
        pilihan.insert ("Zombieman", 8600);
        pilihan.insert ("Metal Knight", 9000);
        pilihan.insert ("Atomic Samurai", 9400);
        pilihan.insert ("Tatsumaki", 9800);
        pilihan.insert ("Blast", 10000);
        pilihan.insert ("Puri-Puri Prisoner", 6800);


        tree.root = pilihan.root;
        pilihan.banner();
        tree.postOrder(tree.root);

        Node cari = pilihan.search(8200);
        pilihan.banner();
        if (cari != null) {
            System.out.println("Hero dengan power '" + cari.power + "' ditemukan!!!");
        } else {
            System.out.println("Hero dengan power '8200' tidak ditemukan :(");
        }

        cari = pilihan.search(5000);
        pilihan.banner();
        if (cari != null) {
            System.out.println("Hero dengan power " + cari.power + " ditemukan!!!");
        } else {
            System.out.println("Hero dengan power '5000' tidak ditemukan :(");
        }
        
        pilihan.banner();
        pilihan.delete(8800); 
        pilihan.delete(9600); 
        pilihan.delete(7400); 

        tree.root = pilihan.root;
        pilihan.banner();
        tree.bfs(tree.root);
    }
    
}
