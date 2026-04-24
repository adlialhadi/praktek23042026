/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package praktek23042026;

/**
 *
 * @author adli al hadi
 */
public class MainPoint {
    public static void main(String[]args){
       Point Mut = new Point(1,2);
       System.out.println(Mut);
       
        Mut.setX(6);
        Mut.setY(2);
        System.out.println(Mut);
        System.out.println("X  : "+Mut.getX());
        System.out.println("Y  : "+Mut.getY());
        int[] xy = Mut.getXY();
        System.out.println("XY :(" + xy[0] + "," + xy[1] + ")"); 
        
        
       
   } 
}
