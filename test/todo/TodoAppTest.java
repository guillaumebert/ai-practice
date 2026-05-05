package todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Todo app scenarios")
class TodoAppTest {

	private BrokenTodoApplication app;
	private TodoAppDriver driver;

	@BeforeEach
	void setUp() {
		app = new BrokenTodoApplication();
		driver = new TodoAppDriver(app);
	}

	@Nested
	@DisplayName("List my todos")
	class ListMyTodos {

		@Test
		@DisplayName("Given I have no todos, when I open my todo list, then I see an empty list")
		void emptyList_whenNoTodos() {
			driver.given_noTodos();
			driver.when_openTodoList();
			driver.then_listIsEmpty();
		}

		/*
		@Test
		@DisplayName("Given I have todos titled \"Buy milk\" and \"Call mom\", when I open my todo list, then I see 2 todos and both titles")
		void seesAllTodos_whenTheyExist() {
			driver.given_todosWithTitles("Buy milk", "Call mom");
			driver.when_openTodoList();
			driver.then_listSize(2);
			driver.then_seesTodoTitled("Buy milk");
			driver.then_seesTodoTitled("Call mom");
		}
		*/
	}

	@Nested
	@DisplayName("Create a todo and add it to the list")
	class CreateTodo {

		/*
		@Test
		@DisplayName("Given I have no todos, when I create \"Walk the dog\", then it appears and the list has 1 todo")
		void newTodoAppearsInList() {
			driver.given_noTodos();
			driver.when_createTodo("Walk the dog");
			driver.when_openTodoList();
			driver.then_listSize(1);
			driver.then_seesTodoTitled("Walk the dog");
		}

		@Test
		@DisplayName("Given I have \"Buy milk\", when I create \"Pay rent\", then the list has 2 todos")
		void newTodoAppearsAlongsideExisting() {
			driver.given_todosWithTitles("Buy milk");
			driver.when_createTodo("Pay rent");
			driver.when_openTodoList();
			driver.then_listSize(2);
			driver.then_seesTodoTitled("Pay rent");
		}
		*/
	}

	@Nested
	@DisplayName("Update a todo")
	class UpdateTodo {

		/*
		@Test
		@DisplayName("Given I have \"Old title\", when I rename to \"New title\", then only the new title is visible")
		void renameTodo() {
			driver.given_todosWithTitles("Old title");
			driver.when_renameTodo("Old title", "New title");
			driver.when_openTodoList();
			driver.then_seesTodoTitled("New title");
			driver.then_doesNotSeeTodoTitled("Old title");
		}

		@Test
		@DisplayName("Given I have incomplete \"Finish report\", when I mark it completed, then it is completed")
		void markCompleted() {
			driver.given_todosWithTitles("Finish report");
			driver.when_markTodoCompleted("Finish report");
			driver.when_openTodoList();
			driver.then_todoIsCompleted("Finish report");
		}
		*/
	}

	@Nested
	@DisplayName("Duplicate a todo")
	class DuplicateTodo {

		/*
		@Test
		@DisplayName("Duplicate is independent of the original (completed vs incomplete)")
		void duplicateIsIndependentOfOriginal() {
			driver.given_completedTodoTitled("Done task");
			driver.when_duplicateTodoTitled("Done task");
			driver.when_openTodoList();
			driver.then_todosWithTitleCount("Done task", 2);
			driver.then_forTitle_oneCompletedAndOneIncomplete("Done task");
		}
		*/
	}

	@Nested
	@DisplayName("Delete a todo")
	class DeleteTodo {

		/*
		@Test
		@DisplayName("Given I have \"A\" and \"B\", when I delete \"A\", then only \"B\" remains")
		void removesOneTodo() {
			driver.given_todosWithTitles("A", "B");
			driver.when_deleteTodo("A");
			driver.when_openTodoList();
			driver.then_listSize(1);
			driver.then_doesNotSeeTodoTitled("A");
			driver.then_seesTodoTitled("B");
		}

		@Test
		@DisplayName("Given I have only \"Only one\", when I delete it, then the list is empty")
		void lastTodoRemovedLeavesEmptyList() {
			driver.given_todosWithTitles("Only one");
			driver.when_deleteTodo("Only one");
			driver.when_openTodoList();
			driver.then_listIsEmpty();
		}
		*/
	}
}
