package com.example.layeredarchitecture.controller;

import com.example.layeredarchitecture.bo.custom.PlaceOrderBO;
import com.example.layeredarchitecture.bo.custom.impl.PlaceOrerBOImpl;
import com.example.layeredarchitecture.dao.custom.impl.*;
import com.example.layeredarchitecture.model.CustomerDTO;
import com.example.layeredarchitecture.model.ItemDTO;
import com.example.layeredarchitecture.model.OrderDTO;
import com.example.layeredarchitecture.model.OrderDetailDTO;
import com.example.layeredarchitecture.view.tdm.OrderDetailTM;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;

public class SearchOrderFormController {

    @FXML
    public AnchorPane root;
    @FXML
    public TextField txtSearchOrderId;
    @FXML
    public Button btnSearch;
    @FXML
    public Button btnRefresh;
    @FXML
    public Label lblOrderId;
    @FXML
    public Label lblCustomerId;
    @FXML
    public Label lblOrderDate;
    @FXML
    public TextField txtCustomerName;
    @FXML
    public TableView<OrderDetailTM> tblOrderDetails;
    @FXML
    public TableColumn<OrderDetailTM, String> colItemCode;
    @FXML
    public TableColumn<OrderDetailTM, String> colDescription;
    @FXML
    public TableColumn<OrderDetailTM, Integer> colQty;
    @FXML
    public TableColumn<OrderDetailTM, BigDecimal> colUnitPrice;
    @FXML
    public TableColumn<OrderDetailTM, BigDecimal> colTotal;
    @FXML
    public Label lblTotal;
    @FXML
    public Button btnDeleteOrder;
    @FXML
    public Button btnPrint;

    CustomerDAOImpl customerDAO = new CustomerDAOImpl();
    ItemDAOImpl itemDAO = new ItemDAOImpl();
    OrderDAOImpl orderDAO = new OrderDAOImpl();
    OrderDetailDAOImpl orderDetailDAO = new OrderDetailDAOImpl();
    PlaceOrderBO placeOrderBO = new PlaceOrerBOImpl();

    private OrderDTO currentOrder;

    public void initialize() throws SQLException {
        // Initialize table columns
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("qty"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        // Set initial state
        txtCustomerName.setFocusTraversable(false);
        txtCustomerName.setEditable(false);

        allOrders();


        resetForm();
    }

    @FXML
    private void navigateToHome(MouseEvent event) throws IOException {
        URL resource = this.getClass().getResource("/com/example/layeredarchitecture/main-form.fxml");
        Parent root = FXMLLoader.load(resource);
        Scene scene = new Scene(root);
        Stage primaryStage = (Stage) (this.root.getScene().getWindow());
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        Platform.runLater(() -> primaryStage.sizeToScene());
    }

    @FXML
    public void btnSearch_OnAction(ActionEvent actionEvent) {
        String orderId = txtSearchOrderId.getText().trim();

        if (orderId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter an Order ID to search").show();
            txtSearchOrderId.requestFocus();
            return;
        }

        try {
            // Check if order exists
            if (!existOrder(orderId)) {
                new Alert(Alert.AlertType.ERROR, "No order found with ID: " + orderId).show();
                resetForm();
                return;
            }

            // Get order details
            OrderDTO order = orderDAO.find(new OrderDTO(orderId));

            if (order == null) {
                new Alert(Alert.AlertType.ERROR, "Failed to load order details").show();
                return;
            }

            // Display order details
            displayOrderDetails(order);

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            new Alert(Alert.AlertType.ERROR, "System error occurred").show();
            e.printStackTrace();
        }
    }

    @FXML
    public void btnRefresh_OnAction(ActionEvent actionEvent) {
        resetForm();
        txtSearchOrderId.clear();
        txtSearchOrderId.requestFocus();
    }



    @FXML
    public void btnPrint_OnAction(ActionEvent actionEvent) {
        if (currentOrder == null) {
            new Alert(Alert.AlertType.WARNING, "Please search for an order first").show();
            return;
        }

        // Print functionality placeholder
        new Alert(Alert.AlertType.INFORMATION,
                "Print Order\n\n" +
                        "Order ID: " + currentOrder.getOrderId() + "\n" +
                        "Customer: " + txtCustomerName.getText() + "\n" +
/*
                        "Date: " + currentOrder.getDate() + "\n" +
*/
                        "Total: " + lblTotal.getText()).show();

        // TODO: Implement actual printing logic using JasperReports or similar
    }

    private void displayOrderDetails(OrderDTO order) {

        currentOrder = order;

        lblOrderId.setText("Order ID : " + order.getOrderId());
        lblCustomerId.setText("Customer ID : " + order.getCustomerId());

        try {
            CustomerDTO customer = customerDAO.find(
                    new CustomerDTO(order.getCustomerId())
            );
            txtCustomerName.setText(
                    customer != null ? customer.getName() : "Unknown"
            );
        } catch (Exception e) {
            txtCustomerName.setText("Unknown");
        }

        tblOrderDetails.getItems().clear();
        BigDecimal total = BigDecimal.ZERO;

        try {
            ArrayList<OrderDetailDTO> orderDetails =
                    placeOrderBO.searchOrderId(order.getOrderId());

            for (OrderDetailDTO detail : orderDetails) {

                ItemDTO item = itemDAO.find(
                        new ItemDTO(detail.getItemCode())
                );

                String description =
                        (item != null) ? item.getDescription() : "Unknown";

                BigDecimal itemTotal =
                        detail.getUnitPrice()
                                .multiply(BigDecimal.valueOf(detail.getQty()));

                total = total.add(itemTotal);

                tblOrderDetails.getItems().add(
                        new OrderDetailTM(
                                detail.getItemCode(),
                                description,
                                detail.getQty(),
                                detail.getUnitPrice(),
                                itemTotal
                        )
                );
            }

            lblTotal.setText("TOTAL : " + total);

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }



    public void allOrders() {

        tblOrderDetails.getItems().clear();

        try {
            tblOrderDetails.getItems().addAll(
                    placeOrderBO.getAllOrders()
            );
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }



    private boolean existOrder(String orderId) throws SQLException, ClassNotFoundException {
        return orderDAO.exists(new OrderDTO(orderId));
    }

    private void resetForm() {
        currentOrder = null;
        lblOrderId.setText("Order ID : -");
        lblCustomerId.setText("Customer ID : -");
        lblOrderDate.setText("Date : -");
        txtCustomerName.clear();
        tblOrderDetails.getItems().clear();
        lblTotal.setText("TOTAL : 0.00");
        btnPrint.setVisible(false);
    }
}