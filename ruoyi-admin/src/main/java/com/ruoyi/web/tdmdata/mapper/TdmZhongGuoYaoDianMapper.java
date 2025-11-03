package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmZhongGuoYaoDian;

/**
 * 中国药典数据库管理Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmZhongGuoYaoDianMapper 
{
    /**
     * 查询中国药典数据库管理
     * 
     * @param id 中国药典数据库管理主键
     * @return 中国药典数据库管理
     */
    public TdmZhongGuoYaoDian selectTdmZhongGuoYaoDianById(Long id);

    /**
     * 查询中国药典数据库管理列表
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 中国药典数据库管理集合
     */
    public List<TdmZhongGuoYaoDian> selectTdmZhongGuoYaoDianList(TdmZhongGuoYaoDian tdmZhongGuoYaoDian);

    /**
     * 新增中国药典数据库管理
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 结果
     */
    public int insertTdmZhongGuoYaoDian(TdmZhongGuoYaoDian tdmZhongGuoYaoDian);

    /**
     * 修改中国药典数据库管理
     * 
     * @param tdmZhongGuoYaoDian 中国药典数据库管理
     * @return 结果
     */
    public int updateTdmZhongGuoYaoDian(TdmZhongGuoYaoDian tdmZhongGuoYaoDian);

    /**
     * 删除中国药典数据库管理
     * 
     * @param id 中国药典数据库管理主键
     * @return 结果
     */
    public int deleteTdmZhongGuoYaoDianById(Long id);

    /**
     * 批量删除中国药典数据库管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmZhongGuoYaoDianByIds(Long[] ids);
}
