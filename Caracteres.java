public class Caracteres {
    public static void main(String[] args) {
        int[] numeros = new int[256];

        for (int i = 0; i < 256; i++) {
            numeros[i] = i;
            System.out.println(numeros[i]);
        }

        System.out.println("Criado por Gabriel Giovanini");
    }
}
