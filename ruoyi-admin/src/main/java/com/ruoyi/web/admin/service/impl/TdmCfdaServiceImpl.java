package com.ruoyi.web.admin.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.admin.mapper.TdmCfdaMapper;
import com.ruoyi.web.admin.domain.TdmCfda;
import com.ruoyi.web.admin.service.ITdmCfdaService;

/**
 * CFDA数据库Service业务层处理
 * 
 * @author ly
 * @date 2022-03-10
 */
@Service
public class TdmCfdaServiceImpl implements ITdmCfdaService 
{
    @Autowired
    private TdmCfdaMapper tdmCfdaMapper;

    /**
     * 查询CFDA数据库
     * 
     * @param id CFDA数据库主键
     * @return CFDA数据库
     */
    @Override
    public TdmCfda selectTdmCfdaById(Long id)
    {
        return tdmCfdaMapper.selectTdmCfdaById(id);
    }

    /**
     * 查询CFDA数据库列表
     * 
     * @param tdmCfda CFDA数据库
     * @return CFDA数据库
     */
    @Override
    public List<TdmCfda> selectTdmCfdaList(TdmCfda tdmCfda)
    {
        return tdmCfdaMapper.selectTdmCfdaList(tdmCfda);
    }

    /**
     * 新增CFDA数据库
     * 
     * @param tdmCfda CFDA数据库
     * @return 结果
     */
    @Override
    public int insertTdmCfda(TdmCfda tdmCfda)
    {
        tdmCfda.setCreateTime(DateUtils.getNowDate());
        return tdmCfdaMapper.insertTdmCfda(tdmCfda);
    }

    /**
     * 修改CFDA数据库
     * 
     * @param tdmCfda CFDA数据库
     * @return 结果
     */
    @Override
    public int updateTdmCfda(TdmCfda tdmCfda)
    {
        tdmCfda.setUpdateTime(DateUtils.getNowDate());
        return tdmCfdaMapper.updateTdmCfda(tdmCfda);
    }

    /**
     * 批量删除CFDA数据库
     * 
     * @param ids 需要删除的CFDA数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmCfdaByIds(Long[] ids)
    {
        return tdmCfdaMapper.deleteTdmCfdaByIds(ids);
    }

    /**
     * 删除CFDA数据库信息
     * 
     * @param id CFDA数据库主键
     * @return 结果
     */
    @Override
    public int deleteTdmCfdaById(Long id)
    {
        return tdmCfdaMapper.deleteTdmCfdaById(id);
    }
}
