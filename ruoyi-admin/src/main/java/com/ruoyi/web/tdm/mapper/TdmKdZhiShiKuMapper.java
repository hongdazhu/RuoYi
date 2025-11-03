package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKdZhiShiKu;

/**
 * KD值知识库管理Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmKdZhiShiKuMapper 
{
    /**
     * 查询KD值知识库管理
     * 
     * @param id KD值知识库管理主键
     * @return KD值知识库管理
     */
    public TdmKdZhiShiKu selectTdmKdZhiShiKuById(Long id);

    /**
     * 查询KD值知识库管理列表
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return KD值知识库管理集合
     */
    public List<TdmKdZhiShiKu> selectTdmKdZhiShiKuList(TdmKdZhiShiKu tdmKdZhiShiKu);

    /**
     * 新增KD值知识库管理
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return 结果
     */
    public int insertTdmKdZhiShiKu(TdmKdZhiShiKu tdmKdZhiShiKu);

    /**
     * 修改KD值知识库管理
     * 
     * @param tdmKdZhiShiKu KD值知识库管理
     * @return 结果
     */
    public int updateTdmKdZhiShiKu(TdmKdZhiShiKu tdmKdZhiShiKu);

    /**
     * 删除KD值知识库管理
     * 
     * @param id KD值知识库管理主键
     * @return 结果
     */
    public int deleteTdmKdZhiShiKuById(Long id);

    /**
     * 批量删除KD值知识库管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmKdZhiShiKuByIds(Long[] ids);
}
