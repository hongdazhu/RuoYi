package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.web.admin.domain.TdmBaoJianPin;
import com.ruoyi.web.admin.mapper.TdmBaoJianPinMapper;
import com.ruoyi.web.admin.service.ITdmBaoJianPinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * ID-08 保健品数据库Service业务层处理
 * 
 * @author ly
 * @date 2022-03-08
 */
@Service
public class TdmBaoJianPinServiceImpl implements ITdmBaoJianPinService
{
    @Autowired
    private TdmBaoJianPinMapper tdmBaoJianPinMapper;

    /**
     * 查询ID-08 保健品数据库
     * 
     * @param id ID-08 保健品数据库主键
     * @return ID-08 保健品数据库
     */
    @Override
    public TdmBaoJianPin selectTdmBaoJianPinById(Long id)
    {
        return tdmBaoJianPinMapper.selectTdmBaoJianPinById(id);
    }

    /**
     * 查询ID-08 保健品数据库列表
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return ID-08 保健品数据库
     */
    @Override
    public List<TdmBaoJianPin> selectTdmBaoJianPinList(TdmBaoJianPin tdmBaoJianPin)
    {
        return tdmBaoJianPinMapper.selectTdmBaoJianPinList(tdmBaoJianPin);
    }

    /**
     * 新增ID-08 保健品数据库
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return 结果
     */
    @Override
    public int insertTdmBaoJianPin(TdmBaoJianPin tdmBaoJianPin)
    {
        tdmBaoJianPin.setCreateTime(DateUtils.getNowDate());
        return tdmBaoJianPinMapper.insertTdmBaoJianPin(tdmBaoJianPin);
    }

    /**
     * 修改ID-08 保健品数据库
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return 结果
     */
    @Override
    public int updateTdmBaoJianPin(TdmBaoJianPin tdmBaoJianPin)
    {
        tdmBaoJianPin.setUpdateTime(DateUtils.getNowDate());
        return tdmBaoJianPinMapper.updateTdmBaoJianPin(tdmBaoJianPin);
    }

    /**
     * 批量删除ID-08 保健品数据库
     * 
     * @param ids 需要删除的ID-08 保健品数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmBaoJianPinByIds(Long[] ids)
    {
        return tdmBaoJianPinMapper.deleteTdmBaoJianPinByIds(ids);
    }

    /**
     * 删除ID-08 保健品数据库信息
     * 
     * @param id ID-08 保健品数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmBaoJianPinById(Long id)
    {
        return tdmBaoJianPinMapper.deleteTdmBaoJianPinById(id);
    }

    @Override
    public int examine(TdmBaoJianPin tdmBaoJianPin) {
//        tdmBaoJianPin.getId(),tdmBaoJianPin.getShenHe(),tdmBaoJianPin.getPinZhong()
        return tdmBaoJianPinMapper.examine(tdmBaoJianPin);
    }
}
