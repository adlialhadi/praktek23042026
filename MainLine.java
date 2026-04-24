/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package praktek23042026;

/**
 *
 * @author adli al hadi
 */
public class MainLine {
    public static void main(String[]args){
    Point Mut = new Point(1,2);
    System.out.println(Mut);
     
    Line dummyLine = new Line(1, 2, 3, 4);
    System.out.println(dummyLine);
    dummyLine.setBeginXY(3,9);
    dummyLine.setEndXY(4,8);
     
    System.out.println("Line is: " + dummyLine);
    System.out.println("Begin Point: " + dummyLine.getBegin());
    System.out.println("End Point: " + dummyLine.getEnd());
    System.out.println("Begin X: " + dummyLine.getBegin().getX());
    System.out.println("Begin Y: " + dummyLine.getBegin().getY());
    System.out.println("End X: " + dummyLine.getEnd().getX());
    System.out.println("End Y: " + dummyLine.getEnd().getY());
    System.out.println("Length: " + dummyLine.getLength());
     

    }
}
