package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmZhongShuShenJingMapper;
import com.ruoyi.web.tdmdata.domain.TdmZhongShuShenJing;
import com.ruoyi.web.tdmdata.service.ITdmZhongShuShenJingService;

/**
 * ID-05 -21 31 中枢神经系统药物Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmZhongShuShenJingServiceImpl implements ITdmZhongShuShenJingService 
{
    @Autowired
    private TdmZhongShuShenJingMapper tdmZhongShuShenJingMapper;

    /**
     * 查询ID-05 -21 31 中枢神经系统药物
     * 
     * @param id ID-05 -21 31 中枢神经系统药物主键
     * @return ID-05 -21 31 中枢神经系统药物
     */
    @Override
    public TdmZhongShuShenJing selectTdmZhongShuShenJingById(Long id)
    {
        return tdmZhongShuShenJingMapper.selectTdmZhongShuShenJingById(id);
    }

    /**
     * 查询ID-05 -21 31 中枢神经系统药物列表
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return ID-05 -21 31 中枢神经系统药物
     */
    @Override
    public List<TdmZhongShuShenJing> selectTdmZhongShuShenJingList(TdmZhongShuShenJing tdmZhongShuShenJing)
    {
        return tdmZhongShuShenJingMapper.selectTdmZhongShuShenJingList(tdmZhongShuShenJing);
    }

    /**
     * 新增ID-05 -21 31 中枢神经系统药物
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return 结果
     */
    @Override
    public int insertTdmZhongShuShenJing(TdmZhongShuShenJing tdmZhongShuShenJing)
    {
        tdmZhongShuShenJing.setCreateTime(DateUtils.getNowDate());
        return tdmZhongShuShenJingMapper.insertTdmZhongShuShenJing(tdmZhongShuShenJing);
    }

    /**
     * 修改ID-05 -21 31 中枢神经系统药物
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return 结果
     */
    @Override
    public int updateTdmZhongShuShenJing(TdmZhongShuShenJing tdmZhongShuShenJing)
    {
        tdmZhongShuShenJing.setUpdateTime(DateUtils.getNowDate());
        return tdmZhongShuShenJingMapper.updateTdmZhongShuShenJing(tdmZhongShuShenJing);
    }

    /**
     * 批量删除ID-05 -21 31 中枢神经系统药物
     * 
     * @param ids 需要删除的ID-05 -21 31 中枢神经系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongShuShenJingByIds(Long[] ids)
    {
        return tdmZhongShuShenJingMapper.deleteTdmZhongShuShenJingByIds(ids);
    }

    /**
     * 删除ID-05 -21 31 中枢神经系统药物信息
     * 
     * @param id ID-05 -21 31 中枢神经系统药物主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongShuShenJingById(Long id)
    {
        return tdmZhongShuShenJingMapper.deleteTdmZhongShuShenJingById(id);
    }
}
