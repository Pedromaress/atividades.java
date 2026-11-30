package atv22;
import atv22.modelo.Veiculo;
import atv22.modelo.Carro;
import atv22.modelo.Moto;
import atv22.servico.GerenciadorSerializacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaTabelaGerencia extends JFrame {
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JTextField txtDiaria;
    private JButton btnAdicionar;
    private JButton btnRemove;
    private JComboBox<String> cbTipo;

    //atv23
    private JButton btnSimularAluguel;
    private ArrayList<Veiculo> frota;

    // Componentes Tabela
    private JTable tabelaFrota;
    private DefaultTableModel modeloTabela;

    //atv25
    private JButton btnSalvar;

    public TelaTabelaGerencia() {

        //atv24 - carregando a frota salva
        frota = GerenciadorSerializacao.carregarFrota();

        setTitle("Atv22 - Tabela Dinamica");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        //adicionando o JPanel com o "FlowLayout.LEFT"
        JPanel painelControle = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        //adicionando o campo de colocar a placa
        painelControle.add(new JLabel("Placa:"));
        txtPlaca = new JTextField(7);
        painelControle.add(txtPlaca);

        //adicionando o campo de colocar o modelo
        painelControle.add(new JLabel("Modelo:"));
        txtModelo = new JTextField(10);
        painelControle.add(txtModelo);

        //adicionando o campo de colocar a diária
        painelControle.add(new JLabel("Diária:"));
        txtDiaria = new JTextField(6);
        painelControle.add(txtDiaria);

        //adicionando o botao para adicionar
        btnAdicionar = new JButton("Adicionar a Tabela");
        painelControle.add(btnAdicionar);

        btnRemove = new JButton("Remover Veiculo Selecionado");
        painelControle.add(btnRemove);

        //atv23
        btnSimularAluguel = new JButton("Calcular Aluguel (5 dias)");
        painelControle.add(btnSimularAluguel);

        cbTipo = new JComboBox<>(new String[]{"Carro", "Moto"});
        painelControle.add(cbTipo);

        add(painelControle, BorderLayout.NORTH);

        //atv25
        btnSalvar = new JButton("Salvar em Arquivo");
        painelControle.add(btnSalvar);
        //fazendo o botao salvar "serializar"
        btnSalvar.addActionListener(e -> {
            GerenciadorSerializacao.salvarFrota(frota);

            JOptionPane.showMessageDialog(this,
                    "Frota salva com sucesso!");
        });

        // 2. CONFIGURAÇÃO DA TABELA (CENTRO)
        // Definindo as colunas da tabela
        String[] colunas = {"Tipo", "Placa", "Modelo", "Valor Diária (R$)"};

        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaFrota = new JTable(modeloTabela);
        atualizarTabela();

        // Envolve a tabela em um JScrollPane para permitir rolagem
        JScrollPane scrollTabela = new JScrollPane(tabelaFrota);
        add(scrollTabela, BorderLayout.CENTER);

        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String placa = txtPlaca.getText().trim();
                String modelo = txtModelo.getText().trim();
                String diaria = txtDiaria.getText().trim();

                if (placa.isEmpty() || modelo.isEmpty() || diaria.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaTabelaGerencia.this,
                            "Preencha todos os campos antes de adicionar!",
                            "Aviso", JOptionPane.WARNING_MESSAGE);

                } else {
                    try {
                        double valorDiaria = Double.parseDouble(diaria);

                        String tipoSelecionado = (String) cbTipo.getSelectedItem();

                        Veiculo veiculo;

                        if (tipoSelecionado.equals("Carro")) {
                            veiculo = new Carro(placa, modelo, valorDiaria, 4);
                        } else {
                            veiculo = new Moto(placa, modelo, valorDiaria, 150);
                        }

                        frota.add(veiculo);

                        atualizarTabela();

                        txtPlaca.setText("");
                        txtModelo.setText("");
                        txtDiaria.setText("");
                        txtPlaca.requestFocus();

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(
                                TelaTabelaGerencia.this,
                                "Digite um valor válido para a diária!",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        });
        btnRemove.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linha = tabelaFrota.getSelectedRow();

                if (linha != -1) {
                    int resposta = JOptionPane.showConfirmDialog(TelaTabelaGerencia.this,
                            "Deseja realmente remover este veículo?",
                            "Confirmar exclusão",
                            JOptionPane.YES_NO_OPTION);
                    if(resposta == JOptionPane.YES_NO_OPTION){
                        frota.remove(linha);
                        atualizarTabela();
                    }
                } else {
                    JOptionPane.showMessageDialog(  TelaTabelaGerencia.this,
                            "Selecione um veículo para remover!",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        btnSimularAluguel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linha = tabelaFrota.getSelectedRow();

                if (linha != -1) {
                    Veiculo veiculoSelecionado = frota.get(linha);

                    double valor = veiculoSelecionado.calcularAluguel(5);

                    JOptionPane.showMessageDialog(
                            TelaTabelaGerencia.this,
                            "Veículo: " + veiculoSelecionado.getModelo()
                                    + "\nPlaca: " + veiculoSelecionado.getPlaca()
                                    + "\nAluguel por 5 dias: R$ " + String.format("%.2f", valor),
                            "Simulação de Aluguel",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(  TelaTabelaGerencia.this,
                            "Selecione um veículo da Tabela antes!",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }
    // Método que atualiza a tabela
    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Veiculo v : frota) {

            String tipo = (v instanceof Carro) ? "Carro" : "Moto";

            Object[] linha = {
                    tipo,
                    v.getPlaca(),
                    v.getModelo(),
                    "R$ " + v.getValorDiaria()
            };

            modeloTabela.addRow(linha);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TelaTabelaGerencia().setVisible(true);
            }
        });
    }
}
