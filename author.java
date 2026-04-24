/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package praktek23042026;

/**
 *
 * @author adli al hadi
 */
public class author {
   private String nama;
    private String email;
    private final char gender;
    
    author(String nama, String email, char gender){
        this.nama = nama;
        this.email = email;
        this.gender = gender;
    }

    public String getNama(){
        return  nama;
    }
    public String getEmail(){
        return email;
    }
    public char getGender(){
        return gender;
    }
    public void setName(String nama){
        this.nama=nama;
    }
    public void setEmail(String email){
        this.email = email;
    }
   
    public String toString() {
    return nama + " (" + gender + ") at " + email;
}
}
