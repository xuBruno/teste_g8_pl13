package pt.ul.fc;

import java.util.Locale;

/**
 * Executa a simulação e imprime, em cada passo, a posição e a velocidade da bola.
 */
public class Main {
    /** Duração de cada passo da simulação (s). */
    public static final double DT = 0.05;
    /** Número de passos a simular. */
    public static final int PASSOS = 80;

    /**
     * Cria a simulação com as condições iniciais do relatório de erro.
     */
    public static Simulacao criarSimulacao() {
        return new Simulacao(new Bola(4.5, 3.3, 2.9, -2.9));
    }

    public static void main(String[] args) {
        Simulacao simulacao = criarSimulacao();
        Bola bola = simulacao.getBola();

        System.out.println("Simulação: bola numa caixa, vista de cima (sem gravidade)");
        System.out.printf(Locale.ROOT, "Caixa: %.2f x %.2f m, raio da bola: %.2f m%n",
            Simulacao.LARGURA, Simulacao.ALTURA, Simulacao.RAIO);
        System.out.println();
        System.out.printf(Locale.ROOT, "%5s | %6s | %8s | %8s | %9s | %9s | %s%n",
            "passo", "t (s)", "x (m)", "y (m)", "vx (m/s)", "vy (m/s)", "colisões");

        int colisoes = 0;
        for (int passo = 0; passo <= PASSOS; passo++) {
            System.out.printf(Locale.ROOT, "%5d | %6.2f | %8.3f | %8.3f | %9.3f | %9.3f | %d%n",
                passo, passo * DT,
                bola.getX(), bola.getY(),
                bola.getVx(), bola.getVy(),
                colisoes);

            if (passo == PASSOS) break;   // não dar um passo "a mais"

            double vxAntes = bola.getVx();
            double vyAntes = bola.getVy();
            simulacao.passo(DT);
            if (bola.getVx() != vxAntes) colisoes++;   // refletiu em X
            if (bola.getVy() != vyAntes) colisoes++;   // refletiu em Y
        }
    }
}