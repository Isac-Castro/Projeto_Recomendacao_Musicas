package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class TelaPrincipal extends JFrame {

    private JComboBox<Musica> comboMusicas;
    private JTextArea areaResultado;
    private JComboBox<String> temaBox;

    private Grafo grafo;
    private double[] ranks;
    private ArrayList<Musica> musicas;

    private JPanel painelPrincipal;
    private JPanel painelTopo;

    public TelaPrincipal() {

        setTitle("Spotify Graph Recommender");

        setSize(900, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        musicas =
                LeitorCSV.carregarMusicas(
                        "dataset_200_populares.csv");

        grafo = new Grafo(musicas);

        grafo.criarConexoes();

        ranks =
                PageRank.calcular(
                        grafo,
                        20);

        criarInterface();

        aplicarTemaEscuro();

        setVisible(true);
    }

    private void criarInterface() {

        painelPrincipal =
                new JPanel(new BorderLayout());

        painelPrincipal.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15));

        JLabel titulo =
                new JLabel(
                        "Spotify Graph Recommender",
                        SwingConstants.CENTER);

        titulo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24));

        painelPrincipal.add(
                titulo,
                BorderLayout.NORTH);

        painelTopo =
                new JPanel();

        painelTopo.setLayout(
                new BoxLayout(
                        painelTopo,
                        BoxLayout.Y_AXIS));

        painelTopo.setBorder(
                new EmptyBorder(
                        20,
                        0,
                        20,
                        0));

        JPanel linhaTema =
                new JPanel();

        temaBox =
                new JComboBox<>(
                        new String[]{
                                "🌙 Escuro",
                                "☀ Claro"
                        });

        linhaTema.add(
                new JLabel("Tema: "));

        linhaTema.add(temaBox);

        JPanel linhaMusica =
                new JPanel();

        JLabel label =
                new JLabel(
                        "Escolha uma música:");

        comboMusicas =
                new JComboBox<>();

        comboMusicas.setPreferredSize(
                new Dimension(
                        500,
                        35));

        for (Musica m : musicas) {

            comboMusicas.addItem(m);
        }

        linhaMusica.add(label);
        linhaMusica.add(comboMusicas);

        JPanel linhaBotao =
                new JPanel();

        JButton botao =
                new JButton(
                        "Recomendar");

        botao.setPreferredSize(
                new Dimension(
                        180,
                        40));

        linhaBotao.add(botao);

        painelTopo.add(linhaTema);
        painelTopo.add(Box.createVerticalStrut(10));
        painelTopo.add(linhaMusica);
        painelTopo.add(Box.createVerticalStrut(15));
        painelTopo.add(linhaBotao);

        areaResultado =
                new JTextArea();

        areaResultado.setEditable(false);

        areaResultado.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        15));

        JScrollPane scroll =
                new JScrollPane(
                        areaResultado);

        JPanel centro =
                new JPanel(
                        new BorderLayout());

        centro.add(
                painelTopo,
                BorderLayout.NORTH);

        centro.add(
                scroll,
                BorderLayout.CENTER);

        painelPrincipal.add(
                centro,
                BorderLayout.CENTER);

        add(painelPrincipal);

        botao.addActionListener(
                e -> gerarRecomendacoes());

        temaBox.addActionListener(
                e -> {

                    if (temaBox
                            .getSelectedIndex()
                            == 0) {

                        aplicarTemaEscuro();
                    } else {

                        aplicarTemaClaro();
                    }
                });
    }

    private void aplicarTemaEscuro() {

        Color fundo =
                new Color(
                        18,
                        18,
                        18);

        Color painel =
                new Color(
                        30,
                        30,
                        30);

        Color texto =
                Color.WHITE;

        painelPrincipal.setBackground(
                fundo);

        painelTopo.setBackground(
                fundo);

        areaResultado.setBackground(
                painel);

        areaResultado.setForeground(
                texto);

        atualizarComponentes(
                painelPrincipal,
                fundo,
                texto);
    }

    private void aplicarTemaClaro() {

        Color fundo =
                Color.WHITE;

        Color painel =
                new Color(
                        245,
                        245,
                        245);

        Color texto =
                Color.BLACK;

        painelPrincipal.setBackground(
                fundo);

        painelTopo.setBackground(
                fundo);

        areaResultado.setBackground(
                painel);

        areaResultado.setForeground(
                texto);

        atualizarComponentes(
                painelPrincipal,
                fundo,
                texto);
    }

    private void atualizarComponentes(
            Container c,
            Color fundo,
            Color texto) {

        for (Component comp :
                c.getComponents()) {

            comp.setBackground(
                    fundo);

            comp.setForeground(
                    texto);

            if (comp instanceof Container) {

                atualizarComponentes(
                        (Container) comp,
                        fundo,
                        texto);
            }
        }
    }

    private void gerarRecomendacoes() {

        int indice =
                comboMusicas.getSelectedIndex();

        if (indice < 0)
            return;

        ArrayList<Musica> recomendacoes =
                grafo.recomendar(
                        indice,
                        ranks);

        StringBuilder sb =
                new StringBuilder();

        sb.append(
                "🎵 Música escolhida\n\n");

        sb.append(
                comboMusicas
                        .getSelectedItem());

        sb.append(
                "\n\n");

        sb.append(
                "🔥 Top Recomendações\n\n");

        for (int i = 0;
             i < recomendacoes.size();
             i++) {

            sb.append(i + 1)
                    .append(". ")
                    .append(recomendacoes.get(i))
                    .append("\n");
        }

        areaResultado.setText(
                sb.toString());
    }
}