package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmXiaoHuaXiTong;

/**
 * ID-05 -21 -34 消化系统药物Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmXiaoHuaXiTongMapper 
{
    /**
     * 查询ID-05 -21 -34 消化系统药物
     * 
     * @param id ID-05 -21 -34 消化系统药物主键
     * @return ID-05 -21 -34 消化系统药物
     */
    public TdmXiaoHuaXiTong selectTdmXiaoHuaXiTongById(Long id);

    /**
     * 查询ID-05 -21 -34 消化系统药物列表
     * 
     * @param tdmXiaoHuaXiTong ID-05 -21 -34 消化系统药物
     * @return ID-05 -21 -34 消化系统药物集合
     */
    public List<TdmXiaoHuaXiTong> selectTdmXiaoHuaXiTongList(TdmXiaoHuaXiTong tdmXiaoHuaXiTong);

    /**
     * 新增ID-05 -21 -34 消化系统药物
     * 
     * @param tdmXiaoHuaXiTong ID-05 -21 -34 消化系统药物
     * @return 结果
     */
    public int insertTdmXiaoHuaXiTong(TdmXiaoHuaXiTong tdmXiaoHuaXiTong);

    /**
     * 修改ID-05 -21 -34 消化系统药物
     * 
     * @param tdmXiaoHuaXiTong ID-05 -21 -34 消化系统药物
     * @return 结果
     */
    public int updateTdmXiaoHuaXiTong(TdmXiaoHuaXiTong tdmXiaoHuaXiTong);

    /**
     * 删除ID-05 -21 -34 消化系统药物
     * 
     * @param id ID-05 -21 -34 消化系统药物主键
     * @return 结果
     */
    public int deleteTdmXiaoHuaXiTongById(Long id);

    /**
     * 批量删除ID-05 -21 -34 消化系统药物
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmXiaoHuaXiTongByIds(Long[] ids);
}
