package ge.lika.github.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.PropertiesPath;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(
        url = "${config.env.base_url}/repos/octocat/ghost-repo-carina/contributors",
        methodType = HttpMethodType.GET
)
@RequestTemplatePath(path = "api/github/repos/list_contributors/_get/rq.json")
@ResponseTemplatePath(path = "api/github/repos/list_contributors/_get/rs_not_found.json")
@PropertiesPath(path = "api/github/repos/list_contributors/list_contributors.properties")
public class ListRepoContributorsNotFoundMethod extends AbstractApiMethodV2 {
}

