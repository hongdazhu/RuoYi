package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhongYaoFangJi;

/**
 * 中药方剂Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmZhongYaoFangJiMapper 
{
    /**
     * 查询中药方剂
     * 
     * @param id 中药方剂主键
     * @return 中药方剂
     */
    public TdmZhongYaoFangJi selectTdmZhongYaoFangJiById(Long id);

    /**
     * 查询中药方剂列表
     * 
     * @param tdmZhongYaoFangJi 中药方剂
     * @return 中药方剂集合
     */
    public List<TdmZhongYaoFangJi> selectTdmZhongYaoFangJiList(TdmZhongYaoFangJi tdmZhongYaoFangJi);

    /**
     * 新增中药方剂
     * 
     * @param tdmZhongYaoFangJi 中药方剂
     * @return 结果
     */
    public int insertTdmZhongYaoFangJi(TdmZhongYaoFangJi tdmZhongYaoFangJi);

    /**
     * 修改中药方剂
     * 
     * @param tdmZhongYaoFangJi 中药方剂
     * @return 结果
     */
    public int updateTdmZhongYaoFangJi(TdmZhongYaoFangJi tdmZhongYaoFangJi);

    /**
     * 删除中药方剂
     * 
     * @param id 中药方剂主键
     * @return 结果
     */
    public int deleteTdmZhongYaoFangJiById(Long id);

    /**
     * 批量删除中药方剂
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmZhongYaoFangJiByIds(Long[] ids);
}
