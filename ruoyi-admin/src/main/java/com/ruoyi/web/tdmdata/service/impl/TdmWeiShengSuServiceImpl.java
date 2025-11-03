package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmWeiShengSuMapper;
import com.ruoyi.web.tdmdata.domain.TdmWeiShengSu;
import com.ruoyi.web.tdmdata.service.ITdmWeiShengSuService;

/**
 * ID-05 -21 -311 维生素Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmWeiShengSuServiceImpl implements ITdmWeiShengSuService 
{
    @Autowired
    private TdmWeiShengSuMapper tdmWeiShengSuMapper;

    /**
     * 查询ID-05 -21 -311 维生素
     * 
     * @param id ID-05 -21 -311 维生素主键
     * @return ID-05 -21 -311 维生素
     */
    @Override
    public TdmWeiShengSu selectTdmWeiShengSuById(Long id)
    {
        return tdmWeiShengSuMapper.selectTdmWeiShengSuById(id);
    }

    /**
     * 查询ID-05 -21 -311 维生素列表
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return ID-05 -21 -311 维生素
     */
    @Override
    public List<TdmWeiShengSu> selectTdmWeiShengSuList(TdmWeiShengSu tdmWeiShengSu)
    {
        return tdmWeiShengSuMapper.selectTdmWeiShengSuList(tdmWeiShengSu);
    }

    /**
     * 新增ID-05 -21 -311 维生素
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return 结果
     */
    @Override
    public int insertTdmWeiShengSu(TdmWeiShengSu tdmWeiShengSu)
    {
        tdmWeiShengSu.setCreateTime(DateUtils.getNowDate());
        return tdmWeiShengSuMapper.insertTdmWeiShengSu(tdmWeiShengSu);
    }

    /**
     * 修改ID-05 -21 -311 维生素
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return 结果
     */
    @Override
    public int updateTdmWeiShengSu(TdmWeiShengSu tdmWeiShengSu)
    {
        tdmWeiShengSu.setUpdateTime(DateUtils.getNowDate());
        return tdmWeiShengSuMapper.updateTdmWeiShengSu(tdmWeiShengSu);
    }

    /**
     * 批量删除ID-05 -21 -311 维生素
     * 
     * @param ids 需要删除的ID-05 -21 -311 维生素主键
     * @return 结果
     */
    @Override
    public int deleteTdmWeiShengSuByIds(Long[] ids)
    {
        return tdmWeiShengSuMapper.deleteTdmWeiShengSuByIds(ids);
    }

    /**
     * 删除ID-05 -21 -311 维生素信息
     * 
     * @param id ID-05 -21 -311 维生素主键
     * @return 结果
     */
    @Override
    public int deleteTdmWeiShengSuById(Long id)
    {
        return tdmWeiShengSuMapper.deleteTdmWeiShengSuById(id);
    }
}
