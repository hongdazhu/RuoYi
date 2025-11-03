package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhongShuShenJing;

/**
 * ID-05 -21 31 中枢神经系统药物Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmZhongShuShenJingService 
{
    /**
     * 查询ID-05 -21 31 中枢神经系统药物
     * 
     * @param id ID-05 -21 31 中枢神经系统药物主键
     * @return ID-05 -21 31 中枢神经系统药物
     */
    public TdmZhongShuShenJing selectTdmZhongShuShenJingById(Long id);

    /**
     * 查询ID-05 -21 31 中枢神经系统药物列表
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return ID-05 -21 31 中枢神经系统药物集合
     */
    public List<TdmZhongShuShenJing> selectTdmZhongShuShenJingList(TdmZhongShuShenJing tdmZhongShuShenJing);

    /**
     * 新增ID-05 -21 31 中枢神经系统药物
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return 结果
     */
    public int insertTdmZhongShuShenJing(TdmZhongShuShenJing tdmZhongShuShenJing);

    /**
     * 修改ID-05 -21 31 中枢神经系统药物
     * 
     * @param tdmZhongShuShenJing ID-05 -21 31 中枢神经系统药物
     * @return 结果
     */
    public int updateTdmZhongShuShenJing(TdmZhongShuShenJing tdmZhongShuShenJing);

    /**
     * 批量删除ID-05 -21 31 中枢神经系统药物
     * 
     * @param ids 需要删除的ID-05 -21 31 中枢神经系统药物主键集合
     * @return 结果
     */
    public int deleteTdmZhongShuShenJingByIds(Long[] ids);

    /**
     * 删除ID-05 -21 31 中枢神经系统药物信息
     * 
     * @param id ID-05 -21 31 中枢神经系统药物主键
     * @return 结果
     */
    public int deleteTdmZhongShuShenJingById(Long id);
}
