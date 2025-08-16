class AdjacenyMatrix{
    int arr[][];
    int n;
    AdjacenyMatrix(int n){
        this.arr=new int[n][n];
        this.n=n;
    }

   void intializeArray(){
        for(int i=0;i<=n-1;i++){
            for(int j=0;j<=n-1;j++){
                arr[i][j]=0;
            }
        }
    }
    void addEdges(int v1,int v2){
        arr[v1][v2]=1;
        arr[v2][v1]=1;
    }
    void display(){
        for(int i=0;i<=n-1;i++){
            for(int j=0;j<=n-1;j++){
                System.out.print(arr[i][j]+" ");
            }System.out.println();
        }
    }
}
public class AdjacenyMatrixrepOfGraph {
    public static void main(String[] args) {
        AdjacenyMatrix obj=new AdjacenyMatrix(4);
        obj.intializeArray();
        obj.addEdges(0, 1);
        obj.addEdges(2, 1);
        obj.addEdges(1, 3);
        obj.addEdges(3, 0);
        System.out.println("Adjacency Matrix Is: ");
        obj.display();
    }
}
