package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHuaYaoZhuSheJi;

/**
 * ID-10 -22 化药注射剂Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmHuaYaoZhuSheJiMapper 
{
    /**
     * 查询ID-10 -22 化药注射剂
     * 
     * @param id ID-10 -22 化药注射剂主键
     * @return ID-10 -22 化药注射剂
     */
    public TdmHuaYaoZhuSheJi selectTdmHuaYaoZhuSheJiById(Long id);

    /**
     * 查询ID-10 -22 化药注射剂列表
     * 
     * @param tdmHuaYaoZhuSheJi ID-10 -22 化药注射剂
     * @return ID-10 -22 化药注射剂集合
     */
    public List<TdmHuaYaoZhuSheJi> selectTdmHuaYaoZhuSheJiList(TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi);

    /**
     * 新增ID-10 -22 化药注射剂
     * 
     * @param tdmHuaYaoZhuSheJi ID-10 -22 化药注射剂
     * @return 结果
     */
    public int insertTdmHuaYaoZhuSheJi(TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi);

    /**
     * 修改ID-10 -22 化药注射剂
     * 
     * @param tdmHuaYaoZhuSheJi ID-10 -22 化药注射剂
     * @return 结果
     */
    public int updateTdmHuaYaoZhuSheJi(TdmHuaYaoZhuSheJi tdmHuaYaoZhuSheJi);

    /**
     * 删除ID-10 -22 化药注射剂
     * 
     * @param id ID-10 -22 化药注射剂主键
     * @return 结果
     */
    public int deleteTdmHuaYaoZhuSheJiById(Long id);

    /**
     * 批量删除ID-10 -22 化药注射剂
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmHuaYaoZhuSheJiByIds(Long[] ids);
}
