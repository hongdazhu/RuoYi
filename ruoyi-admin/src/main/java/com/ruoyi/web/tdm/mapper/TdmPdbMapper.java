package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmPdb;

/**
 * -31 PDB网址  Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmPdbMapper 
{
    /**
     * 查询-31 PDB网址  
     * 
     * @param id -31 PDB网址  主键
     * @return -31 PDB网址  
     */
    public TdmPdb selectTdmPdbById(Long id);

    /**
     * 查询-31 PDB网址  列表
     * 
     * @param tdmPdb -31 PDB网址  
     * @return -31 PDB网址  集合
     */
    public List<TdmPdb> selectTdmPdbList(TdmPdb tdmPdb);

    /**
     * 新增-31 PDB网址  
     * 
     * @param tdmPdb -31 PDB网址  
     * @return 结果
     */
    public int insertTdmPdb(TdmPdb tdmPdb);

    /**
     * 修改-31 PDB网址  
     * 
     * @param tdmPdb -31 PDB网址  
     * @return 结果
     */
    public int updateTdmPdb(TdmPdb tdmPdb);

    /**
     * 删除-31 PDB网址  
     * 
     * @param id -31 PDB网址  主键
     * @return 结果
     */
    public int deleteTdmPdbById(Long id);

    /**
     * 批量删除-31 PDB网址  
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmPdbByIds(Long[] ids);
}
