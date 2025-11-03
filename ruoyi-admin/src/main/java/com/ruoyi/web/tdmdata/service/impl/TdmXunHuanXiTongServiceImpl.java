package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmXunHuanXiTongMapper;
import com.ruoyi.web.tdmdata.domain.TdmXunHuanXiTong;
import com.ruoyi.web.tdmdata.service.ITdmXunHuanXiTongService;

/**
 * ID-05 -21 -33 循环系统药物Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmXunHuanXiTongServiceImpl implements ITdmXunHuanXiTongService 
{
    @Autowired
    private TdmXunHuanXiTongMapper tdmXunHuanXiTongMapper;

    /**
     * 查询ID-05 -21 -33 循环系统药物
     * 
     * @param id ID-05 -21 -33 循环系统药物主键
     * @return ID-05 -21 -33 循环系统药物
     */
    @Override
    public TdmXunHuanXiTong selectTdmXunHuanXiTongById(Long id)
    {
        return tdmXunHuanXiTongMapper.selectTdmXunHuanXiTongById(id);
    }

    /**
     * 查询ID-05 -21 -33 循环系统药物列表
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return ID-05 -21 -33 循环系统药物
     */
    @Override
    public List<TdmXunHuanXiTong> selectTdmXunHuanXiTongList(TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        return tdmXunHuanXiTongMapper.selectTdmXunHuanXiTongList(tdmXunHuanXiTong);
    }

    /**
     * 新增ID-05 -21 -33 循环系统药物
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return 结果
     */
    @Override
    public int insertTdmXunHuanXiTong(TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        tdmXunHuanXiTong.setCreateTime(DateUtils.getNowDate());
        return tdmXunHuanXiTongMapper.insertTdmXunHuanXiTong(tdmXunHuanXiTong);
    }

    /**
     * 修改ID-05 -21 -33 循环系统药物
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return 结果
     */
    @Override
    public int updateTdmXunHuanXiTong(TdmXunHuanXiTong tdmXunHuanXiTong)
    {
        tdmXunHuanXiTong.setUpdateTime(DateUtils.getNowDate());
        return tdmXunHuanXiTongMapper.updateTdmXunHuanXiTong(tdmXunHuanXiTong);
    }

    /**
     * 批量删除ID-05 -21 -33 循环系统药物
     * 
     * @param ids 需要删除的ID-05 -21 -33 循环系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmXunHuanXiTongByIds(Long[] ids)
    {
        return tdmXunHuanXiTongMapper.deleteTdmXunHuanXiTongByIds(ids);
    }

    /**
     * 删除ID-05 -21 -33 循环系统药物信息
     * 
     * @param id ID-05 -21 -33 循环系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmXunHuanXiTongById(Long id)
    {
        return tdmXunHuanXiTongMapper.deleteTdmXunHuanXiTongById(id);
    }
}
