package org.example;

/*  A lista precisa guardar apenas o primeiro elemento  */
public class Lista {

    Node head ; //início da lista
    int tamanho = 0;


    void inserir (int valor){

        /* Inserir novo valor */
        Node novo= new Node(valor);     // recebe o valor head → [10 | →] → [20 | null]
                                        // cria um novo objeto. próximo=null não aponta pra ninguém


        if (head==null){
            head = novo;
            return;
        }


        /* Referência para o próximo nó
           Se a lista está vazia, o novo nó vira head
           Se já existe, percorre até o último e conecta lá */


        Node atual =  head;  //recebe a referência do valor de head = 10
                            // não cria um novo objeto, apenas uma referencia que serve como ponteiro

        while (atual.proximo != null){ // atual está em 10 e o próximo aponta para o 20
            atual =atual.proximo;     //  como não é null entra no loop e atualiza: o atual vai para o próximo
        }
        atual.proximo=novo; /* ele falha quando o [].proximo == null
                                 */

    /*Há duas verificações aqui, na linha atual =atual.proximo; há a verificação e a reverificação
    * sendo a única forma de andar pela lista  */

    }

    /*---------------------------------------------------------------------------------------------------------*/

    void mostrar(){

      Node atual = head; //apenas cria uma referência como anteriormente iniciando com 10

      while (atual!= null){ // o Node atual é null?
          tamanho++;
          System.out.println(atual.valor + ",");   //Se tiver valor, imprime esse valor

          atual=atual.proximo;
      }

        System.out.println("tamanho da lista: "+tamanho  );

    }

    /*-------------------------------------------------------------------------------------------------------------*/

     void atualizar(int antigoValor, int novoValor ){

         Node atual= head;

         while (atual != null){
             if (atual.valor == antigoValor){
                 atual.valor = novoValor;
                 return;
             }
             atual=atual.proximo;
         }
     }
    /*-------------------------------------------------------------------------------------------------------------*/
    
     void excluir(int excluirValor){

         if (head == null){
             System.out.println("A lista está vazia ");
             return;
         }

         // caso específico com o início
         if(head.valor == excluirValor){
             head= head.proximo;
             return;
         }

         // casos para o meio e fim 
         Node atual = head;

         while (atual.proximo != null){
             if (atual.proximo.valor == excluirValor){
                 atual.proximo= atual.proximo.proximo;
                 return ;
             }
         }
     }

}

