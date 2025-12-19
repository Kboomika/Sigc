package Service;


	import java.io.File;
	import java.io.FileWriter;
	import java.io.IOException;
import java.util.ArrayList;

import Model.Task;

	public class TaskManager {
		
		static ArrayList<Task> tasks=new ArrayList<Task>();
		String location="C:\\Users\\Administrator\\eclipse-workspace\\TaskApp\\File\\task.txt";
		
		public void loadTasks() {
			
			Task t1=new Task();
			t1.setTaskId(1);
			t1.SetTaskName("Assignment work");
			t1.Setpriority("LOW");
			
			Task t2=new Task();
			t2.setTaskId(2);
			t2.SetTaskName("Home work");
			t2.Setpriority("HIGH");
			
			
			tasks.add(t1);
			tasks.add(t2);
		}

		public boolean addTask(String name,String priority) {
			boolean innerCheck=false;
			for (int i = 0; i < tasks.size(); i++) {
				
					Task task=new Task();
					task.SetTaskName(name);
					task.Setpriority(priority);
					task.setTaskId(tasks.size()+1);
					tasks.add(task);
					innerCheck=true;
					break;
				}
			
			
			return innerCheck;
		}
		
		
		public void viewAllTasks() {
			for (int i = 0; i < tasks.size(); i++) {
					System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
							+ " | " + tasks.get(i).getPriority());
				}
			}

		
		
		public boolean searchTask1(String keyword) {
			for (int i = 0; i < tasks.size(); i++) {
				if (tasks.get(i).getTaskName().toLowerCase().contains(keyword.toLowerCase())) {
					System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
							+ " | " + tasks.get(i).getPriority());
					return true;
				}
			}
			return false;
		}
		
		public void saveFileOnExit() throws IOException {
			File obj = new File(location);

			if (obj.createNewFile()) {
				System.out.println(obj.getName() + " : file is created!");
			} else {
				System.out.println(obj.getName() + " : file is already existed!");
			}

			FileWriter myFile = new FileWriter(location);

			for (int i = 0; i < tasks.size(); i++) {
				if (tasks.get(i)!= null) {
					myFile.write(
							tasks.get(i).getTaskId() + " | " + tasks.get(i).getTaskName() + " | " + tasks.get(i).getPriority() + "\n");
				}
			}

			myFile.close();

			System.out.println("File is writes !");
		}

		public boolean serachTasks(String keyword) {
			for (int i = 0; i < tasks.size(); i++) {
				if (tasks.get(i).getTaskName().toLowerCase().contains(keyword.toLowerCase())) {
					System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
							+ " | " + tasks.get(i).getPriority());
					return true;
				}
			}
			return false;
		}

	}