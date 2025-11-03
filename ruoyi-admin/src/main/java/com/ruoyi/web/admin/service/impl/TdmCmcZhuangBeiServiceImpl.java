package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmCmcZhuangBeiMapper;
import com.ruoyi.web.admin.domain.TdmCmcZhuangBei;
import com.ruoyi.web.admin.service.ITdmCmcZhuangBeiService;

/**
 * CMC装备Service业务层处理
 * 
 * @author ly
 * @date 2022-03-10
 */
@Service
public class TdmCmcZhuangBeiServiceImpl implements ITdmCmcZhuangBeiService 
{
    @Autowired
    private TdmCmcZhuangBeiMapper tdmCmcZhuangBeiMapper;

    /**
     * 查询CMC装备
     * 
     * @param id CMC装备主键
     * @return CMC装备
     */
    @Override
    public TdmCmcZhuangBei selectTdmCmcZhuangBeiById(Long id)
    {
        return tdmCmcZhuangBeiMapper.selectTdmCmcZhuangBeiById(id);
    }

    /**
     * 查询CMC装备列表
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return CMC装备
     */
    @Override
    public List<TdmCmcZhuangBei> selectTdmCmcZhuangBeiList(TdmCmcZhuangBei tdmCmcZhuangBei)
    {
        return tdmCmcZhuangBeiMapper.selectTdmCmcZhuangBeiList(tdmCmcZhuangBei);
    }

    /**
     * 新增CMC装备
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return 结果
     */
    @Override
    public int insertTdmCmcZhuangBei(TdmCmcZhuangBei tdmCmcZhuangBei)
    {
        tdmCmcZhuangBei.setCreateTime(DateUtils.getNowDate());
        return tdmCmcZhuangBeiMapper.insertTdmCmcZhuangBei(tdmCmcZhuangBei);
    }

    /**
     * 修改CMC装备
     * 
     * @param tdmCmcZhuangBei CMC装备
     * @return 结果
     */
    @Override
    public int updateTdmCmcZhuangBei(TdmCmcZhuangBei tdmCmcZhuangBei)
    {
        tdmCmcZhuangBei.setUpdateTime(DateUtils.getNowDate());
        return tdmCmcZhuangBeiMapper.updateTdmCmcZhuangBei(tdmCmcZhuangBei);
    }

    /**
     * 批量删除CMC装备
     * 
     * @param ids 需要删除的CMC装备主键
     * @return 结果
     */
    @Override
    public int deleteTdmCmcZhuangBeiByIds(Long[] ids)
    {
        return tdmCmcZhuangBeiMapper.deleteTdmCmcZhuangBeiByIds(ids);
    }

    /**
     * 删除CMC装备信息
     * 
     * @param id CMC装备主键
     * @return 结果
     */
    @Override
    public int deleteTdmCmcZhuangBeiById(Long id)
    {
        return tdmCmcZhuangBeiMapper.deleteTdmCmcZhuangBeiById(id);
    }
}
