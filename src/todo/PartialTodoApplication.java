package todo;

import java.util.List;

/**
 * Minimal {@link TodoApplication}: only listing is implemented (empty list). Other operations
 * are left for later.
 */
public final class PartialTodoApplication implements TodoApplication {

	@Override
	public List<Todo> listTodos() {
		return List.of();
	}

	@Override
	public Todo createTodo(String title) {
		throw new UnsupportedOperationException("not implemented");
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
