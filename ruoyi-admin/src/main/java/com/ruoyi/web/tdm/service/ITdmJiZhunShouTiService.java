package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmJiZhunShouTi;

/**
 * ID-09 -23 基准受体Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmJiZhunShouTiService 
{
    /**
     * 查询ID-09 -23 基准受体
     * 
     * @param id ID-09 -23 基准受体主键
     * @return ID-09 -23 基准受体
     */
    public TdmJiZhunShouTi selectTdmJiZhunShouTiById(Long id);

    /**
     * 查询ID-09 -23 基准受体列表
     * 
     * @param tdmJiZhunShouTi ID-09 -23 基准受体
     * @return ID-09 -23 基准受体集合
     */
    public List<TdmJiZhunShouTi> selectTdmJiZhunShouTiList(TdmJiZhunShouTi tdmJiZhunShouTi);

    /**
     * 新增ID-09 -23 基准受体
     * 
     * @param tdmJiZhunShouTi ID-09 -23 基准受体
     * @return 结果
     */
    public int insertTdmJiZhunShouTi(TdmJiZhunShouTi tdmJiZhunShouTi);

    /**
     * 修改ID-09 -23 基准受体
     * 
     * @param tdmJiZhunShouTi ID-09 -23 基准受体
     * @return 结果
     */
    public int updateTdmJiZhunShouTi(TdmJiZhunShouTi tdmJiZhunShouTi);

    /**
     * 批量删除ID-09 -23 基准受体
     * 
     * @param ids 需要删除的ID-09 -23 基准受体主键集合
     * @return 结果
     */
    public int deleteTdmJiZhunShouTiByIds(Long[] ids);

    /**
     * 删除ID-09 -23 基准受体信息
     * 
     * @param id ID-09 -23 基准受体主键
     * @return 结果
     */
    public int deleteTdmJiZhunShouTiById(Long id);
}
