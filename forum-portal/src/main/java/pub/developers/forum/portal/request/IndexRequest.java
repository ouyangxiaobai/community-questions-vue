package pub.developers.forum.portal.request;

import lombok.Data;

/**
 * @author xxx
 * @create 2020/10/24
 * @desc
 **/
@Data
public class IndexRequest extends BasePageRequest {

    private String type;

    private String toast;

    private String token;
}
