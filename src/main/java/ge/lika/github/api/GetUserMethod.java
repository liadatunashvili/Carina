package ge.lika.github.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.PropertiesPath;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(url = "${config.env.base_url}/users/octocat", methodType = HttpMethodType.GET)
@RequestTemplatePath(path = "api/github/users/get_user/_get/rq.json")
@ResponseTemplatePath(path = "api/github/users/get_user/_get/rs.json")
@PropertiesPath(path = "api/github/users/get_user/get_user.properties")
public class GetUserMethod extends AbstractApiMethodV2 {
}

