public class AumentaFrase {
    public static void main(String[] args){
        String frase = null;
        String novaFrase = null;
    try{
        novaFrase = frase.toUpperCase();
    } catch (NullPointerException e){
        System.out.println(novaFrase);
        System.out.println(frase);
    }
}
}
