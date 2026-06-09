package ru.netology.servlet;

//Этому серверу не хватает двух вещей:
//
//        Привести код в должный вид: вынести методы в константы, убрать дублирующийся код.
//        Реализовать репозиторий — пока вместо репозитория установлена заглушка.
//        Задача
//        Осуществите рефакторинг кода.
//        Реализуйте репозиторий с учётом того, что методы репозитория могут вызываться конкурентно, т. е. в разных потоках.
//        Как должен работать save:
//
//        Если от клиента приходит пост с id=0, значит, это создание нового поста. Вы сохраняете его в списке и присваиваете ему
//        новый id. Достаточно хранить счётчик с целым числом и увеличивать на 1 при создании каждого нового поста.
//        Если от клиента приходит пост с id !=0, значит, это сохранение (обновление) существующего поста. Вы ищете его в списке по id и обновляете.
//        Продумайте самостоятельно, что вы будете делать, если поста с таким id не оказалось: здесь могут быть разные стратегии.



import ru.netology.controller.PostController;
import ru.netology.repository.PostRepository;
import ru.netology.service.PostService;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MainServlet extends HttpServlet {
    private static final String API_POSTS = "/api/posts";
    private static final String API_POSTS_PATTERN = "/api/posts/\\d+";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_DELETE = "DELETE";

    private PostController controller;

    @Override
    public void init() {
        final var repository = new PostRepository();
        final var service = new PostService(repository);
        controller = new PostController(service);
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) {
        try {
            final var path = req.getRequestURI();
            final var method = req.getMethod();

            if (METHOD_GET.equals(method) && API_POSTS.equals(path)) {
                controller.all(resp);
            } else if (METHOD_GET.equals(method) && path.matches(API_POSTS_PATTERN)) {
                long id = extractIdFromPath(path);
                controller.getById(id, resp);
            } else if (METHOD_POST.equals(method) && API_POSTS.equals(path)) {
                controller.save(req.getReader(), resp);
            } else if (METHOD_DELETE.equals(method) && path.matches(API_POSTS_PATTERN)) {
                long id = extractIdFromPath(path);
                controller.removeById(id, resp);
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private long extractIdFromPath(String path) {
        return Long.parseLong(path.substring(path.lastIndexOf("/") + 1));
    }
}
