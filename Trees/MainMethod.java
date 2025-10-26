
public class MainMethod {

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        int arr[] = {10, 15, 4, 5, 3};
        bst.populate(arr);
        bst.display();
        bst.postorder();
    }
}
