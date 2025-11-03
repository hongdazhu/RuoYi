package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmYaoDianShouLuMapper;
import com.ruoyi.web.tdmdata.domain.TdmYaoDianShouLu;
import com.ruoyi.web.tdmdata.service.ITdmYaoDianShouLuService;

/**
 * ID-04 -21 -31 药典收录Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmYaoDianShouLuServiceImpl implements ITdmYaoDianShouLuService 
{
    @Autowired
    private TdmYaoDianShouLuMapper tdmYaoDianShouLuMapper;

    /**
     * 查询ID-04 -21 -31 药典收录
     * 
     * @param id ID-04 -21 -31 药典收录主键
     * @return ID-04 -21 -31 药典收录
     */
    @Override
    public TdmYaoDianShouLu selectTdmYaoDianShouLuById(Long id)
    {
        return tdmYaoDianShouLuMapper.selectTdmYaoDianShouLuById(id);
    }

    /**
     * 查询ID-04 -21 -31 药典收录列表
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return ID-04 -21 -31 药典收录
     */
    @Override
    public List<TdmYaoDianShouLu> selectTdmYaoDianShouLuList(TdmYaoDianShouLu tdmYaoDianShouLu)
    {
        return tdmYaoDianShouLuMapper.selectTdmYaoDianShouLuList(tdmYaoDianShouLu);
    }

    /**
     * 新增ID-04 -21 -31 药典收录
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return 结果
     */
    @Override
    public int insertTdmYaoDianShouLu(TdmYaoDianShouLu tdmYaoDianShouLu)
    {
        tdmYaoDianShouLu.setCreateTime(DateUtils.getNowDate());
        return tdmYaoDianShouLuMapper.insertTdmYaoDianShouLu(tdmYaoDianShouLu);
    }

    /**
     * 修改ID-04 -21 -31 药典收录
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return 结果
     */
    @Override
    public int updateTdmYaoDianShouLu(TdmYaoDianShouLu tdmYaoDianShouLu)
    {
        tdmYaoDianShouLu.setUpdateTime(DateUtils.getNowDate());
        return tdmYaoDianShouLuMapper.updateTdmYaoDianShouLu(tdmYaoDianShouLu);
    }

    /**
     * 批量删除ID-04 -21 -31 药典收录
     * 
     * @param ids 需要删除的ID-04 -21 -31 药典收录主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoDianShouLuByIds(Long[] ids)
    {
        return tdmYaoDianShouLuMapper.deleteTdmYaoDianShouLuByIds(ids);
    }

    /**
     * 删除ID-04 -21 -31 药典收录信息
     * 
     * @param id ID-04 -21 -31 药典收录主键
     * @return 结果
     */
    @Override
    public int deleteTdmYaoDianShouLuById(Long id)
    {
        return tdmYaoDianShouLuMapper.deleteTdmYaoDianShouLuById(id);
    }
}
