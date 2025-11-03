package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKangShengSu;

/**
 * ID-05 -21 -37 抗生素Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmKangShengSuMapper 
{
    /**
     * 查询ID-05 -21 -37 抗生素
     * 
     * @param id ID-05 -21 -37 抗生素主键
     * @return ID-05 -21 -37 抗生素
     */
    public TdmKangShengSu selectTdmKangShengSuById(Long id);

    /**
     * 查询ID-05 -21 -37 抗生素列表
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return ID-05 -21 -37 抗生素集合
     */
    public List<TdmKangShengSu> selectTdmKangShengSuList(TdmKangShengSu tdmKangShengSu);

    /**
     * 新增ID-05 -21 -37 抗生素
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return 结果
     */
    public int insertTdmKangShengSu(TdmKangShengSu tdmKangShengSu);

    /**
     * 修改ID-05 -21 -37 抗生素
     * 
     * @param tdmKangShengSu ID-05 -21 -37 抗生素
     * @return 结果
     */
    public int updateTdmKangShengSu(TdmKangShengSu tdmKangShengSu);

    /**
     * 删除ID-05 -21 -37 抗生素
     * 
     * @param id ID-05 -21 -37 抗生素主键
     * @return 结果
     */
    public int deleteTdmKangShengSuById(Long id);

    /**
     * 批量删除ID-05 -21 -37 抗生素
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmKangShengSuByIds(Long[] ids);
}
