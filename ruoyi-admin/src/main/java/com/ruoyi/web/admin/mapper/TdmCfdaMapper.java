package com.ruoyi.web.admin.mapper;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCfda;

/**
 * CFDA数据库Mapper接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface TdmCfdaMapper 
{
    /**
     * 查询CFDA数据库
     * 
     * @param id CFDA数据库主键
     * @return CFDA数据库
     */
    public TdmCfda selectTdmCfdaById(Long id);

    /**
     * 查询CFDA数据库列表
     * 
     * @param tdmCfda CFDA数据库
     * @return CFDA数据库集合
     */
    public List<TdmCfda> selectTdmCfdaList(TdmCfda tdmCfda);

    /**
     * 新增CFDA数据库
     * 
     * @param tdmCfda CFDA数据库
     * @return 结果
     */
    public int insertTdmCfda(TdmCfda tdmCfda);

    /**
     * 修改CFDA数据库
     * 
     * @param tdmCfda CFDA数据库
     * @return 结果
     */
    public int updateTdmCfda(TdmCfda tdmCfda);

    /**
     * 删除CFDA数据库
     * 
     * @param id CFDA数据库主键
     * @return 结果
     */
    public int deleteTdmCfdaById(Long id);

    /**
     * 批量删除CFDA数据库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmCfdaByIds(Long[] ids);
}
