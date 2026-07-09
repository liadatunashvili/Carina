package ge.lika.github;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.apitools.validation.JsonCompareKeywords;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import ge.lika.github.api.GetRateLimitMethod;
import ge.lika.github.api.GetRepoMethod;
import ge.lika.github.api.GetRepoNotFoundMethod;
import ge.lika.github.api.GetUserMethod;
import ge.lika.github.api.GetUserNotFoundMethod;
import ge.lika.github.api.ListRepoContributorsMethod;
import ge.lika.github.api.ListRepoContributorsNotFoundMethod;
import ge.lika.github.api.ListRepoIssuesBadStateMethod;
import ge.lika.github.api.ListRepoIssuesMethod;
import org.skyscreamer.jsonassert.JSONCompareMode;
import org.testng.annotations.Test;

public class GitHubApiTest {

    @Test
    public void getRateLimit() {
        call(new GetRateLimitMethod(), HttpResponseStatusType.OK_200);
    }

    @Test
    public void getRepo() {
        call(new GetRepoMethod(), HttpResponseStatusType.OK_200);
    }

    @Test
    public void getRepoNotFound() {
        call(new GetRepoNotFoundMethod(), HttpResponseStatusType.NOT_FOUND_404);
    }

    @Test
    public void listOpenIssues() {
        ListRepoIssuesMethod api = new ListRepoIssuesMethod();
        api.addProperty("issuesCount", 2);
        call(api, HttpResponseStatusType.OK_200, JsonCompareKeywords.ARRAY_CONTAINS.getKey());
    }

    @Test
    public void listIssuesBadState() {
        call(new ListRepoIssuesBadStateMethod(), HttpResponseStatusType.UNPROCESSABLE_ENTITY_422);
    }

    @Test
    public void listContributors() {
        ListRepoContributorsMethod api = new ListRepoContributorsMethod();
        api.addProperty("contributorsCount", 1);
        call(api, HttpResponseStatusType.OK_200, JsonCompareKeywords.ARRAY_CONTAINS.getKey());
    }

    @Test
    public void listContributorsNotFound() {
        call(new ListRepoContributorsNotFoundMethod(), HttpResponseStatusType.NOT_FOUND_404);
    }

    @Test
    public void getUser() {
        call(new GetUserMethod(), HttpResponseStatusType.OK_200);
    }

    @Test
    public void getUserNotFound() {
        call(new GetUserNotFoundMethod(), HttpResponseStatusType.NOT_FOUND_404);
    }

    private void call(AbstractApiMethodV2 api, HttpResponseStatusType status, String... keywords) {
        api.expectResponseStatus(status);
        api.callAPI();
        if (keywords.length == 0) {
            api.validateResponse(JSONCompareMode.LENIENT);
        } else {
            api.validateResponse(JSONCompareMode.LENIENT, keywords);
        }
    }
}
