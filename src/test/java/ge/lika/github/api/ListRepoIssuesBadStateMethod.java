package ge.lika.github.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.PropertiesPath;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(
        url = "${config.env.base_url}/repos/octocat/Spoon-Knife/issues?state=invalid&per_page=5",
        methodType = HttpMethodType.GET
)
@RequestTemplatePath(path = "api/github/repos/list_issues/_get/rq.json")
@ResponseTemplatePath(path = "api/github/repos/list_issues/_get/rs_bad_state.json")
@PropertiesPath(path = "api/github/repos/list_issues/list_issues.properties")
public class ListRepoIssuesBadStateMethod extends AbstractApiMethodV2 {
}

