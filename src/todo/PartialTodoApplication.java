package todo;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.stream.IntStream;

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
		indexOfFirstTitle(currentTitle).ifPresent(i -> {
			Todo t = items.get(i);
			items.set(i, new Todo(t.id(), newTitle, t.completed()));
		});
	}

	@Override
	public void deleteByTitle(String title) {
		indexOfFirstTitle(title).ifPresent(items::remove);
	}

	@Override
	public void setCompleted(String title, boolean completed) {
		indexOfFirstTitle(title).ifPresent(i -> {
			Todo t = items.get(i);
			items.set(i, new Todo(t.id(), t.title(), completed));
		});
	}

	@Override
	public void duplicateByTitle(String title) {
		items.stream()
				.filter(t -> t.title().equals(title))
				.findFirst()
				.ifPresent(t -> items.add(new Todo(UUID.randomUUID().toString(), t.title(), false)));
	}

	private OptionalInt indexOfFirstTitle(String title) {
		return IntStream.range(0, items.size())
				.filter(i -> items.get(i).title().equals(title))
				.findFirst();
	}
}
