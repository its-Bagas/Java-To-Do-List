import controller.TaskController;
import model.TaskModel;
import view.TaskView;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                TaskModel model = new TaskModel();
                TaskView view = new TaskView();
                TaskController controller = new TaskController(model, view);

                controller.initController();
            }
        });
    }
}
