public class Main {
    public static void main(String[] args) {

    	String path1 = "./dados/iso-path4-a.txt";
    	String path2 = "./dados/iso-path4-b.txt";

        Graph tree1 = new Graph(new In(path1));
        Graph tree2 = new Graph(new In(path2));
        
        StdOut.println("Arvore 1:");
        StdOut.println(tree1);
        StdOut.println();

        StdOut.println("Arvore 2:");
        StdOut.println(tree2);
        StdOut.println();

        TreeIsomorphism analysis1 = new TreeIsomorphism(tree1);
        TreeIsomorphism analysis2 = new TreeIsomorphism(tree2);

        StdOut.println("------------ teste -------------------");
        StdOut.println(analysis1.getValidationMessage());
        StdOut.println(analysis2.getValidationMessage());
        StdOut.println(analysis1.getCanonicalEncoding());
        StdOut.println(analysis2.getCanonicalEncoding());
    }
}