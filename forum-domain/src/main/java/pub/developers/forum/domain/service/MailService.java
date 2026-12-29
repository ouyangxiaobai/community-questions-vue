package pub.developers.forum.domain.service;

import pub.developers.forum.domain.entity.Message;

/**
 * @author xxx
 * @create 2022/04/7
 * @desc
 **/
public interface MailService {

    void sendHtml(Message mailMessage);

    void sendText(Message mailMessage);

}
