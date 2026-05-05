package todo;

import java.util.List;

public interface TodoApplication {

	List<Todo> listTodos();

	Todo createTodo(String title);

	void updateTitle(String currentTitle, String newTitle);

	void deleteByTitle(String title);

	void setCompleted(String title, boolean completed);

	void duplicateByTitle(String title);
}
