package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmBaoJianShengWu;

/**
 * 保健生物制剂Service接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface ITdmBaoJianShengWuService 
{
    /**
     * 查询保健生物制剂
     * 
     * @param id 保健生物制剂主键
     * @return 保健生物制剂
     */
    public TdmBaoJianShengWu selectTdmBaoJianShengWuById(Long id);

    /**
     * 查询保健生物制剂列表
     * 
     * @param tdmBaoJianShengWu 保健生物制剂
     * @return 保健生物制剂集合
     */
    public List<TdmBaoJianShengWu> selectTdmBaoJianShengWuList(TdmBaoJianShengWu tdmBaoJianShengWu);

    /**
     * 新增保健生物制剂
     * 
     * @param tdmBaoJianShengWu 保健生物制剂
     * @return 结果
     */
    public int insertTdmBaoJianShengWu(TdmBaoJianShengWu tdmBaoJianShengWu);

    /**
     * 修改保健生物制剂
     * 
     * @param tdmBaoJianShengWu 保健生物制剂
     * @return 结果
     */
    public int updateTdmBaoJianShengWu(TdmBaoJianShengWu tdmBaoJianShengWu);

    /**
     * 批量删除保健生物制剂
     * 
     * @param ids 需要删除的保健生物制剂主键集合
     * @return 结果
     */
    public int deleteTdmBaoJianShengWuByIds(Long[] ids);

    /**
     * 删除保健生物制剂信息
     * 
     * @param id 保健生物制剂主键
     * @return 结果
     */
    public int deleteTdmBaoJianShengWuById(Long id);
}
