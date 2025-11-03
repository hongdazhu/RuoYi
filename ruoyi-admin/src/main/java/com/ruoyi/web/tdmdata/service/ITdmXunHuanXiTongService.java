package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmXunHuanXiTong;

/**
 * ID-05 -21 -33 循环系统药物Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmXunHuanXiTongService 
{
    /**
     * 查询ID-05 -21 -33 循环系统药物
     * 
     * @param id ID-05 -21 -33 循环系统药物主键
     * @return ID-05 -21 -33 循环系统药物
     */
    public TdmXunHuanXiTong selectTdmXunHuanXiTongById(Long id);

    /**
     * 查询ID-05 -21 -33 循环系统药物列表
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return ID-05 -21 -33 循环系统药物集合
     */
    public List<TdmXunHuanXiTong> selectTdmXunHuanXiTongList(TdmXunHuanXiTong tdmXunHuanXiTong);

    /**
     * 新增ID-05 -21 -33 循环系统药物
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return 结果
     */
    public int insertTdmXunHuanXiTong(TdmXunHuanXiTong tdmXunHuanXiTong);

    /**
     * 修改ID-05 -21 -33 循环系统药物
     * 
     * @param tdmXunHuanXiTong ID-05 -21 -33 循环系统药物
     * @return 结果
     */
    public int updateTdmXunHuanXiTong(TdmXunHuanXiTong tdmXunHuanXiTong);

    /**
     * 批量删除ID-05 -21 -33 循环系统药物
     * 
     * @param ids 需要删除的ID-05 -21 -33 循环系统药物主键集合
     * @return 结果
     */
    public int deleteTdmXunHuanXiTongByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -33 循环系统药物信息
     * 
     * @param id ID-05 -21 -33 循环系统药物主键
     * @return 结果
     */
    public int deleteTdmXunHuanXiTongById(Long id);
}
