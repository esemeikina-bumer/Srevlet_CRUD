
import ru.netology.model.Post;
import ru.netology.repository.PostRepository;
import ru.netology.service.PostService;

public class Test {
    public static void main(String[] args) {
        PostRepository repository = new PostRepository();
        PostService service = new PostService(repository);

        System.out.println("=== Тестирование ===\n");

        // Создание поста
        Post newPost = new Post(0, "Hello World");
        Post saved = service.save(newPost);
        System.out.println("Создан пост: id=" + saved.getId() + ", content=" + saved.getContent());

        // Получение всех постов
        System.out.println("Все посты: " + service.all().size());

        // Обновление поста
        Post updated = new Post(saved.getId(), "Updated content");
        service.save(updated);
        System.out.println("Пост обновлен");

        // Получение по id
        Post found = service.getById(saved.getId());
        System.out.println("Найден пост: " + found.getContent());

        // Удаление
        service.removeById(saved.getId());
        System.out.println("Пост удален");

        System.out.println("\n=== Тестирование завершено ===");
    }
}