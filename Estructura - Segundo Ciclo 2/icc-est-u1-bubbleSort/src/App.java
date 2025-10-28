public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros ={10, 0, -5, 15, 11, 12};
        SortBubble claseSortBubble = new SortBubble();
        claseSortBubble.printArray(numeros); // Imprime
        claseSortBubble.sortBubble(numeros); // Ordena
        System.out.println(" Ordenado: ");
        claseSortBubble.printArray(numeros); //Imprime 
    }
}
