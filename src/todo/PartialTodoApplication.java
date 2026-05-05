package todo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * In-memory {@link TodoApplication} grown test-by-test: title-based ops affect the first matching todo only.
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
		for (int i = 0; i < items.size(); i++) {
			Todo t = items.get(i);
			if (t.title().equals(currentTitle)) {
				items.set(i, new Todo(t.id(), newTitle, t.completed()));
				return;
			}
		}
	}

	@Override
	public void deleteByTitle(String title) {
		for (int i = 0; i < items.size(); i++) {
			if (items.get(i).title().equals(title)) {
				items.remove(i);
				return;
			}
		}
	}

	@Override
	public void setCompleted(String title, boolean completed) {
		for (int i = 0; i < items.size(); i++) {
			Todo t = items.get(i);
			if (t.title().equals(title)) {
				items.set(i, new Todo(t.id(), t.title(), completed));
				return;
			}
		}
	}

	@Override
	public void duplicateByTitle(String title) {
		for (Todo t : items) {
			if (t.title().equals(title)) {
				items.add(new Todo(UUID.randomUUID().toString(), t.title(), false));
				return;
			}
		}
	}
}
