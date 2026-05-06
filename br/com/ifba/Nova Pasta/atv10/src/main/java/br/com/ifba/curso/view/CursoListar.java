/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.com.ifba.curso.view;

import br.com.ifba.CursoSave;
import br.com.ifba.entity.Curso;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author iohan
 */
public class CursoListar extends javax.swing.JFrame {
    
        private JTextField txtBusca;
    private JButton btnBuscar;
    private JButton btnNovo;
    private JTable tabelaCursos;
    private DefaultTableModel modeloTabela;
    private CursoSave cursoSave;

    public CursoListar() {
        cursoSave = new CursoSave();
        initComponents();
        carregarCursos();
    }

    private void initComponents() {
        setTitle("Homescreen - Gerenciamento de Cursos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // ========== PAINEL TOPO ==========
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        painelTopo.setBackground(new Color(45, 55, 72));

        // Campo de busca com ícone
        txtBusca = new JTextField(20);
        txtBusca.setPreferredSize(new Dimension(200, 30));
        txtBusca.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBusca.setToolTipText("Buscar curso por nome...");

        // Placeholder effect
        txtBusca.setText("Procurar...");
        txtBusca.setForeground(Color.GRAY);
        txtBusca.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtBusca.getText().equals("Procurar...")) {
                    txtBusca.setText("");
                    txtBusca.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (txtBusca.getText().isEmpty()) {
                    txtBusca.setText("Procurar...");
                    txtBusca.setForeground(Color.GRAY);
                }
            }
        });

        // Busca ao pressionar Enter
        txtBusca.addActionListener(e -> buscarCursos());

        btnBuscar = new JButton("🔍");
        btnBuscar.setPreferredSize(new Dimension(40, 30));
        btnBuscar.setBackground(new Color(66, 153, 225));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(e -> buscarCursos());

        btnNovo = new JButton("＋");
        btnNovo.setPreferredSize(new Dimension(40, 30));
        btnNovo.setBackground(new Color(72, 187, 120));
        btnNovo.setForeground(Color.WHITE);
        btnNovo.setBorderPainted(false);
        btnNovo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnNovo.setToolTipText("Cadastrar novo curso");
        btnNovo.addActionListener(e -> abrirCadastro());

        JLabel lblHomescreen = new JLabel("🖥 Homescreen");
        lblHomescreen.setForeground(Color.WHITE);
        lblHomescreen.setFont(new Font("Segoe UI", Font.BOLD, 13));

        painelTopo.add(txtBusca);
        painelTopo.add(btnBuscar);
        painelTopo.add(btnNovo);
        painelTopo.add(Box.createHorizontalStrut(200));
        painelTopo.add(lblHomescreen);

        // ========== TABELA ==========
        String[] colunas = {"NOME", "QUANTIDADE", "DESCRIÇÃO", "FORNECEDOR", "REMOVER", "EDITAR"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Células não editáveis diretamente
            }
        };

        tabelaCursos = new JTable(modeloTabela);
        tabelaCursos.setRowHeight(35);
        tabelaCursos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabelaCursos.setSelectionBackground(new Color(190, 227, 248));
        tabelaCursos.setGridColor(new Color(226, 232, 240));
        tabelaCursos.setShowGrid(true);

        // Header da tabela
        JTableHeader header = tabelaCursos.getTableHeader();
        header.setBackground(new Color(45, 55, 72));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setPreferredSize(new Dimension(header.getWidth(), 40));

        // Centralizar colunas de ações
        DefaultTableCellRenderer centralRenderer = new DefaultTableCellRenderer();
        centralRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabelaCursos.getColumnModel().getColumn(0).setPreferredWidth(150);
        tabelaCursos.getColumnModel().getColumn(1).setPreferredWidth(90);
        tabelaCursos.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabelaCursos.getColumnModel().getColumn(3).setPreferredWidth(130);
        tabelaCursos.getColumnModel().getColumn(4).setPreferredWidth(80);
        tabelaCursos.getColumnModel().getColumn(4).setCellRenderer(centralRenderer);
        tabelaCursos.getColumnModel().getColumn(5).setPreferredWidth(80);
        tabelaCursos.getColumnModel().getColumn(5).setCellRenderer(centralRenderer);

        // Adicionar ícones nas colunas de ação
        tabelaCursos.getColumnModel().getColumn(4).setCellRenderer(new BotaoRenderer("🗑"));
        tabelaCursos.getColumnModel().getColumn(5).setCellRenderer(new BotaoRenderer("✏"));

        // Listener para clique nas colunas de ação
        tabelaCursos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int linha = tabelaCursos.rowAtPoint(e.getPoint());
                int coluna = tabelaCursos.columnAtPoint(e.getPoint());

                if (linha >= 0) {
                    if (coluna == 4) { // REMOVER
                        removerCurso(linha);
                    } else if (coluna == 5) { // EDITAR
                        editarCurso(linha);
                    }
                }
            }
        });

        tabelaCursos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(247, 250, 252));
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabelaCursos);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        setLayout(new BorderLayout());
        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }


    public void carregarCursos() {
        List<Curso> cursos = cursoSave.listarTodos();
        atualizarTabela(cursos);
    }


    private void buscarCursos() {
        String texto = txtBusca.getText().trim();
        if (texto.isEmpty() || texto.equals("Procurar...")) {
            carregarCursos();
        } else {
            List<Curso> cursos = cursoSave.buscarPorNome(texto);
            atualizarTabela(cursos);
        }
    }


    private void atualizarTabela(List<Curso> cursos) {
        modeloTabela.setRowCount(0);
        for (Curso c : cursos) {
            modeloTabela.addRow(new Object[]{
                c.getNome(),
                c.getQuantidade(),
                c.getDescricao(),
                c.getFornecedor(),
                "🗑",
                "✏"
            });
        }
    }

 
    private void abrirCadastro() {
        CursoSave cs = new CursoSave();
        CursoSalvar telaCadastro = new CursoSalvar(this, null, cs);
        telaCadastro.setVisible(true);
    }


    private void editarCurso(int linha) {
        String nome = (String) modeloTabela.getValueAt(linha, 0);
        List<Curso> cursos = cursoSave.buscarPorNome(nome);
        if (!cursos.isEmpty()) {
            Curso curso = cursos.get(0);
            CursoSalvar telaEdicao = new CursoSalvar(this, curso, cursoSave);
            telaEdicao.setVisible(true);
        }
    }

 
    private void removerCurso(int linha) {
        String nome = (String) modeloTabela.getValueAt(linha, 0);

        int opcao = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir o curso \"" + nome + "\"?",
            "Confirmar Exclusão",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (opcao == JOptionPane.YES_OPTION) {
            List<Curso> cursos = cursoSave.buscarPorNome(nome);
            if (!cursos.isEmpty()) {
                cursoSave.deletar(cursos.get(0).getId());
                JOptionPane.showMessageDialog(this,
                    "Curso \"" + nome + "\" excluído com sucesso!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                carregarCursos();
            }
        }
    }

  
    private static class BotaoRenderer extends DefaultTableCellRenderer {
        private final String icone;

        public BotaoRenderer(String icone) {
            this.icone = icone;
            setHorizontalAlignment(JLabel.CENTER);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = new JLabel(icone);
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
            label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (isSelected) {
                label.setBackground(new Color(190, 227, 248));
                label.setOpaque(true);
            } else {
                label.setBackground(row % 2 == 0 ? Color.WHITE : new Color(247, 250, 252));
                label.setOpaque(true);
            }
            return label;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Usa o look and feel padrão
            }
            new CursoListar().setVisible(true);
        });
    }
}
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CursoListar.class.getName());

   
    public CursoListar() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
  
        java.awt.EventQueue.invokeLater(() -> new CursoListar().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
