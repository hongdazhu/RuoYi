package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYiYiLiaoQiXie;

/**
 * 医疗器械Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmYiYiLiaoQiXieService 
{
    /**
     * 查询医疗器械
     * 
     * @param id 医疗器械主键
     * @return 医疗器械
     */
    public TdmYiYiLiaoQiXie selectTdmYiYiLiaoQiXieById(Long id);

    /**
     * 查询医疗器械列表
     * 
     * @param tdmYiYiLiaoQiXie 医疗器械
     * @return 医疗器械集合
     */
    public List<TdmYiYiLiaoQiXie> selectTdmYiYiLiaoQiXieList(TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie);

    /**
     * 新增医疗器械
     * 
     * @param tdmYiYiLiaoQiXie 医疗器械
     * @return 结果
     */
    public int insertTdmYiYiLiaoQiXie(TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie);

    /**
     * 修改医疗器械
     * 
     * @param tdmYiYiLiaoQiXie 医疗器械
     * @return 结果
     */
    public int updateTdmYiYiLiaoQiXie(TdmYiYiLiaoQiXie tdmYiYiLiaoQiXie);

    /**
     * 批量删除医疗器械
     * 
     * @param ids 需要删除的医疗器械主键集合
     * @return 结果
     */
    public int deleteTdmYiYiLiaoQiXieByIds(Long[] ids);

    /**
     * 删除医疗器械信息
     * 
     * @param id 医疗器械主键
     * @return 结果
     */
    public int deleteTdmYiYiLiaoQiXieById(Long id);
}
