

class BIvsAVL {
    static class Node {
        int val;
        Node left, right;
        int h; 
        Node(int v){ val = v; h = 1; }
    }

    static class BI {
        Node root;
        void add(int v){ root = addRec(root, v); }
        Node addRec(Node n, int v){
            if(n==null) return new Node(v);
            if(v < n.val) n.left = addRec(n.left, v);
            else if(v > n.val) n.right = addRec(n.right, v);
            return n;
        }
        void pre(Node n){ if(n==null) return; System.out.print(n.val+" "); pre(n.left); pre(n.right); }
        void in(Node n){ if(n==null) return; in(n.left); System.out.print(n.val+" "); in(n.right); }
        void post(Node n){ if(n==null) return; post(n.left); post(n.right); System.out.print(n.val+" "); }
        void show(){
            System.out.print("BI pre:   "); pre(root); System.out.println();
            System.out.print("BI in:    "); in(root); System.out.println();
            System.out.print("BI post:  "); post(root); System.out.println();
            printSideways(root, 0);
        }
        void printSideways(Node n, int sp){
            if(n==null) return;
            printSideways(n.right, sp+4);
            for(int i=0;i<sp;i++) System.out.print(' ');
            System.out.println(n.val);
            printSideways(n.left, sp+4);
        }
    }

    static class AVL {
        Node root;
        int h(Node n){ return n==null?0:n.h; }
        int bf(Node n){ return n==null?0:h(n.left)-h(n.right); }
        Node rotR(Node y){
            Node x = y.left;
            Node t = x.right;
            x.right = y; y.left = t;
            y.h = Math.max(h(y.left), h(y.right))+1;
            x.h = Math.max(h(x.left), h(x.right))+1;
            return x;
        }
        Node rotL(Node x){
            Node y = x.right;
            Node t = y.left;
            y.left = x; x.right = t;
            x.h = Math.max(h(x.left), h(x.right))+1;
            y.h = Math.max(h(y.left), h(y.right))+1;
            return y;
        }
        void add(int v){ root = addRec(root, v); }
        Node addRec(Node n, int v){
            if(n==null) return new Node(v);
            if(v < n.val) n.left = addRec(n.left, v);
            else if(v > n.val) n.right = addRec(n.right, v);
            else return n; 

            n.h = Math.max(h(n.left), h(n.right))+1;
            int b = bf(n);
            if(b>1 && v < n.left.val) return rotR(n);
            if(b<-1 && v > n.right.val) return rotL(n);
            if(b>1 && v > n.left.val){ n.left = rotL(n.left); return rotR(n); }
            if(b<-1 && v < n.right.val){ n.right = rotR(n.right); return rotL(n); }
            return n;
        }
        void pre(Node n){ if(n==null) return; System.out.print(n.val+" "); pre(n.left); pre(n.right); }
        void in(Node n){ if(n==null) return; in(n.left); System.out.print(n.val+" "); in(n.right); }
        void post(Node n){ if(n==null) return; post(n.left); post(n.right); System.out.print(n.val+" "); }
        void show(){
            System.out.print("AVL pre:   "); pre(root); System.out.println();
            System.out.print("AVL in:    "); in(root); System.out.println();
            System.out.print("AVL post:  "); post(root); System.out.println();
            printSideways(root, 0);
        }
        void printSideways(Node n, int sp){
            if(n==null) return;
            printSideways(n.right, sp+4);
            for(int i=0;i<sp;i++) System.out.print(' ');
            System.out.println(n.val);
            printSideways(n.left, sp+4);
        }
    }

    public static void main(String[] args){
        int[] v = {1,2,3,10,4,5,9,7,8,6};
        BI b = new BI();
        AVL a = new AVL();
        for(int x: v){ b.add(x); a.add(x); }

        System.out.println("valores: ");
        for(int x: v)
         System.out.print(x+" "); System.out.println("");

        b.show();
        System.out.println();
        a.show();
    }

    @Override
    public String toString() {
        return "BIvsAVL []";
    }
}
