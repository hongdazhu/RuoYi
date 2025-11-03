package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmFdaMapper;
import com.ruoyi.web.admin.domain.TdmFda;
import com.ruoyi.web.admin.service.ITdmFdaService;

/**
 * FDA数据库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmFdaServiceImpl implements ITdmFdaService 
{
    @Autowired
    private TdmFdaMapper tdmFdaMapper;

    /**
     * 查询FDA数据库管理
     * 
     * @param id FDA数据库管理主键
     * @return FDA数据库管理
     */
    @Override
    public TdmFda selectTdmFdaById(Long id)
    {
        return tdmFdaMapper.selectTdmFdaById(id);
    }

    /**
     * 查询FDA数据库管理列表
     * 
     * @param tdmFda FDA数据库管理
     * @return FDA数据库管理
     */
    @Override
    public List<TdmFda> selectTdmFdaList(TdmFda tdmFda)
    {
        return tdmFdaMapper.selectTdmFdaList(tdmFda);
    }

    /**
     * 新增FDA数据库管理
     * 
     * @param tdmFda FDA数据库管理
     * @return 结果
     */
    @Override
    public int insertTdmFda(TdmFda tdmFda)
    {
        tdmFda.setCreateTime(DateUtils.getNowDate());
        return tdmFdaMapper.insertTdmFda(tdmFda);
    }

    /**
     * 修改FDA数据库管理
     * 
     * @param tdmFda FDA数据库管理
     * @return 结果
     */
    @Override
    public int updateTdmFda(TdmFda tdmFda)
    {
        tdmFda.setUpdateTime(DateUtils.getNowDate());
        return tdmFdaMapper.updateTdmFda(tdmFda);
    }

    /**
     * 批量删除FDA数据库管理
     * 
     * @param ids 需要删除的FDA数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmFdaByIds(Long[] ids)
    {
        return tdmFdaMapper.deleteTdmFdaByIds(ids);
    }

    /**
     * 删除FDA数据库管理信息
     * 
     * @param id FDA数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmFdaById(Long id)
    {
        return tdmFdaMapper.deleteTdmFdaById(id);
    }
}
