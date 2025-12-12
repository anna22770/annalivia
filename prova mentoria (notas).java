public class Main {
    public static void main(String[] args) {
        // Notas de cada bimestre
        double nota1 = 10;
        double nota2 = 6;
        double nota3 = 3;
        double nota4 = 7;
        double nota5 = 8;
        double nota6 = 9;
        double nota7 = 10;
        double nota8 = 9;

        // Cálculo das médias dos bimestres
        double bimestre1 = (nota1 + nota2) / 2;
        double bimestre2 = (nota3 + nota4) / 2;
        double bimestre3 = (nota5 + nota6) / 2;
        double bimestre4 = (nota7 + nota8) / 2;

        System.out.println("A nota do primeiro bimestre é: " + bimestre1);
        System.out.println("A nota do segundo bimestre é: " + bimestre2);
        System.out.println("A nota do terceiro bimestre é: " + bimestre3);
        System.out.println("A nota do quarto bimestre é: " + bimestre4);

        // Cálculo das médias dos semestres
        double semestre1 = (bimestre1 + bimestre2) / 2;
        double semestre2 = (bimestre3 + bimestre4) / 2;

        System.out.println("A média do primeiro semestre é: " + semestre1);
        System.out.println("A média do segundo semestre é: " + semestre2);

        // Cálculo da média final
        double mediaFinal = (semestre1 + semestre2) / 2;
        System.out.println("A média final do ano é: " + mediaFinal);
    }
}