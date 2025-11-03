package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmLiLun;

/**
 * 塔板理论Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmLiLunMapper 
{
    /**
     * 查询塔板理论
     * 
     * @param id 塔板理论主键
     * @return 塔板理论
     */
    public TdmLiLun selectTdmLiLunById(Long id);

    /**
     * 查询塔板理论列表
     * 
     * @param tdmLiLun 塔板理论
     * @return 塔板理论集合
     */
    public List<TdmLiLun> selectTdmLiLunList(TdmLiLun tdmLiLun);

    /**
     * 新增塔板理论
     * 
     * @param tdmLiLun 塔板理论
     * @return 结果
     */
    public int insertTdmLiLun(TdmLiLun tdmLiLun);

    /**
     * 修改塔板理论
     * 
     * @param tdmLiLun 塔板理论
     * @return 结果
     */
    public int updateTdmLiLun(TdmLiLun tdmLiLun);

    /**
     * 删除塔板理论
     * 
     * @param id 塔板理论主键
     * @return 结果
     */
    public int deleteTdmLiLunById(Long id);

    /**
     * 批量删除塔板理论
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmLiLunByIds(Long[] ids);
}
