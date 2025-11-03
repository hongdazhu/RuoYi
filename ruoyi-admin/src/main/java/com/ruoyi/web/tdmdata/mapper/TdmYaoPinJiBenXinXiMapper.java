package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoPinJiBenXinXi;

/**
 * 药品基本信息管理Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmYaoPinJiBenXinXiMapper 
{
    /**
     * 查询药品基本信息管理
     * 
     * @param id 药品基本信息管理主键
     * @return 药品基本信息管理
     */
    public TdmYaoPinJiBenXinXi selectTdmYaoPinJiBenXinXiById(Long id);

    /**
     * 查询药品基本信息管理列表
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 药品基本信息管理集合
     */
    public List<TdmYaoPinJiBenXinXi> selectTdmYaoPinJiBenXinXiList(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi);

    /**
     * 新增药品基本信息管理
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 结果
     */
    public int insertTdmYaoPinJiBenXinXi(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi);

    /**
     * 修改药品基本信息管理
     * 
     * @param tdmYaoPinJiBenXinXi 药品基本信息管理
     * @return 结果
     */
    public int updateTdmYaoPinJiBenXinXi(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi);

    /**
     * 删除药品基本信息管理
     * 
     * @param id 药品基本信息管理主键
     * @return 结果
     */
    public int deleteTdmYaoPinJiBenXinXiById(Long id);

    /**
     * 批量删除药品基本信息管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmYaoPinJiBenXinXiByIds(Long[] ids);
}
