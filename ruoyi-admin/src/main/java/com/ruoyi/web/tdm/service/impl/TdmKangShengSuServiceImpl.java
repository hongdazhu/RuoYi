package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmKangShengSuMapper;
import com.ruoyi.web.tdm.domain.TdmKangShengSu;
import com.ruoyi.web.tdm.service.ITdmKangShengSuService;

/**
 * ID-05 -21 -37 抗生素Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmKangShengSuServiceImpl implements ITdmKangShengSuService 
{
    @Autowired
    private TdmKangShengSuMapper tdmKangShengSuMapper;

    /**
     * 查询ID-05 -21 -37 抗生素
     * 
     * @param id ID-05 -21 -37 抗生素主键
     * @return ID-05 -21 -37 抗生素
     */
    @Override
    public TdmKangShengSu selectTdmKangShengSuById(Long id)
    {
        return tdmKangShengSuMapper.selectTdmKangShengSuById(id);
    }

    /**
     * 查询ID-05 -21 -37 抗生素列表
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return ID-05 -21 -37 抗生素
     */
    @Override
    public List<TdmKangShengSu> selectTdmKangShengSuList(TdmKangShengSu tdmKangShengSu)
    {
        return tdmKangShengSuMapper.selectTdmKangShengSuList(tdmKangShengSu);
    }

    /**
     * 新增ID-05 -21 -37 抗生素
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return 结果
     */
    @Override
    public int insertTdmKangShengSu(TdmKangShengSu tdmKangShengSu)
    {
        tdmKangShengSu.setCreateTime(DateUtils.getNowDate());
        return tdmKangShengSuMapper.insertTdmKangShengSu(tdmKangShengSu);
    }

    /**
     * 修改ID-05 -21 -37 抗生素
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return 结果
     */
    @Override
    public int updateTdmKangShengSu(TdmKangShengSu tdmKangShengSu)
    {
        tdmKangShengSu.setUpdateTime(DateUtils.getNowDate());
        return tdmKangShengSuMapper.updateTdmKangShengSu(tdmKangShengSu);
    }

    /**
     * 批量删除ID-05 -21 -37 抗生素
     * 
     * @param ids 需要删除的ID-05 -21 -37 抗生素主键
     * @return 结果
     */
    @Override
    public int deleteTdmKangShengSuByIds(Long[] ids)
    {
        return tdmKangShengSuMapper.deleteTdmKangShengSuByIds(ids);
    }

    /**
     * 删除ID-05 -21 -37 抗生素信息
     * 
     * @param id ID-05 -21 -37 抗生素主键
     * @return 结果
     */
    @Override
    public int deleteTdmKangShengSuById(Long id)
    {
        return tdmKangShengSuMapper.deleteTdmKangShengSuById(id);
    }
}
