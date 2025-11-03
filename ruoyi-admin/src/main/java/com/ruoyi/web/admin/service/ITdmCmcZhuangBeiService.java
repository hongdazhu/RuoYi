package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCmcZhuangBei;

/**
 * CMC装备Service接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmCmcZhuangBeiService 
{
    /**
     * 查询CMC装备
     * 
     * @param id CMC装备主键
     * @return CMC装备
     */
    public TdmCmcZhuangBei selectTdmCmcZhuangBeiById(Long id);

    /**
     * 查询CMC装备列表
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return CMC装备集合
     */
    public List<TdmCmcZhuangBei> selectTdmCmcZhuangBeiList(TdmCmcZhuangBei tdmCmcZhuangBei);

    /**
     * 新增CMC装备
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return 结果
     */
    public int insertTdmCmcZhuangBei(TdmCmcZhuangBei tdmCmcZhuangBei);

    /**
     * 修改CMC装备
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return 结果
     */
    public int updateTdmCmcZhuangBei(TdmCmcZhuangBei tdmCmcZhuangBei);

    /**
     * 批量删除CMC装备
     * 
     * @param ids 需要删除的CMC装备主键集合
     * @return 结果
     */
    public int deleteTdmCmcZhuangBeiByIds(Long[] ids);

    /**
     * 删除CMC装备信息
     * 
     * @param id CMC装备主键
     * @return 结果
     */
    public int deleteTdmCmcZhuangBeiById(Long id);
}
