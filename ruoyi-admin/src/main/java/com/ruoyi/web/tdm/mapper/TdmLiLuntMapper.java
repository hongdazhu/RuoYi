package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmLiLunt;

/**
 * 色谱速率理论Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmLiLuntMapper 
{
    /**
     * 查询色谱速率理论
     * 
     * @param id 色谱速率理论主键
     * @return 色谱速率理论
     */
    public TdmLiLunt selectTdmLiLuntById(Long id);

    /**
     * 查询色谱速率理论列表
     * 
     * @param tdmLiLunt 色谱速率理论
     * @return 色谱速率理论集合
     */
    public List<TdmLiLunt> selectTdmLiLuntList(TdmLiLunt tdmLiLunt);

    /**
     * 新增色谱速率理论
     * 
     * @param tdmLiLunt 色谱速率理论
     * @return 结果
     */
    public int insertTdmLiLunt(TdmLiLunt tdmLiLunt);

    /**
     * 修改色谱速率理论
     * 
     * @param tdmLiLunt 色谱速率理论
     * @return 结果
     */
    public int updateTdmLiLunt(TdmLiLunt tdmLiLunt);

    /**
     * 删除色谱速率理论
     * 
     * @param id 色谱速率理论主键
     * @return 结果
     */
    public int deleteTdmLiLuntById(Long id);

    /**
     * 批量删除色谱速率理论
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmLiLuntByIds(Long[] ids);
}
