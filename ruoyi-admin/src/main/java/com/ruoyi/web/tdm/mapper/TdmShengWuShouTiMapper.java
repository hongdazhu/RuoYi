package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmShengWuShouTi;

/**
 * ID-09 -21 生物受体Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmShengWuShouTiMapper 
{
    /**
     * 查询ID-09 -21 生物受体
     * 
     * @param id ID-09 -21 生物受体主键
     * @return ID-09 -21 生物受体
     */
    public TdmShengWuShouTi selectTdmShengWuShouTiById(Long id);

    /**
     * 查询ID-09 -21 生物受体列表
     * 
     * @param tdmShengWuShouTi ID-09 -21 生物受体
     * @return ID-09 -21 生物受体集合
     */
    public List<TdmShengWuShouTi> selectTdmShengWuShouTiList(TdmShengWuShouTi tdmShengWuShouTi);
    public List<TdmShengWuShouTi> selectTdmShengWuShouTiEnzymeLinkList(TdmShengWuShouTi tdmShengWuShouTi);
    public List<TdmShengWuShouTi> selectTdmShengWuShouTiIonChannelList(TdmShengWuShouTi tdmShengWuShouTi);
    public List<TdmShengWuShouTi> selectTdmShengWuShouTiCellFactorList(TdmShengWuShouTi tdmShengWuShouTi);
    public List<TdmShengWuShouTi> selectTdmShengWuShouTiNucleusList(TdmShengWuShouTi tdmShengWuShouTi);

    /**
     * 新增ID-09 -21 生物受体
     * 
     * @param tdmShengWuShouTi ID-09 -21 生物受体
     * @return 结果
     */
    public int insertTdmShengWuShouTi(TdmShengWuShouTi tdmShengWuShouTi);
    public int insertTdmShengWuShouTiEnzymeLink(TdmShengWuShouTi tdmShengWuShouTi);
    public int insertTdmShengWuShouTiIonChannel(TdmShengWuShouTi tdmShengWuShouTi);
    public int insertTdmShengWuShouTiCellFactor(TdmShengWuShouTi tdmShengWuShouTi);
    public int insertTdmShengWuShouTiNucleus(TdmShengWuShouTi tdmShengWuShouTi);

    /**
     * 修改ID-09 -21 生物受体
     * 
     * @param tdmShengWuShouTi ID-09 -21 生物受体
     * @return 结果
     */
    public int updateTdmShengWuShouTi(TdmShengWuShouTi tdmShengWuShouTi);

    /**
     * 删除ID-09 -21 生物受体
     * 
     * @param id ID-09 -21 生物受体主键
     * @return 结果
     */
    public int deleteTdmShengWuShouTiById(Long id);

    /**
     * 批量删除ID-09 -21 生物受体
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmShengWuShouTiByIds(Long[] ids);
}
