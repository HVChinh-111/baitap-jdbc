package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.model.StudentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableView<Student> tableView;
    @FXML
    private TableColumn<Student, String> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colClassName;
    @FXML
    private TableColumn<Student, Double> colGpa;

    @FXML
    private TextField idField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField classNameField;
    @FXML
    private TextField gpaField;

    private final StudentDAO studentDAO = new StudentDAO();
    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colClassName.setCellValueFactory(new PropertyValueFactory<>("className"));
        colGpa.setCellValueFactory(new PropertyValueFactory<>("gpa"));
        tableView.setItems(students);

        // Xử lý khi chọn 1 hàng trong bảng - hiển thị thông tin lên form
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                idField.setText(newSel.getId());
                nameField.setText(newSel.getName());
                classNameField.setText(newSel.getClassName());
                gpaField.setText(String.valueOf(newSel.getGpa()));
            }
        });
    }

    @FXML
    public void onDisplay() {
        loadTable();
        showInfo("Đã tải danh sách sinh viên!");
    }

    @FXML
    public void onAdd() {
        String id = idField.getText();
        String name = nameField.getText();
        String className = classNameField.getText();
        String gpaText = gpaField.getText();
        
        // Xử lý bỏ trống
        if (id == null || id.isBlank()) {
            showError("Vui lòng nhập Mã SV");
            return;
        }
        if (name == null || name.isBlank()) {
            showError("Vui lòng nhập Họ tên");
            return;
        }
        if (className == null || className.isBlank()) {
            showError("Vui lòng nhập Lớp");
            return;
        }
        if (gpaText == null || gpaText.isBlank()) {
            showError("Vui lòng nhập GPA");
            return;
        }
        
        double gpa;
        try {
            gpa = Double.parseDouble(gpaText.trim());
            if (gpa < 0.0 || gpa > 4.0) {
                showError("GPA phải nằm trong khoảng 0.0 - 4.0");
                return;
            }
        } catch (NumberFormatException e) {
            showError("GPA phải là số thực");
            return;
        }
        
        Student student = new Student(id.trim(), name.trim(), className.trim(), gpa);
        
        // Xử lý mã trùng nhau
        boolean success = studentDAO.insertStudent(student);
        if (!success) {
            showError("Mã SV đã tồn tại! Vui lòng nhập mã khác.");
            return;
        }
        
        clearForm();
        loadTable();
        showInfo("Thêm sinh viên thành công!");
    }

    @FXML
    public void onUpdate() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Hãy chọn một sinh viên trong bảng để cập nhật");
            return;
        }
        
        String id = idField.getText();
        String name = nameField.getText();
        String className = classNameField.getText();
        String gpaText = gpaField.getText();
        
        if (id == null || id.isBlank()) {
            showError("Vui lòng nhập Mã SV");
            return;
        }
        if (name == null || name.isBlank()) {
            showError("Vui lòng nhập Họ tên");
            return;
        }
        if (className == null || className.isBlank()) {
            showError("Vui lòng nhập Lớp");
            return;
        }
        if (gpaText == null || gpaText.isBlank()) {
            showError("Vui lòng nhập GPA");
            return;
        }
        
        double gpa;
        try {
            gpa = Double.parseDouble(gpaText.trim());
            if (gpa < 0.0 || gpa > 4.0) {
                showError("GPA phải nằm trong khoảng 0.0 - 4.0");
                return;
            }
        } catch (NumberFormatException e) {
            showError("GPA phải là số thực");
            return;
        }
        
        selected.setId(id.trim());
        selected.setName(name.trim());
        selected.setClassName(className.trim());
        selected.setGpa(gpa);
        
        studentDAO.updateStudent(selected);
        clearForm();
        loadTable();
        showInfo("Cập nhật sinh viên thành công!");
    }

    @FXML
    public void onDelete() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Hãy chọn một sinh viên trong bảng để xóa");
            return;
        }
        
        studentDAO.deleteStudent(selected.getId());
        clearForm();
        loadTable();
        showInfo("Xóa sinh viên thành công!");
    }

    @FXML
    public void onReset() {
        clearForm();
    }

    private void loadTable() {
        students.setAll(studentDAO.getAllStudents());
    }

    private void clearForm() {
        idField.clear();
        nameField.clear();
        classNameField.clear();
        gpaField.clear();
        tableView.getSelectionModel().clearSelection();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Lỗi");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


