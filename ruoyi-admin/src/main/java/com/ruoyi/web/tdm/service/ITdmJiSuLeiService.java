package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmJiSuLei;

/**
 * ID-05 -21 -310 激素类药物Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmJiSuLeiService 
{
    /**
     * 查询ID-05 -21 -310 激素类药物
     * 
     * @param id ID-05 -21 -310 激素类药物主键
     * @return ID-05 -21 -310 激素类药物
     */
    public TdmJiSuLei selectTdmJiSuLeiById(Long id);

    /**
     * 查询ID-05 -21 -310 激素类药物列表
     * 
     * @param tdmJiSuLei ID-05 -21 -310 激素类药物
     * @return ID-05 -21 -310 激素类药物集合
     */
    public List<TdmJiSuLei> selectTdmJiSuLeiList(TdmJiSuLei tdmJiSuLei);

    /**
     * 新增ID-05 -21 -310 激素类药物
     * 
     * @param tdmJiSuLei ID-05 -21 -310 激素类药物
     * @return 结果
     */
    public int insertTdmJiSuLei(TdmJiSuLei tdmJiSuLei);

    /**
     * 修改ID-05 -21 -310 激素类药物
     * 
     * @param tdmJiSuLei ID-05 -21 -310 激素类药物
     * @return 结果
     */
    public int updateTdmJiSuLei(TdmJiSuLei tdmJiSuLei);

    /**
     * 批量删除ID-05 -21 -310 激素类药物
     * 
     * @param ids 需要删除的ID-05 -21 -310 激素类药物主键集合
     * @return 结果
     */
    public int deleteTdmJiSuLeiByIds(Long[] ids);

    /**
     * 删除ID-05 -21 -310 激素类药物信息
     * 
     * @param id ID-05 -21 -310 激素类药物主键
     * @return 结果
     */
    public int deleteTdmJiSuLeiById(Long id);
}
