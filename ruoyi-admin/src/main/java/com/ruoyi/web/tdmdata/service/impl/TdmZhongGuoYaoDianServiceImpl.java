package com.ruoyi.web.tdmdata.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdmdata.mapper.TdmZhongGuoYaoDianMapper;
import com.ruoyi.web.tdmdata.domain.TdmZhongGuoYaoDian;
import com.ruoyi.web.tdmdata.service.ITdmZhongGuoYaoDianService;

/**
 * 中国药典数据库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-14
 */
@Service
public class TdmZhongGuoYaoDianServiceImpl implements ITdmZhongGuoYaoDianService 
{
    @Autowired
    private TdmZhongGuoYaoDianMapper tdmZhongGuoYaoDianMapper;

    /**
     * 查询中国药典数据库管理
     * 
     * @param id 中国药典数据库管理主键
     * @return 中国药典数据库管理
     */
    @Override
    public TdmZhongGuoYaoDian selectTdmZhongGuoYaoDianById(Long id)
    {
        return tdmZhongGuoYaoDianMapper.selectTdmZhongGuoYaoDianById(id);
    }

    /**
     * 查询中国药典数据库管理列表
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 中国药典数据库管理
     */
    @Override
    public List<TdmZhongGuoYaoDian> selectTdmZhongGuoYaoDianList(TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        return tdmZhongGuoYaoDianMapper.selectTdmZhongGuoYaoDianList(tdmZhongGuoYaoDian);
    }

    /**
     * 新增中国药典数据库管理
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 结果
     */
    @Override
    public int insertTdmZhongGuoYaoDian(TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        tdmZhongGuoYaoDian.setCreateTime(DateUtils.getNowDate());
        return tdmZhongGuoYaoDianMapper.insertTdmZhongGuoYaoDian(tdmZhongGuoYaoDian);
    }

    /**
     * 修改中国药典数据库管理
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 结果
     */
    @Override
    public int updateTdmZhongGuoYaoDian(TdmZhongGuoYaoDian tdmZhongGuoYaoDian)
    {
        tdmZhongGuoYaoDian.setUpdateTime(DateUtils.getNowDate());
        return tdmZhongGuoYaoDianMapper.updateTdmZhongGuoYaoDian(tdmZhongGuoYaoDian);
    }

    /**
     * 批量删除中国药典数据库管理
     * 
     * @param ids 需要删除的中国药典数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongGuoYaoDianByIds(Long[] ids)
    {
        return tdmZhongGuoYaoDianMapper.deleteTdmZhongGuoYaoDianByIds(ids);
    }

    /**
     * 删除中国药典数据库管理信息
     * 
     * @param id 中国药典数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmZhongGuoYaoDianById(Long id)
    {
        return tdmZhongGuoYaoDianMapper.deleteTdmZhongGuoYaoDianById(id);
    }
}
