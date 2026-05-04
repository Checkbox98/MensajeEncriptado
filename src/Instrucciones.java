public class Instrucciones {

    char [][] tablero={
            {'%','&','/','(',')','=','?','¡'},
            {':',',','.','-','_','{','}',' '},
            {'<','>','[',']','*','+','/','|'},
            {'6','7','8','9','!','"','#','$'},
            {'Y','Z','0','1','2','3','4','5'},
            {'Q','R','S','T','U','V','W','X'},
            {'I','J','K','L','M','N','O','P'},
            {'A','B','C','D','E','F','G','H'},
    };

    public StringBuilder cifrarTexto(String texto){
        StringBuilder textoCifrado = new StringBuilder("");
        char [] cadena = new char[texto.length()];

        for(int i=0;i<texto.length();i++){
            cadena[i] = texto.toUpperCase().charAt(i);
        }
        for(int z = 0;z< cadena.length;z++){
            for(int i=0;i< tablero.length;i++){
                for(int j=0;j< tablero.length;j++){
                    if(tablero[i][j] == cadena[z]){
                        textoCifrado.append(procesoCifrado(i,j));
                    }
                }
            }
        }
        return textoCifrado;
    }

    public String procesoCifrado(int i,int j){
        String cifrado = "";
        String control = "";
        i++;
        j++;

        switch (i){
            case 1-> {
                control = "A" + j;
                cifrado = control;
            }
            case 2->{
                control = "B"+j;
                cifrado = control;
            }
            case 3->{
                control = "C"+j;
                cifrado = control;
            }
            case 4->{
                control = "D"+j;
                cifrado = control;
            }
            case 5->{
                control = "E"+j;
                cifrado = control;
            }
            case 6->{
                control = "F"+j;
                cifrado = control;
            }
            case 7->{
                control = "G"+j;
                cifrado = control;
            }
            case 8->{
                control = "H"+j;
                cifrado = control;
            }
            default -> System.out.println(" ");
        }
        return  cifrado;
    }

    public void mostrarTablero(){
        for(int i=0;i<tablero.length;i++){
            for(int j=0;j<tablero.length;j++){
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println();
        }
    }

}
