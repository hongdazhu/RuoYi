package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYiYiLiaoQiXie;

/**
 * 医疗器械Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmYiYiLiaoQiXieMapper 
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
     * 删除医疗器械
     * 
     * @param id 医疗器械主键
     * @return 结果
     */
    public int deleteTdmYiYiLiaoQiXieById(Long id);

    /**
     * 批量删除医疗器械
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmYiYiLiaoQiXieByIds(Long[] ids);
}
