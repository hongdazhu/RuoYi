package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhongYaoZhuSheJi;

/**
 * ID-10 -21 中药注射剂Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmZhongYaoZhuSheJiMapper 
{
    /**
     * 查询ID-10 -21 中药注射剂
     * 
     * @param id ID-10 -21 中药注射剂主键
     * @return ID-10 -21 中药注射剂
     */
    public TdmZhongYaoZhuSheJi selectTdmZhongYaoZhuSheJiById(Long id);

    /**
     * 查询ID-10 -21 中药注射剂列表
     * 
     * @param tdmZhongYaoZhuSheJi ID-10 -21 中药注射剂
     * @return ID-10 -21 中药注射剂集合
     */
    public List<TdmZhongYaoZhuSheJi> selectTdmZhongYaoZhuSheJiList(TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi);

    /**
     * 新增ID-10 -21 中药注射剂
     * 
     * @param tdmZhongYaoZhuSheJi ID-10 -21 中药注射剂
     * @return 结果
     */
    public int insertTdmZhongYaoZhuSheJi(TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi);

    /**
     * 修改ID-10 -21 中药注射剂
     * 
     * @param tdmZhongYaoZhuSheJi ID-10 -21 中药注射剂
     * @return 结果
     */
    public int updateTdmZhongYaoZhuSheJi(TdmZhongYaoZhuSheJi tdmZhongYaoZhuSheJi);

    /**
     * 删除ID-10 -21 中药注射剂
     * 
     * @param id ID-10 -21 中药注射剂主键
     * @return 结果
     */
    public int deleteTdmZhongYaoZhuSheJiById(Long id);

    /**
     * 批量删除ID-10 -21 中药注射剂
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmZhongYaoZhuSheJiByIds(Long[] ids);
}
