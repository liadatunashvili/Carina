package ge.lika.github.api;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.PropertiesPath;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.http.HttpMethodType;

@Endpoint(url = "${config.env.base_url}/rate_limit", methodType = HttpMethodType.GET)
@RequestTemplatePath(path = "api/github/rate_limit/_get/rq.json")
@ResponseTemplatePath(path = "api/github/rate_limit/_get/rs.json")
@PropertiesPath(path = "api/github/rate_limit/rate_limit.properties")
public class GetRateLimitMethod extends AbstractApiMethodV2 {
}

