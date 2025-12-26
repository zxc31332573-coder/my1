package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.ChatEntity;
import com.cl.entity.view.ChatView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 客服聊天
 *
 * @author
 * @email
 * @date 2025-02-17 10:09:58
 */
public interface ChatService extends IService<ChatEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<ChatView> selectListView(Wrapper<ChatEntity> wrapper);

    ChatView selectView(@Param("ew") Wrapper<ChatEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<ChatEntity> wrapper);


}

