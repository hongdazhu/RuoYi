package com.ruoyi.web.tdm.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.tdm.mapper.TdmPdbMapper;
import com.ruoyi.web.tdm.domain.TdmPdb;
import com.ruoyi.web.tdm.service.ITdmPdbService;

/**
 * -31 PDB网址  Service业务层处理
 * 
 * @author ly
 * @date 2022-03-11
 */
@Service
public class TdmPdbServiceImpl implements ITdmPdbService 
{
    @Autowired
    private TdmPdbMapper tdmPdbMapper;

    /**
     * 查询-31 PDB网址  
     * 
     * @param id -31 PDB网址  主键
     * @return -31 PDB网址  
     */
    @Override
    public TdmPdb selectTdmPdbById(Long id)
    {
        return tdmPdbMapper.selectTdmPdbById(id);
    }

    /**
     * 查询-31 PDB网址  列表
     * 
     * @param tdmPdb -31 PDB网址  
     * @return -31 PDB网址  
     */
    @Override
    public List<TdmPdb> selectTdmPdbList(TdmPdb tdmPdb)
    {
        return tdmPdbMapper.selectTdmPdbList(tdmPdb);
    }

    /**
     * 新增-31 PDB网址  
     * 
     * @param tdmPdb -31 PDB网址  
     * @return 结果
     */
    @Override
    public int insertTdmPdb(TdmPdb tdmPdb)
    {
        return tdmPdbMapper.insertTdmPdb(tdmPdb);
    }

    /**
     * 修改-31 PDB网址  
     * 
     * @param tdmPdb -31 PDB网址  
     * @return 结果
     */
    @Override
    public int updateTdmPdb(TdmPdb tdmPdb)
    {
        return tdmPdbMapper.updateTdmPdb(tdmPdb);
    }

    /**
     * 批量删除-31 PDB网址  
     * 
     * @param ids 需要删除的-31 PDB网址  主键
     * @return 结果
     */
    @Override
    public int deleteTdmPdbByIds(Long[] ids)
    {
        return tdmPdbMapper.deleteTdmPdbByIds(ids);
    }

    /**
     * 删除-31 PDB网址  信息
     * 
     * @param id -31 PDB网址  主键
     * @return 结果
     */
    @Override
    public int deleteTdmPdbById(Long id)
    {
        return tdmPdbMapper.deleteTdmPdbById(id);
    }
}
