package br.com.adeilsonlima.todos.repository;

import br.com.adeilsonlima.todos.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
