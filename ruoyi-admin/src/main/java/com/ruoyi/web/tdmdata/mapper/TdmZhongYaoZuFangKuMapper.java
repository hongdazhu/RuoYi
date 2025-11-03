package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhongYaoZuFangKu;

/**
 * 中药组方剂Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmZhongYaoZuFangKuMapper 
{
    /**
     * 查询中药组方剂
     * 
     * @param id 中药组方剂主键
     * @return 中药组方剂
     */
    public TdmZhongYaoZuFangKu selectTdmZhongYaoZuFangKuById(Long id);

    /**
     * 查询中药组方剂列表
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 中药组方剂集合
     */
    public List<TdmZhongYaoZuFangKu> selectTdmZhongYaoZuFangKuList(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu);

    /**
     * 新增中药组方剂
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 结果
     */
    public int insertTdmZhongYaoZuFangKu(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu);

    /**
     * 修改中药组方剂
     * 
     * @param tdmZhongYaoZuFangKu 中药组方剂
     * @return 结果
     */
    public int updateTdmZhongYaoZuFangKu(TdmZhongYaoZuFangKu tdmZhongYaoZuFangKu);

    /**
     * 删除中药组方剂
     * 
     * @param id 中药组方剂主键
     * @return 结果
     */
    public int deleteTdmZhongYaoZuFangKuById(Long id);

    /**
     * 批量删除中药组方剂
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmZhongYaoZuFangKuByIds(Long[] ids);
}
