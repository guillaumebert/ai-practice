package todo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Test double: {@link #listTodos()} is intentionally wrong (never reflects {@link #items} correctly)
 * so list scenarios stay red until wired up. {@link #deleteByTitle(String)} clears the whole list (wrong).
 * Other mutations are also incomplete.
 */
public final class BrokenTodoApplication implements TodoApplication {

	private final List<Todo> items = new ArrayList<>();

	/** Test-only: establish state for Given steps without using the public mutation API. */
	public void seedForGiven(String... titles) {
		items.clear();
		for (String title : titles) {
			items.add(new Todo(UUID.randomUUID().toString(), title, false));
		}
	}

	/** Test-only: a single completed todo for Given steps. */
	public void seedCompletedTodoForGiven(String title) {
		items.clear();
		items.add(new Todo(UUID.randomUUID().toString(), title, true));
	}

	@Override
	public List<Todo> listTodos() {
		// Intentionally broken: empty store shows a phantom row; non-empty store shows nothing.
		if (items.isEmpty()) {
			return List.of(new Todo("unimplemented-list", "(list not wired)", false));
		}
		return List.of();
	}

	@Override
	public Todo createTodo(String title) {
		// Intentionally does not persist — replace with items.add(...) to go green.
		return new Todo(UUID.randomUUID().toString(), title, false);
	}

	@Override
	public void updateTitle(String currentTitle, String newTitle) {
		// Intentionally no-op
	}

	@Override
	public void deleteByTitle(String title) {
		// Intentionally wrong: wipes the whole list instead of removing only the matching title.
		// Also avoids a false pass on "delete last todo" when listTodos hides non-empty storage.
		items.clear();
	}

	@Override
	public void setCompleted(String title, boolean completed) {
		// Intentionally no-op
	}

	@Override
	public void duplicateByTitle(String title) {
		// Intentionally no-op — tests fail until duplicate is implemented
	}
}
