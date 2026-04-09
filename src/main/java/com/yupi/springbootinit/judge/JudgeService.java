package com.yupi.springbootinit.judge;

import com.yupi.springbootinit.model.entity.QuestionSubmit;
import com.yupi.springbootinit.model.vo.QuestionSubmitVO;
import com.yupi.springbootinit.model.vo.QuestionVO;

/**
 * 判题服务
 */
public interface JudgeService {

    /**
     * 判题
     * @param questionSubmitId
     * @return
     */
   QuestionSubmit doJudge(long questionSubmitId);

}
