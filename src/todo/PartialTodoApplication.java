package todo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Partial {@link TodoApplication}: list and create are implemented; other operations throw until needed.
 */
public final class PartialTodoApplication implements TodoApplication {

	private final List<Todo> items = new ArrayList<>();

	@Override
	public List<Todo> listTodos() {
		return List.copyOf(items);
	}

	@Override
	public Todo createTodo(String title) {
		Todo t = new Todo(UUID.randomUUID().toString(), title, false);
		items.add(t);
		return t;
	}

	@Override
	public void updateTitle(String currentTitle, String newTitle) {
		throw new UnsupportedOperationException("not implemented");
	}

	@Override
	public void deleteByTitle(String title) {
		throw new UnsupportedOperationException("not implemented");
	}

	@Override
	public void setCompleted(String title, boolean completed) {
		throw new UnsupportedOperationException("not implemented");
	}

	@Override
	public void duplicateByTitle(String title) {
		throw new UnsupportedOperationException("not implemented");
	}
}
