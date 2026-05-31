package steps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.Assert;

import api.UserService;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

public class APISteps {

    private Response response;

    private UserService userService =
            new UserService();

    private int totalUsers;

    private List<Integer> userIds =
            new ArrayList<>();

    @Given("I get the default list of users for on 1st page")
    public void iGetTheDefaultListofusers() {

        response = userService.getUsers(1);

        totalUsers =
                response.jsonPath().getInt("total");
    }

    @When("I get the list of all users within every page")
    public void iGetTheListOfAllUsers() {

        int totalPages =
                response.jsonPath().getInt("total_pages");

        for (int page = 1; page <= totalPages; page++) {

            Response pageResponse =
                    userService.getUsers(page);

            List<Integer> ids =
                    pageResponse.jsonPath().getList("data.id");

            userIds.addAll(ids);
        }
    }

    @Then("I should see total users count equals the number of user ids")
    public void iShouldMatchTotalCount() {

        Assert.assertEquals(
                userIds.size(),
                totalUsers,
                "User count mismatch");
    }

    @Given("I make a search for user {int}")
    public void iMakeASearchForUser(int userId) {

        response =
                userService.getUser(userId);
    }

    @Then("I should see the following user data")
    public void iShouldSeeFollowingUserData(DataTable table) {

        Map<String, String> expected =
                table.asMaps().get(0);

        Assert.assertEquals(
                response.jsonPath().getString("data.first_name"),
                expected.get("first_name"));

        Assert.assertEquals(
                response.jsonPath().getString("data.email"),
                expected.get("email"));
    }

    @Then("I receive error code {int} in response")
    public void iReceiveErrorCodeInResponse(int responseCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                responseCode);
    }

    @Given("I create a user with following {word} {word}")
    public void iCreateUserWithFollowing(String userName,
                                         String job) {

        Map<String, String> body =
                new HashMap<>();

        body.put("name", userName);
        body.put("job", job);

        response =
                userService.createUser(body);
    }

    @Then("response should contain the following data")
    public void responseShouldContainTheFollowingData(
            DataTable table) {

        Assert.assertNotNull(
                response.jsonPath().getString("id"));

        Assert.assertNotNull(
                response.jsonPath().getString("createdAt"));
    }

    @Given("I login unsuccessfully with the following data")
    public void iLoginSuccesfullyWithFollowingData(
            DataTable table) {

        Map<String, String> data =
                table.asMaps().get(0);

        Map<String, String> body =
                new HashMap<>();

        body.put("email",
                data.get("Email"));

        body.put("password",
                data.get("Password"));

        response =
                userService.login(body);
    }

    @Given("I wait for the user list to load")
    public void iWaitForUserListToLoad() {

        response =
                userService.delayedUsers();
    }

    @Then("I should see that every user has a unique id")
    public void iShouldSeeThatEveryUserHasAUniqueID() {

        List<Integer> ids =
                response.jsonPath().getList("data.id");

        Set<Integer> uniqueIds =
                new HashSet<>(ids);

        Assert.assertEquals(
                uniqueIds.size(),
                ids.size(),
                "Duplicate IDs found");
    }

    @Then("I should get a response code of {int}")
    public void iShouldGetAResponseCodeOf(
            int responseCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                responseCode);
    }

    @Then("I should see the following response message:")
    public void iShouldSeeTheFollowingResponseMessage(
            DataTable table) {

        String expectedMessage =
                table.cell(0, 0);

        String actualMessage =
                response.getBody().asString();

        Assert.assertTrue(
                actualMessage.contains(expectedMessage),
                "Expected error message not found");
    }
}