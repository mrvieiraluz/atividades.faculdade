public class exercicio {
    public static void main(String[] args) {
       
        if (args.length == 0) {
            System.out.println("Por favor, passe um texto entre aspas como argumento.");
            return;
        }

        String texto = "";
        for (String s : args) {
            texto += s + " ";
        }
        texto = texto.trim();

        String[] palavras = texto.split("\\s+");
        int qtdPalavras = palavras.length;

        int qtdVogais = 0;
        int palavrasPares = 0;
        int palavrasImpares = 0;

        for (String palavra : palavras) {
            
            if (palavra.length() % 2 == 0) {
                palavrasPares++;
            } else {
                palavrasImpares++;
            }

            String pMinuscula = palavra.toLowerCase();
            for (int i = 0; i < pMinuscula.length(); i++) {
                char c = pMinuscula.charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    qtdVogais++;
                }
            }
        }

        System.out.println("--- Estatísticas do Texto ---");
        System.out.println("Total de palavras: " + qtdPalavras);
        System.out.println("Total de vogais: " + qtdVogais);
        System.out.println("Palavras com qtd de letras par: " + palavrasPares);
        System.out.println("Palavras com qtd de letras ímpar: " + palavrasImpares);
    }
}