package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHplcMsTof;

/**
 * HPLC-MS/TOFService接口
 *
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmHplcMsTofService
{
    /**
     * 查询HPLC-MS/TOF
     *
     * @param id HPLC-MS/TOF主键
     * @return HPLC-MS/TOF
     */
    public TdmHplcMsTof selectTdmHplcMsTofById(Long id);

    /**
     * 查询HPLC-MS/TOF列表
     *
     * @param tdmHplcMsTof HPLC-MS/TOF
     * @return HPLC-MS/TOF集合
     */
    public List<TdmHplcMsTof> selectTdmHplcMsTofList(TdmHplcMsTof tdmHplcMsTof);

    /**
     * 新增HPLC-MS/TOF
     *
     * @param tdmHplcMsTof HPLC-MS/TOF
     * @return 结果
     */
    public int insertTdmHplcMsTof(TdmHplcMsTof tdmHplcMsTof);

    /**
     * 修改HPLC-MS/TOF
     *
     * @param tdmHplcMsTof HPLC-MS/TOF
     * @return 结果
     */
    public int updateTdmHplcMsTof(TdmHplcMsTof tdmHplcMsTof);

    /**
     * 批量删除HPLC-MS/TOF
     *
     * @param ids 需要删除的HPLC-MS/TOF主键集合
     * @return 结果
     */
    public int deleteTdmHplcMsTofByIds(Long[] ids);

    /**
     * 删除HPLC-MS/TOF信息
     *
     * @param id HPLC-MS/TOF主键
     * @return 结果
     */
    public int deleteTdmHplcMsTofById(Long id);
}
