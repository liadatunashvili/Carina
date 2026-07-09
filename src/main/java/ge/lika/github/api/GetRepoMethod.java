package ge.lika.github.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.PropertiesPath;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(url = "${config.env.base_url}/repos/octocat/Spoon-Knife", methodType = HttpMethodType.GET)
@RequestTemplatePath(path = "api/github/repos/get_repo/_get/rq.json")
@ResponseTemplatePath(path = "api/github/repos/get_repo/_get/rs.json")
@PropertiesPath(path = "api/github/repos/get_repo/get_repo.properties")
public class GetRepoMethod extends AbstractApiMethodV2 {
}

