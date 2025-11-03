package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmWeiShengSu;

/**
 * ID-05 -21 -311 维生素Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmWeiShengSuService 
{
    /**
     * 查询ID-05 -21 -311 维生素
     * 
     * @param id ID-05 -21 -311 维生素主键
     * @return ID-05 -21 -311 维生素
     */
    public TdmWeiShengSu selectTdmWeiShengSuById(Long id);

    /**
     * 查询ID-05 -21 -311 维生素列表
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return ID-05 -21 -311 维生素集合
     */
    public List<TdmWeiShengSu> selectTdmWeiShengSuList(TdmWeiShengSu tdmWeiShengSu);

    /**
     * 新增ID-05 -21 -311 维生素
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return 结果
     */
    public int insertTdmWeiShengSu(TdmWeiShengSu tdmWeiShengSu);

    /**
     * 修改ID-05 -21 -311 维生素
     * 
     * @param tdmWeiShengSu ID-05 -21 -311 维生素
     * @return 结果
     */
    public int updateTdmWeiShengSu(TdmWeiShengSu tdmWeiShengSu);

    /**
     * 批量删除ID-05 -21 -311 维生素
     * 
     * @param ids 需要删除的ID-05 -21 -311 维生素主键集合
     * @return 结果
     */
    public int deleteTdmWeiShengSuByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -311 维生素信息
     * 
     * @param id ID-05 -21 -311 维生素主键
     * @return 结果
     */
    public int deleteTdmWeiShengSuById(Long id);
}
