public class SortBubble {
    int[] numeros ={10, 0, -5, 15, 11, 12};
         // tipoVariable nombreVariable = valorVariable;
        //for x in range (len(numeros)):
        //print(numeros[x]);
        // for (seccion1: iterador, seccion2: comparador, seccion3: funcion)
        
        //CREO LA CLASE SortBubble
        // Crear la clase es igual que instanciar la clase

    // CONSTRUCTOR
    public SortBubble(){
        System.out.println("Se creo mi clase SortBubble :) ");
    }
    
    public void sortBubble (int [] numeros){
        int tamanio = numeros.length;
        int preguntaCondicion = 0;
        int numeroCambio = 0;
        // for() para la i
        // for() para la j
        // CONDICIONAL //
        for (int i = 0; i < tamanio; i++) {
            for (int j = i + 1 ; j < tamanio; j++) {
                preguntaCondicion ++;
                if(numeros[i] > numeros[j]){ // si se cumple hago el cambio
                    int temp = numeros[j];
                    numeros[j] = numeros[i];
                    numeros[i] = temp;
                    numeroCambio++;
                }
            }
        System.out.println("Preguntas = " + preguntaCondicion);
        System.out.println("Cambios = " + numeroCambio);
        }
        
    }
    public void printArray(int [] numeros){
        System.out.print("[ ");
        for (int  i = 0 ; i < numeros.length; i++ ){
            if(i == numeros.length - 1){
                System.out.print(numeros[i]);
            } else {
                System.out.print(numeros[i] + " , ");
            }
        }
        System.out.println(" ]");
    }
}
