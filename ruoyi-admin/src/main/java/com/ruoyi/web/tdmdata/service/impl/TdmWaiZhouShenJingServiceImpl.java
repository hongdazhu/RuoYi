package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmWaiZhouShenJingMapper;
import com.ruoyi.web.tdmdata.domain.TdmWaiZhouShenJing;
import com.ruoyi.web.tdmdata.service.ITdmWaiZhouShenJingService;

/**
 * ID-05 -21 -32 外周神经系统药物Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmWaiZhouShenJingServiceImpl implements ITdmWaiZhouShenJingService 
{
    @Autowired
    private TdmWaiZhouShenJingMapper tdmWaiZhouShenJingMapper;

    /**
     * 查询ID-05 -21 -32 外周神经系统药物
     * 
     * @param id ID-05 -21 -32 外周神经系统药物主键
     * @return ID-05 -21 -32 外周神经系统药物
     */
    @Override
    public TdmWaiZhouShenJing selectTdmWaiZhouShenJingById(Long id)
    {
        return tdmWaiZhouShenJingMapper.selectTdmWaiZhouShenJingById(id);
    }

    /**
     * 查询ID-05 -21 -32 外周神经系统药物列表
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return ID-05 -21 -32 外周神经系统药物
     */
    @Override
    public List<TdmWaiZhouShenJing> selectTdmWaiZhouShenJingList(TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        return tdmWaiZhouShenJingMapper.selectTdmWaiZhouShenJingList(tdmWaiZhouShenJing);
    }

    /**
     * 新增ID-05 -21 -32 外周神经系统药物
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return 结果
     */
    @Override
    public int insertTdmWaiZhouShenJing(TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        tdmWaiZhouShenJing.setCreateTime(DateUtils.getNowDate());
        return tdmWaiZhouShenJingMapper.insertTdmWaiZhouShenJing(tdmWaiZhouShenJing);
    }

    /**
     * 修改ID-05 -21 -32 外周神经系统药物
     * 
     * @param tdmWaiZhouShenJing ID-05 -21 -32 外周神经系统药物
     * @return 结果
     */
    @Override
    public int updateTdmWaiZhouShenJing(TdmWaiZhouShenJing tdmWaiZhouShenJing)
    {
        tdmWaiZhouShenJing.setUpdateTime(DateUtils.getNowDate());
        return tdmWaiZhouShenJingMapper.updateTdmWaiZhouShenJing(tdmWaiZhouShenJing);
    }

    /**
     * 批量删除ID-05 -21 -32 外周神经系统药物
     * 
     * @param ids 需要删除的ID-05 -21 -32 外周神经系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmWaiZhouShenJingByIds(Long[] ids)
    {
        return tdmWaiZhouShenJingMapper.deleteTdmWaiZhouShenJingByIds(ids);
    }

    /**
     * 删除ID-05 -21 -32 外周神经系统药物信息
     * 
     * @param id ID-05 -21 -32 外周神经系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmWaiZhouShenJingById(Long id)
    {
        return tdmWaiZhouShenJingMapper.deleteTdmWaiZhouShenJingById(id);
    }
}
