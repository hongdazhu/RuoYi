package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoWuXiangHu;

/**
 * id_11   -24  药物相互作用Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmYaoWuXiangHuService 
{
    /**
     * 查询id_11   -24  药物相互作用
     * 
     * @param id id_11   -24  药物相互作用主键
     * @return id_11   -24  药物相互作用
     */
    public TdmYaoWuXiangHu selectTdmYaoWuXiangHuById(Long id);

    /**
     * 查询id_11   -24  药物相互作用列表
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return id_11   -24  药物相互作用集合
     */
    public List<TdmYaoWuXiangHu> selectTdmYaoWuXiangHuList(TdmYaoWuXiangHu tdmYaoWuXiangHu);

    /**
     * 新增id_11   -24  药物相互作用
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return 结果
     */
    public int insertTdmYaoWuXiangHu(TdmYaoWuXiangHu tdmYaoWuXiangHu);

    /**
     * 修改id_11   -24  药物相互作用
     * 
     * @param tdmYaoWuXiangHu id_11   -24  药物相互作用
     * @return 结果
     */
    public int updateTdmYaoWuXiangHu(TdmYaoWuXiangHu tdmYaoWuXiangHu);

    /**
     * 批量删除id_11   -24  药物相互作用
     * 
     * @param ids 需要删除的id_11   -24  药物相互作用主键集合
     * @return 结果
     */
    public int deleteTdmYaoWuXiangHuByIds(Long[] ids);

    /**
     * 删除id_11   -24  药物相互作用信息
     * 
     * @param id id_11   -24  药物相互作用主键
     * @return 结果
     */
    public int deleteTdmYaoWuXiangHuById(Long id);
}
