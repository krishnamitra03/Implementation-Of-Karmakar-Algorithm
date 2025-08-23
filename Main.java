import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        int rows = 2;
        int cols = 2;

        JFrame frame = new JFrame("Matrix Calculator");
        frame.setLayout(null);

        JTextField[][] fielda = new JTextField[rows][cols];
        JLabel mata = new JLabel("Matrix: A");
        mata.setBounds(20, 20, 400, 20);
        int x = 20;
        for (int i = 0; i < rows; i++) {
            int y = 50;
            for (int j = 0; j < cols; j++) {
                fielda[i][j] = new JTextField(5);
                fielda[i][j].setBounds(x, y, 40, 20);
                frame.add(fielda[i][j]);
                y += 20;
            }
            x += 60;
        }

        JTextField[][] fieldxk = new JTextField[rows][cols];
        JLabel matxk = new JLabel("Matrix: Xk");
        matxk.setBounds(20, 100, 400, 20);
        int x1 = 20;
        for (int i = 0; i < rows; i++) {
            int y1 = 120;
            for (int j = 0; j < cols; j++) {
                fieldxk[i][j] = new JTextField(5);
                fieldxk[i][j].setBounds(x1, y1, 40, 20);
                frame.add(fieldxk[i][j]);
                y1 += 20;
            }
            x1 += 60;
        }

        JTextField[][] fieldc = new JTextField[rows][cols];
        JLabel matc = new JLabel("Matrix: C");
        matc.setBounds(20, 170, 400, 20);
        int x2 = 20;
        for (int i = 0; i < rows; i++) {
            int y2 = 190;
            for (int j = 0; j < cols; j++) {
                fieldc[i][j] = new JTextField(5);
                fieldc[i][j].setBounds(x2, y2, 40, 20);
                frame.add(fieldc[i][j]);
                y2 += 20;
            }
            x2 += 60;
        }

        JTextArea outputArea = new JTextArea();
        outputArea.setBounds(20, 250, 300, 100);

        JButton button = new JButton("Print");
        button.setBounds(240, 280, 80, 30);
        button.setBackground(Color.white);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double[][] A = new double[rows][cols];
                double[][] Xk = new double[rows][cols];
                double[][] C = new double[rows][cols];

                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        A[i][j] = Double.parseDouble(fielda[i][j].getText());
                        Xk[i][j] = Double.parseDouble(fieldxk[i][j].getText());
                        C[i][j] = Double.parseDouble(fieldc[i][j].getText());
                    }
                }

                double[][] trans = transpose(A, 2, 2);
                double[][] axk2 = matmultiply(A, matmultiply(Xk, Xk, 2, 2), 2, 2);
                double[][] result1 = matmultiply(axk2, C, 2, 2);
                double[][] result3 = matmultiply(axk2, trans, 2, 2);
                double[][] inv = inverse(result3);
                double[][] mu = matmultiply(result1, inv, 2, 2);
                double[][] xkc = matmultiply(Xk, C, 2, 2);
                double[][] xkatmu = matmultiply(Xk, matmultiply(trans, mu, 2, 2), 2, 2);
                double[][] ans = matsubtract(xkc, xkatmu, 2, 2);

                outputArea.setText("Result:\n");
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        outputArea.append(String.format("%.3f\t", ans[i][j]));
                    }
                    outputArea.append("\n");
                }
            }
        });

        frame.getContentPane().setBackground(new Color(153, 204, 255));
        frame.setSize(400, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(button);
        frame.add(mata);
        frame.add(matc);
        frame.add(matxk);
        frame.add(outputArea);
        frame.setVisible(true);
    }

    public static double[][] matmultiply(double[][] a, double[][] b, int m, int n) {
        double[][] c = new double[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }

    public static double[][] transpose(double[][] a, int m, int n) {
        double[][] b = new double[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                b[j][i] = a[i][j];
            }
        }
        return b;
    }

    public static double[][] matsubtract(double[][] a, double[][] b, int m, int n) {
        double[][] c = new double[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }
        return c;
    }

    public static double[][] inverse(double[][] a) {
        double det = a[0][0] * a[1][1] - a[0][1] * a[1][0];
        if (Math.abs(det) < 1e-9) {
            throw new ArithmeticException("Matrix is singular and cannot be inverted.");
        }
        double[][] inv = new double[2][2];
        inv[0][0] = a[1][1] / det;
        inv[0][1] = -a[0][1] / det;
        inv[1][0] = -a[1][0] / det;
        inv[1][1] = a[0][0] / det;
        return inv;
    }
}
