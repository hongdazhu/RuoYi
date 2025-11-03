package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHplcQiTe;

/**
 * HPLC-其他Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmHplcQiTeService 
{
    /**
     * 查询HPLC-其他
     * 
     * @param id HPLC-其他主键
     * @return HPLC-其他
     */
    public TdmHplcQiTe selectTdmHplcQiTeById(Long id);

    /**
     * 查询HPLC-其他列表
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return HPLC-其他集合
     */
    public List<TdmHplcQiTe> selectTdmHplcQiTeList(TdmHplcQiTe tdmHplcQiTe);

    /**
     * 新增HPLC-其他
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return 结果
     */
    public int insertTdmHplcQiTe(TdmHplcQiTe tdmHplcQiTe);

    /**
     * 修改HPLC-其他
     * 
     * @param tdmHplcQiTe HPLC-其他
     * @return 结果
     */
    public int updateTdmHplcQiTe(TdmHplcQiTe tdmHplcQiTe);

    /**
     * 批量删除HPLC-其他
     * 
     * @param ids 需要删除的HPLC-其他主键集合
     * @return 结果
     */
    public int deleteTdmHplcQiTeByIds(Long[] ids);

    /**
     * 删除HPLC-其他信息
     * 
     * @param id HPLC-其他主键
     * @return 结果
     */
    public int deleteTdmHplcQiTeById(Long id);
}
