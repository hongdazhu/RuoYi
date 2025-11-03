package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmCasMapper;
import com.ruoyi.web.admin.domain.TdmCas;
import com.ruoyi.web.admin.service.ITdmCasService;

/**
 * CAS数据库管理Service业务层处理
 * 
 * @author ly
 * @date 2022-03-10
 */
@Service
public class TdmCasServiceImpl implements ITdmCasService 
{
    @Autowired
    private TdmCasMapper tdmCasMapper;

    /**
     * 查询CAS数据库管理
     * 
     * @param id CAS数据库管理主键
     * @return CAS数据库管理
     */
    @Override
    public TdmCas selectTdmCasById(Long id)
    {
        return tdmCasMapper.selectTdmCasById(id);
    }

    /**
     * 查询CAS数据库管理列表
     * 
     * @param tdmCas CAS数据库管理
     * @return CAS数据库管理
     */
    @Override
    public List<TdmCas> selectTdmCasList(TdmCas tdmCas)
    {
        return tdmCasMapper.selectTdmCasList(tdmCas);
    }

    /**
     * 新增CAS数据库管理
     * 
     * @param tdmCas CAS数据库管理
     * @return 结果
     */
    @Override
    public int insertTdmCas(TdmCas tdmCas)
    {
        tdmCas.setCreateTime(DateUtils.getNowDate());
        return tdmCasMapper.insertTdmCas(tdmCas);
    }

    /**
     * 修改CAS数据库管理
     * 
     * @param tdmCas CAS数据库管理
     * @return 结果
     */
    @Override
    public int updateTdmCas(TdmCas tdmCas)
    {
        tdmCas.setUpdateTime(DateUtils.getNowDate());
        return tdmCasMapper.updateTdmCas(tdmCas);
    }

    /**
     * 批量删除CAS数据库管理
     * 
     * @param ids 需要删除的CAS数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmCasByIds(Long[] ids)
    {
        return tdmCasMapper.deleteTdmCasByIds(ids);
    }

    /**
     * 删除CAS数据库管理信息
     * 
     * @param id CAS数据库管理主键
     * @return 结果
     */
    @Override
    public int deleteTdmCasById(Long id)
    {
        return tdmCasMapper.deleteTdmCasById(id);
    }
}
