package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYiMiao;

/**
 * 疫苗Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmYiMiaoMapper 
{
    /**
     * 查询疫苗
     * 
     * @param id 疫苗主键
     * @return 疫苗
     */
    public TdmYiMiao selectTdmYiMiaoById(Long id);

    /**
     * 查询疫苗列表
     * 
     * @param tdmYiMiao 疫苗
     * @return 疫苗集合
     */
    public List<TdmYiMiao> selectTdmYiMiaoList(TdmYiMiao tdmYiMiao);

    /**
     * 新增疫苗
     * 
     * @param tdmYiMiao 疫苗
     * @return 结果
     */
    public int insertTdmYiMiao(TdmYiMiao tdmYiMiao);

    /**
     * 修改疫苗
     * 
     * @param tdmYiMiao 疫苗
     * @return 结果
     */
    public int updateTdmYiMiao(TdmYiMiao tdmYiMiao);

    /**
     * 删除疫苗
     * 
     * @param id 疫苗主键
     * @return 结果
     */
    public int deleteTdmYiMiaoById(Long id);

    /**
     * 批量删除疫苗
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmYiMiaoByIds(Long[] ids);
}
