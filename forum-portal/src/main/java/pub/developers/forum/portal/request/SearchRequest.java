package pub.developers.forum.portal.request;

import lombok.Data;

/**
 * @author xxx
 * @create 2022/04/2
 * @desc
 **/
@Data
public class SearchRequest extends BasePageRequest {

    private String key;
}
