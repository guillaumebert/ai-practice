package todo;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Driver for Given / When / Then steps. Keeps scenario text out of JUnit mechanics.
 */
public final class TodoAppDriver {

	private final TodoApplication app;
	private List<Todo> lastList;

	public TodoAppDriver(TodoApplication app) {
		this.app = app;
	}

	public void given_noTodos() {
		// Relies on a fresh application instance per test.
	}

	public void given_todosWithTitles(String... titles) {
		for (String title : titles) {
			app.createTodo(title);
		}
	}

	public void given_completedTodoTitled(String title) {
		app.createTodo(title);
		app.setCompleted(title, true);
	}

	public void when_openTodoList() {
		lastList = app.listTodos();
	}

	public void when_createTodo(String title) {
		app.createTodo(title);
	}

	public void when_renameTodo(String fromTitle, String toTitle) {
		app.updateTitle(fromTitle, toTitle);
	}

	public void when_deleteTodo(String title) {
		app.deleteByTitle(title);
	}

	public void when_markTodoCompleted(String title) {
		app.setCompleted(title, true);
	}

	public void when_duplicateTodoTitled(String title) {
		app.duplicateByTitle(title);
	}

	public void then_listIsEmpty() {
		assertTrue(lastList.isEmpty());
	}

	public void then_listSize(int expected) {
		assertEquals(expected, lastList.size());
	}

	public void then_seesTodoTitled(String title) {
		assertTrue(
				lastList.stream().anyMatch(t -> t.title().equals(title)),
				() -> "Expected todo titled \"" + title + "\" in " + lastList
		);
	}

	public void then_doesNotSeeTodoTitled(String title) {
		assertFalse(lastList.stream().anyMatch(t -> t.title().equals(title)));
	}

	public void then_todoIsCompleted(String title) {
		Todo found = lastList.stream()
				.filter(t -> t.title().equals(title))
				.findFirst()
				.orElseThrow(() -> new AssertionError("No todo titled \"" + title + "\""));
		assertTrue(found.completed(), () -> "Expected \"" + title + "\" to be completed");
	}

	public void then_todosWithTitleCount(String title, int expectedCount) {
		long n = lastList.stream().filter(t -> t.title().equals(title)).count();
		assertEquals(expectedCount, n, () -> "Expected " + expectedCount + " todos titled \"" + title + "\"");
	}

	public void then_forTitle_oneCompletedAndOneIncomplete(String title) {
		var matches = lastList.stream().filter(t -> t.title().equals(title)).toList();
		long completed = matches.stream().filter(Todo::completed).count();
		long incomplete = matches.stream().filter(t -> !t.completed()).count();
		assertEquals(2, matches.size(), () -> "Expected 2 todos titled \"" + title + "\", got " + matches);
		assertEquals(1, completed, () -> "Expected exactly 1 completed among \"" + title + "\"");
		assertEquals(1, incomplete, () -> "Expected exactly 1 incomplete among \"" + title + "\"");
	}
}
