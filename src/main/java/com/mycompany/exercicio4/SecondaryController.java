package com.mycompany.exercicio4;

import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SecondaryController {
    @FXML
    private TextField nome;
    @FXML
    private TextField preco;
    @FXML
    private TextField quantidade;
    
    @FXML
    private TableView<Produto> tabelaProdutos;
    @FXML
    private TableColumn<Produto, String> produtosNome;
    @FXML
    private TableColumn<Produto, Double> produtosPreco;
    @FXML
    private TableColumn<Produto, Integer> produtosQuantidade;
    
    @FXML
    private ImageView imagem;
    
    private final ObservableList<Produto> listaProdutos =
            FXCollections.observableArrayList();
    
    
    @FXML
    public void initialize(){
        produtosNome.setCellValueFactory
        (new PropertyValueFactory<>("nome"));
        
        produtosQuantidade.setCellValueFactory
        (new PropertyValueFactory<>("quantidade"));
        
        produtosPreco.setCellValueFactory
        (new PropertyValueFactory<>("preco"));
        
        
        tabelaProdutos.setItems(listaProdutos);
        
        Image image = new Image(getClass().
                getResourceAsStream(""
                        + "/com/mycompany/exercicio4/professor.png"));
        imagem.setImage(image);
        
        tabelaProdutos.getSelectionModel().
                selectedItemProperty().addListener(
                 (obs, oldValue, newValue) -> {
                     if(newValue != null){
                         nome.setText(newValue.getNome());
                         quantidade.setText(
                                 String.valueOf(newValue.getQuantidade()));
                         preco.setText(
                                 String.valueOf(newValue.getPreco()));
                     }
                 }      
                );
        
    }
    
    
    @FXML
    private void adicionar(){
        
        try{
            String nomeAdicionado = nome.getText();
            double precoAdicionado = 
                    Double.parseDouble(preco.getText());
            int quantidadeAdicionado = 
                    Integer.parseInt(quantidade.getText());       


            Produto produto = new Produto(nomeAdicionado, 
                    precoAdicionado, quantidadeAdicionado);

            listaProdutos.add(produto);

            limpar();

            alertaAcerto();
        }catch(Exception e){
            String erro = e.toString();
            alertaErro(erro);
        }
        
        
    }
    
    @FXML
    private void limpar(){
        nome.clear();
        preco.clear();
        quantidade.clear();
           
    }
    
    private void alertaAcerto(){
        Alert alertaAcerto = new Alert
        (Alert.AlertType.CONFIRMATION);
        
        alertaAcerto.setHeaderText("Acerto");
        alertaAcerto.setContentText("Produto cadastrado");
        alertaAcerto.showAndWait();    
    }
    
    private void alertaErro(String erro){
        Alert alertaAcerto = new Alert
        (Alert.AlertType.ERROR);
        
        alertaAcerto.setHeaderText("ERROR");
        alertaAcerto.setContentText(erro);
        alertaAcerto.showAndWait();
    
    }
    
    @FXML
    private void excluir(){
        Produto selecionado = tabelaProdutos.
                getSelectionModel().getSelectedItem();
        
        listaProdutos.remove(selecionado);
        limpar();
    
    }
    
    @FXML
    private void editar(){
        Produto selecionado = tabelaProdutos.
                getSelectionModel().getSelectedItem();
        
        selecionado.setNome(nome.getText());
        selecionado.setPreco(Double.parseDouble(preco.getText()));
        selecionado.setQuantidade(Integer.parseInt(quantidade.getText()));
        
        tabelaProdutos.refresh();
        limpar();
    }
    
    
}