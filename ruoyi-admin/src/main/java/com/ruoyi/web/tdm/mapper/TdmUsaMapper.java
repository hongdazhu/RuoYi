package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmUsa;

/**
 * -31美国化学文摘网络版Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmUsaMapper 
{
    /**
     * 查询-31美国化学文摘网络版
     * 
     * @param id -31美国化学文摘网络版主键
     * @return -31美国化学文摘网络版
     */
    public TdmUsa selectTdmUsaById(Long id);

    /**
     * 查询-31美国化学文摘网络版列表
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return -31美国化学文摘网络版集合
     */
    public List<TdmUsa> selectTdmUsaList(TdmUsa tdmUsa);

    /**
     * 新增-31美国化学文摘网络版
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return 结果
     */
    public int insertTdmUsa(TdmUsa tdmUsa);

    /**
     * 修改-31美国化学文摘网络版
     * 
     * @param tdmUsa -31美国化学文摘网络版
     * @return 结果
     */
    public int updateTdmUsa(TdmUsa tdmUsa);

    /**
     * 删除-31美国化学文摘网络版
     * 
     * @param id -31美国化学文摘网络版主键
     * @return 结果
     */
    public int deleteTdmUsaById(Long id);

    /**
     * 批量删除-31美国化学文摘网络版
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmUsaByIds(Long[] ids);
}
