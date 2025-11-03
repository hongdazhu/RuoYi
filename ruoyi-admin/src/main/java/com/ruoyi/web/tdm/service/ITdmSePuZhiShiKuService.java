package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmSePuZhiShiKu;

/**
 * 色谱知识库管理Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmSePuZhiShiKuService 
{
    /**
     * 查询色谱知识库管理
     * 
     * @param id 色谱知识库管理主键
     * @return 色谱知识库管理
     */
    public TdmSePuZhiShiKu selectTdmSePuZhiShiKuById(Long id);

    /**
     * 查询色谱知识库管理列表
     * 
     * @param tdmSePuZhiShiKu 色谱知识库管理
     * @return 色谱知识库管理集合
     */
    public List<TdmSePuZhiShiKu> selectTdmSePuZhiShiKuList(TdmSePuZhiShiKu tdmSePuZhiShiKu);

    /**
     * 新增色谱知识库管理
     * 
     * @param tdmSePuZhiShiKu 色谱知识库管理
     * @return 结果
     */
    public int insertTdmSePuZhiShiKu(TdmSePuZhiShiKu tdmSePuZhiShiKu);

    /**
     * 修改色谱知识库管理
     * 
     * @param tdmSePuZhiShiKu 色谱知识库管理
     * @return 结果
     */
    public int updateTdmSePuZhiShiKu(TdmSePuZhiShiKu tdmSePuZhiShiKu);

    /**
     * 批量删除色谱知识库管理
     * 
     * @param ids 需要删除的色谱知识库管理主键集合
     * @return 结果
     */
    public int deleteTdmSePuZhiShiKuByIds(Long[] ids);

    /**
     * 删除色谱知识库管理信息
     * 
     * @param id 色谱知识库管理主键
     * @return 结果
     */
    public int deleteTdmSePuZhiShiKuById(Long id);
}
