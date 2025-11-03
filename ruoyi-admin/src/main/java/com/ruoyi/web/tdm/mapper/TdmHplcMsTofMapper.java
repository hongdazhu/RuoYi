package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHplcMsTof;

/**
 * HPLC-MS/TOFMapper接口
 *
 * @author ly
 * @date 2022-03-11
 */
public interface TdmHplcMsTofMapper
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
     * 删除HPLC-MS/TOF
     *
     * @param id HPLC-MS/TOF主键
     * @return 结果
     */
    public int deleteTdmHplcMsTofById(Long id);

    /**
     * 批量删除HPLC-MS/TOF
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmHplcMsTofByIds(Long[] ids);
}
