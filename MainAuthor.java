/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package praktek23042026;

/**
 *
 * @author adli al hadi
 */
public class MainAuthor {
    public static void main(String[]args){
        Author Mut = new Author ("Peter Lee", "peter@nowhere.com", 'm');
        System.out.println(Mut);
        
        Mut.setEmail("peter@nowhere.com");
        System.out.println(Mut);
        System.out.println("Name:"+Mut.getNama());
        System.out.println("gender:"+Mut.getGender());
        System.out.println("Gmail:"+Mut.getEmail());
        
    }
}
