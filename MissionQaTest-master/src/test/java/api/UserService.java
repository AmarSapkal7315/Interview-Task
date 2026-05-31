package api;

import java.util.Map;

import io.restassured.response.Response;

public class UserService {

    private ReqResClient client =
            new ReqResClient();

    public Response getUsers(int page) {

        return client.get("/users?page=" + page);
    }

    public Response getUser(int userId) {

        return client.get("/users/" + userId);
    }

    public Response createUser(Map<String,String> body) {

        return client.post("/users", body);
    }

    public Response login(Map<String,String> body) {

        return client.post("/login", body);
    }

    public Response delayedUsers() {

        return client.get("/users?delay=3");
    }
}