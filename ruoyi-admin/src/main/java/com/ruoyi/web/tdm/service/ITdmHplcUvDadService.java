package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHplcUvDad;

/**
 * HPLC-UV/DADService接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmHplcUvDadService 
{
    /**
     * 查询HPLC-UV/DAD
     * 
     * @param id HPLC-UV/DAD主键
     * @return HPLC-UV/DAD
     */
    public TdmHplcUvDad selectTdmHplcUvDadById(Long id);

    /**
     * 查询HPLC-UV/DAD列表
     * 
     * @param tdmHplcUvDad HPLC-UV/DAD
     * @return HPLC-UV/DAD集合
     */
    public List<TdmHplcUvDad> selectTdmHplcUvDadList(TdmHplcUvDad tdmHplcUvDad);

    /**
     * 新增HPLC-UV/DAD
     * 
     * @param tdmHplcUvDad HPLC-UV/DAD
     * @return 结果
     */
    public int insertTdmHplcUvDad(TdmHplcUvDad tdmHplcUvDad);

    /**
     * 修改HPLC-UV/DAD
     * 
     * @param tdmHplcUvDad HPLC-UV/DAD
     * @return 结果
     */
    public int updateTdmHplcUvDad(TdmHplcUvDad tdmHplcUvDad);

    /**
     * 批量删除HPLC-UV/DAD
     * 
     * @param ids 需要删除的HPLC-UV/DAD主键集合
     * @return 结果
     */
    public int deleteTdmHplcUvDadByIds(Long[] ids);

    /**
     * 删除HPLC-UV/DAD信息
     * 
     * @param id HPLC-UV/DAD主键
     * @return 结果
     */
    public int deleteTdmHplcUvDadById(Long id);
}
