package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmBaoJianPin;

/**
 * ID-08 保健品数据库Service接口
 * 
 * @author ly
 * @date 2022-03-08
 */
public interface ITdmBaoJianPinService 
{
    /**
     * 查询ID-08 保健品数据库
     * 
     * @param id ID-08 保健品数据库主键
     * @return ID-08 保健品数据库
     */
    public TdmBaoJianPin selectTdmBaoJianPinById(Long id);

    /**
     * 查询ID-08 保健品数据库列表
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return ID-08 保健品数据库集合
     */
    public List<TdmBaoJianPin> selectTdmBaoJianPinList(TdmBaoJianPin tdmBaoJianPin);

    /**
     * 新增ID-08 保健品数据库
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return 结果
     */
    public int insertTdmBaoJianPin(TdmBaoJianPin tdmBaoJianPin);

    /**
     * 修改ID-08 保健品数据库
     * 
     * @param tdmBaoJianPin ID-08 保健品数据库
     * @return 结果
     */
    public int updateTdmBaoJianPin(TdmBaoJianPin tdmBaoJianPin);

    /**
     * 批量删除ID-08 保健品数据库
     * 
     * @param ids 需要删除的ID-08 保健品数据库主键集合
     * @return 结果
     */
    public int deleteTdmBaoJianPinByIds(Long[] ids);

    /**
     * 删除ID-08 保健品数据库信息
     * 
     * @param id ID-08 保健品数据库主键
     * @return 结果
     */
    public int deleteTdmBaoJianPinById(Long id);

    // 审核
    int examine(TdmBaoJianPin tdmBaoJianPin);
}
