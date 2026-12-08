public class Szyfr {
        public static String SzyrujKwadratem(String slowo) {

            int dlugosc = slowo.length();
            int n;

            if (dlugosc <= 4) {
                n = 2;
            } else if (dlugosc <= 9) {
                n = 3;
            } else {
                n = 4;
            }
            char[][] kwadrat = new char[n][n];

            int indeks = 0;
            if(slowo.length() == 1){
                return slowo;
            }
            if(slowo.equals("")){
                return "";
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (indeks < dlugosc) {
                        kwadrat[i][j] = slowo.charAt(indeks);
                        indeks++;
                    } else {
                        kwadrat[i][j] = '_';
                    }
                }
            }
            String wynik = "";

            for (int j = 0; j < n; j++) {
                for (int i = 0; i < n; i++) {
                    wynik += kwadrat[i][j];
                }
            }

            return wynik;
        }


    }











