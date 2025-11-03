package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCas;

/**
 * CAS数据库管理Service接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmCasService 
{
    /**
     * 查询CAS数据库管理
     * 
     * @param id CAS数据库管理主键
     * @return CAS数据库管理
     */
    public TdmCas selectTdmCasById(Long id);

    /**
     * 查询CAS数据库管理列表
     * 
     * @param tdmCas CAS数据库管理
     * @return CAS数据库管理集合
     */
    public List<TdmCas> selectTdmCasList(TdmCas tdmCas);

    /**
     * 新增CAS数据库管理
     * 
     * @param tdmCas CAS数据库管理
     * @return 结果
     */
    public int insertTdmCas(TdmCas tdmCas);

    /**
     * 修改CAS数据库管理
     * 
     * @param tdmCas CAS数据库管理
     * @return 结果
     */
    public int updateTdmCas(TdmCas tdmCas);

    /**
     * 批量删除CAS数据库管理
     * 
     * @param ids 需要删除的CAS数据库管理主键集合
     * @return 结果
     */
    public int deleteTdmCasByIds(Long[] ids);

    /**
     * 删除CAS数据库管理信息
     * 
     * @param id CAS数据库管理主键
     * @return 结果
     */
    public int deleteTdmCasById(Long id);
}
