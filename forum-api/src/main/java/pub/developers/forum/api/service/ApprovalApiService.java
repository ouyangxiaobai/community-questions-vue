package pub.developers.forum.api.service;

import pub.developers.forum.api.model.ResultModel;

/**
 * @author xxx
 * @create 2022/04/1
 * @desc
 **/
public interface ApprovalApiService {

    ResultModel<Long> create(Long postsId);

    ResultModel<Long> delete(Long postsId);

    ResultModel<Boolean> hasApproval(Long postsId);

}
