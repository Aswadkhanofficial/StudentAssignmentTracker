package com.sat.ui;

import com.sat.manager.AssignmentManager;
import com.sat.model.Assignment;
import com.sat.model.Course;
import com.sat.model.Student;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;
import java.util.UUID;

public class MainController {
    private AssignmentManager manager;

    public MainController(Student student) {
        this.manager = new AssignmentManager(student);
        // Add sample data
        Course c1 = new Course("C1", "Software Construction", "SCD");
        Course c2 = new Course("C2", "Data Structures", "DSA");
        manager.addCourse(c1);
        manager.addCourse(c2);
        manager.addAssignment("SCD", new Assignment("A1", "Phase 1 Proposal",
            "Submit proposal doc", "2025-05-10", "Software Construction"));
        manager.addAssignment("DSA", new Assignment("A2", "Lab 5 Report",
            "Binary tree lab", "2025-05-15", "Data Structures"));
    }

    public void show(Stage stage) {
        stage.setTitle("Student Assignment Tracker — " +
                        manager.getStudent().getName());

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        tabPane.getTabs().addAll(
            buildCoursesTab(),
            buildAssignmentsTab(),
            buildDeadlinesTab(),
            buildSearchTab(),
            buildStatusTab()
        );

        stage.setScene(new Scene(tabPane, 750, 550));
        stage.show();
    }

    // ── TAB 1: Courses ─────────────────────────────────────
    private Tab buildCoursesTab() {
        Tab tab = new Tab("📚 Courses");
        ListView<String> listView = new ListView<>();
        refreshCourseList(listView);

        TextField nameField = new TextField();
        nameField.setPromptText("Course Name (e.g. OOP)");
        TextField codeField = new TextField();
        codeField.setPromptText("Course Code (e.g. CS301)");

        Button addBtn = new Button("Add Course");
        Label msg = new Label();

        addBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String code = codeField.getText().trim();
            if (name.isEmpty() || code.isEmpty()) {
                msg.setText("Both fields are required."); return;
            }
            manager.addCourse(new Course("C" + UUID.randomUUID().toString().substring(0,4),
                                          name, code));
            msg.setText("Course added!");
            nameField.clear(); codeField.clear();
            refreshCourseList(listView);
        });

        VBox box = new VBox(10, new Label("Existing Courses:"), listView,
                            new Separator(), new Label("Add New Course:"),
                            nameField, codeField, addBtn, msg);
        box.setPadding(new Insets(15));
        tab.setContent(box);
        return tab;
    }

    private void refreshCourseList(ListView<String> lv) {
        lv.setItems(FXCollections.observableArrayList(
            manager.getStudent().getCourses().stream()
                .map(Course::toString).toList()
        ));
    }

    // ── TAB 2: Assignments ─────────────────────────────────
    private Tab buildAssignmentsTab() {
        Tab tab = new Tab("📝 Assignments");
        ListView<String> listView = new ListView<>();
        refreshAssignmentList(listView);

        TextField titleField   = new TextField(); titleField.setPromptText("Title");
        TextField descField    = new TextField(); descField.setPromptText("Description");
        TextField dateField    = new TextField(); dateField.setPromptText("Due Date (YYYY-MM-DD)");
        TextField courseField  = new TextField(); courseField.setPromptText("Course Code");
        Button addBtn = new Button("Add Assignment");
        Label msg = new Label();

        addBtn.setOnAction(e -> {
            String title = titleField.getText().trim();
            String desc  = descField.getText().trim();
            String date  = dateField.getText().trim();
            String code  = courseField.getText().trim();

            if (title.isEmpty() || date.isEmpty() || code.isEmpty()) {
                msg.setText("Title, Date and Course Code are required."); return;
            }
            String courseName = manager.getStudent().getCourses().stream()
                .filter(c -> c.getCourseCode().equalsIgnoreCase(code))
                .map(Course::getCourseName).findFirst().orElse(code);

            manager.addAssignment(code,
                new Assignment("A" + UUID.randomUUID().toString().substring(0,4),
                               title, desc, date, courseName));
            msg.setText("Assignment added!");
            titleField.clear(); descField.clear();
            dateField.clear(); courseField.clear();
            refreshAssignmentList(listView);
        });

        VBox box = new VBox(8, new Label("All Assignments:"), listView,
                            new Separator(), new Label("Add Assignment:"),
                            titleField, descField, dateField, courseField, addBtn, msg);
        box.setPadding(new Insets(15));
        tab.setContent(box);
        return tab;
    }

    private void refreshAssignmentList(ListView<String> lv) {
        lv.setItems(FXCollections.observableArrayList(
            manager.getAllAssignments().stream()
                .map(Assignment::toString).toList()
        ));
    }

    // ── TAB 3: Deadlines ───────────────────────────────────
    private Tab buildDeadlinesTab() {
        Tab tab = new Tab("📅 Deadlines");
        ListView<String> listView = new ListView<>();

        Button refreshBtn = new Button("Refresh Deadlines");
        refreshBtn.setOnAction(e -> {
            List<Assignment> sorted = manager.getUpcomingDeadlines();
            listView.setItems(FXCollections.observableArrayList(
                sorted.stream().map(Assignment::toString).toList()
            ));
        });
        refreshBtn.fire(); // load on open

        VBox box = new VBox(10, new Label("Assignments sorted by Due Date:"),
                            refreshBtn, listView);
        box.setPadding(new Insets(15));
        tab.setContent(box);
        return tab;
    }

    // ── TAB 4: Search ──────────────────────────────────────
    private Tab buildSearchTab() {
        Tab tab = new Tab("🔍 Search");
        TextField searchField = new TextField();
        searchField.setPromptText("Enter title or course name...");
        ToggleGroup group = new ToggleGroup();
        RadioButton byTitle  = new RadioButton("Search by Title");
        RadioButton byCourse = new RadioButton("Search by Course");
        byTitle.setToggleGroup(group); byTitle.setSelected(true);
        byCourse.setToggleGroup(group);

        Button searchBtn = new Button("Search");
        ListView<String> results = new ListView<>();

        searchBtn.setOnAction(e -> {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) return;
            List<Assignment> found = byTitle.isSelected()
                ? manager.searchAssignment(keyword)
                : manager.searchAssignment(keyword, true);
            results.setItems(FXCollections.observableArrayList(
                found.stream().map(Assignment::toString).toList()
            ));
        });

        VBox box = new VBox(10, new Label("Search Assignments:"),
                            searchField, new HBox(15, byTitle, byCourse),
                            searchBtn, results);
        box.setPadding(new Insets(15));
        tab.setContent(box);
        return tab;
    }

    // ── TAB 5: Status ──────────────────────────────────────
    private Tab buildStatusTab() {
        Tab tab = new Tab("✅ Status");
        ListView<String> listView = new ListView<>();
        TextField idField = new TextField();
        idField.setPromptText("Enter Task ID (e.g. A1)");
        Button completeBtn = new Button("Mark Complete");
        Button pendingBtn  = new Button("Mark Pending");
        Label msg = new Label();
        Label summary = new Label();

        Runnable refresh = () -> {
            listView.setItems(FXCollections.observableArrayList(
                manager.getAllAssignments().stream()
                    .map(a -> a.getTaskId() + " | " + a.getTitle() +
                              " | " + a.getStatus() + " | " + a.getCourseName())
                    .toList()
            ));
            long total = manager.getAllAssignments().size();
            long done  = manager.getAllAssignments().stream().filter(Assignment::isCompleted).count();
            summary.setText("Total: " + total + " | Completed: " + done + " | Pending: " + (total - done));
        };

        refresh.run();

        completeBtn.setOnAction(e -> {
            manager.markComplete(idField.getText().trim());
            msg.setText("Marked complete."); refresh.run();
        });
        pendingBtn.setOnAction(e -> {
            manager.markPending(idField.getText().trim());
            msg.setText("Marked pending."); refresh.run();
        });

        VBox box = new VBox(10, new Label("Assignment Status:"), listView,
                            summary, new Separator(),
                            new Label("Enter Task ID to update:"),
                            idField, new HBox(10, completeBtn, pendingBtn), msg);
        box.setPadding(new Insets(15));
        tab.setContent(box);
        return tab;
    }
}