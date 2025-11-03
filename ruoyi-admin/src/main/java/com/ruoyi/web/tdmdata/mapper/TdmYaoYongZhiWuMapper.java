package com.ruoyi.web.tdmdata.mapper;

import java.util.List;
import com.ruoyi.web.tdmdata.domain.TdmYaoYongZhiWu;

/**
 * 药用植物Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmYaoYongZhiWuMapper 
{
    /**
     * 查询药用植物
     * 
     * @param id 药用植物主键
     * @return 药用植物
     */
    public TdmYaoYongZhiWu selectTdmYaoYongZhiWuById(Long id);

    /**
     * 查询药用植物列表
     * 
     * @param tdmYaoYongZhiWu 药用植物
     * @return 药用植物集合
     */
    public List<TdmYaoYongZhiWu> selectTdmYaoYongZhiWuList(TdmYaoYongZhiWu tdmYaoYongZhiWu);

    /**
     * 新增药用植物
     * 
     * @param tdmYaoYongZhiWu 药用植物
     * @return 结果
     */
    public int insertTdmYaoYongZhiWu(TdmYaoYongZhiWu tdmYaoYongZhiWu);

    /**
     * 修改药用植物
     * 
     * @param tdmYaoYongZhiWu 药用植物
     * @return 结果
     */
    public int updateTdmYaoYongZhiWu(TdmYaoYongZhiWu tdmYaoYongZhiWu);

    /**
     * 删除药用植物
     * 
     * @param id 药用植物主键
     * @return 结果
     */
    public int deleteTdmYaoYongZhiWuById(Long id);

    /**
     * 批量删除药用植物
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmYaoYongZhiWuByIds(Long[] ids);
}
