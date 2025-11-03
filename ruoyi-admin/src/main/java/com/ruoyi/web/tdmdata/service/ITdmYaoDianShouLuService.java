package com.ruoyi.web.tdmdata.service;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoDianShouLu;

/**
 * ID-04 -21 -31 药典收录Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmYaoDianShouLuService 
{
    /**
     * 查询ID-04 -21 -31 药典收录
     * 
     * @param id ID-04 -21 -31 药典收录主键
     * @return ID-04 -21 -31 药典收录
     */
    public TdmYaoDianShouLu selectTdmYaoDianShouLuById(Long id);

    /**
     * 查询ID-04 -21 -31 药典收录列表
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return ID-04 -21 -31 药典收录集合
     */
    public List<TdmYaoDianShouLu> selectTdmYaoDianShouLuList(TdmYaoDianShouLu tdmYaoDianShouLu);

    /**
     * 新增ID-04 -21 -31 药典收录
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return 结果
     */
    public int insertTdmYaoDianShouLu(TdmYaoDianShouLu tdmYaoDianShouLu);

    /**
     * 修改ID-04 -21 -31 药典收录
     * 
     * @param tdmYaoDianShouLu ID-04 -21 -31 药典收录
     * @return 结果
     */
    public int updateTdmYaoDianShouLu(TdmYaoDianShouLu tdmYaoDianShouLu);

    /**
     * 批量删除ID-04 -21 -31 药典收录
     * 
     * @param ids 需要删除的ID-04 -21 -31 药典收录主键集合
     * @return 结果
     */
    public int deleteTdmYaoDianShouLuByIds(Long[] ids);

    /**
     * 删除ID-04 -21 -31 药典收录信息
     * 
     * @param id ID-04 -21 -31 药典收录主键
     * @return 结果
     */
    public int deleteTdmYaoDianShouLuById(Long id);
}
