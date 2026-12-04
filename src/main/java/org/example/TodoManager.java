
package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class TodoManager {

    private static final Logger logger =
            AppLogger.getLogger(TodoManager.class);

    // Add a new task
    public void addTask(String description) {

        logger.info("Attempting to add a new task.");

        if (description == null || description.trim().isEmpty()) {
            logger.warning("Task creation rejected: description is empty.");
            System.out.println("Task description cannot be empty.");
            return;
        }

        Transaction transaction = null;

        try (Session session = HibernateManager.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Task task = new Task(description);
            session.persist(task);

            transaction.commit();

            logger.log(Level.INFO,
                    "Task added successfully: {0}", description);

            System.out.println("Task added.");

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            logger.log(Level.SEVERE,
                    "Error adding task: " + description, e);

            System.out.println("Error adding task.");
            e.printStackTrace();
        }
    }

    // Display all tasks
    public void displayTasks() {

        logger.info("Displaying the current task list.");

        try (Session session = HibernateManager.getSessionFactory().openSession()) {
            List<Task> tasks = session.createQuery("from Task", Task.class).list();

            logger.log(Level.INFO,
                    "Task list retrieved. Total tasks: {0}", tasks.size());

            if (tasks.isEmpty()) {
                logger.info("The task list is currently empty.");
                System.out.println("Your To-Do List is empty!");
            } else {
                System.out.println("\nTo-Do List:");

                for (Task task : tasks) {
                    System.out.println(task);
                }
            }
        }
    }

    // Retrieve tasks for the web application
    public List<Task> getTasks() {

        logger.info("Retrieving tasks from the database.");
        logger.fine("Starting task retrieval operation.");

        try (Session session =
                     HibernateManager.getSessionFactory().openSession()) {

            List<Task> tasks = session.createQuery(
                    "from Task",
                    Task.class
            ).list();

            logger.log(Level.INFO,
                    "Successfully retrieved {0} tasks.", tasks.size());

            return tasks;
        }
    }

    // Delete a task
    public void deleteTask(int id) {

        logger.log(Level.INFO,
                "Attempting to delete task ID: {0}", id);

        Transaction transaction = null;

        try (Session session = HibernateManager.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Task task = session.get(Task.class, id);

            if (task != null) {
                session.remove(task);
                transaction.commit();

                logger.log(Level.INFO,
                        "Task deleted successfully. ID: {0}", id);

                System.out.println("Task deleted.");

            } else {
                logger.log(Level.WARNING,
                        "Task deletion failed. Task ID not found: {0}", id);

                System.out.println("Task not found.");
                transaction.rollback();
            }

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            logger.log(Level.SEVERE,
                    "Error deleting task ID: " + id, e);

            System.out.println("Error deleting task.");
            e.printStackTrace();
        }
    }

    // Mark a task as completed
    public void completeTask(int id) {

        logger.log(Level.INFO,
                "Attempting to complete task ID: {0}", id);

        Transaction transaction = null;

        try (Session session = HibernateManager.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Task task = session.get(Task.class, id);

            if (task != null) {
                task.setCompleted(true);
                transaction.commit();

                logger.log(Level.INFO,
                        "Task completed successfully. ID: {0}", id);

                System.out.println("Task completed.");

            } else {
                logger.log(Level.WARNING,
                        "Cannot complete task. ID not found: {0}", id);

                System.out.println("Task not found.");
                transaction.rollback();
            }

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            logger.log(Level.SEVERE,
                    "Error completing task ID: " + id, e);

            System.out.println("Error completing task.");
            e.printStackTrace();
        }
    }

    // Reopen a completed task
    public void reopenTask(int id) {

        logger.log(Level.INFO,
                "Attempting to reopen task ID: {0}", id);

        Transaction transaction = null;

        try (Session session = HibernateManager.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Task task = session.get(Task.class, id);

            if (task != null) {
                task.setCompleted(false);
                transaction.commit();

                logger.log(Level.INFO,
                        "Task reopened successfully. ID: {0}", id);

                System.out.println("Task reopened.");

            } else {
                logger.log(Level.WARNING,
                        "Cannot reopen task. ID not found: {0}", id);

                System.out.println("Task not found.");
                transaction.rollback();
            }

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            logger.log(Level.SEVERE,
                    "Error reopening task ID: " + id, e);

            System.out.println("Error reopening task.");
            e.printStackTrace();
        }
    }
}
