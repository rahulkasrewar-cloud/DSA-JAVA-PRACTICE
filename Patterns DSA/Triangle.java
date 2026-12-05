public class Triangle {
    public static void main(String[] args) {
        triangle2(4,0);
    }
     static void triangle2(int row, int column){
        if(row == 0){
            return;
        }
        if( column < row){
            System.out.print("* ");
            triangle(row, column + 1);
        } else {
            triangle(row - 1, 0);
            System.out.println();
        }
    }
    static void triangle(int row, int column){
        if( row == 0){
            return ;
        }
        if( column < row ){
            System.out.print("* ");
            triangle(row, column + 1);
        } else {
            System.out.println();
            triangle(row - 1, 0);
        }
    }
}
