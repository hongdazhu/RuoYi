package com.ruoyi.web.admin.mapper;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmCmchplc;

/**
 * cmc_hplcMapper接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface TdmCmchplcMapper 
{
    /**
     * 查询cmc_hplc
     * 
     * @param id cmc_hplc主键
     * @return cmc_hplc
     */
    public TdmCmchplc selectTdmCmchplcById(Long id);

    /**
     * 查询cmc_hplc列表
     * 
     * @param tdmCmchplc cmc_hplc
     * @return cmc_hplc集合
     */
    public List<TdmCmchplc> selectTdmCmchplcList(TdmCmchplc tdmCmchplc);

    /**
     * 新增cmc_hplc
     * 
     * @param tdmCmchplc cmc_hplc
     * @return 结果
     */
    public int insertTdmCmchplc(TdmCmchplc tdmCmchplc);

    /**
     * 修改cmc_hplc
     * 
     * @param tdmCmchplc cmc_hplc
     * @return 结果
     */
    public int updateTdmCmchplc(TdmCmchplc tdmCmchplc);

    /**
     * 删除cmc_hplc
     * 
     * @param id cmc_hplc主键
     * @return 结果
     */
    public int deleteTdmCmchplcById(Long id);

    /**
     * 批量删除cmc_hplc
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmCmchplcByIds(Long[] ids);
}
