package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmHuaHeWuKu;

/**
 *  ID-05 -23 化合物库Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmHuaHeWuKuMapper 
{
    /**
     * 查询 ID-05 -23 化合物库
     * 
     * @param id  ID-05 -23 化合物库主键
     * @return  ID-05 -23 化合物库
     */
    public TdmHuaHeWuKu selectTdmHuaHeWuKuById(Long id);

    /**
     * 查询 ID-05 -23 化合物库列表
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return  ID-05 -23 化合物库集合
     */
    public List<TdmHuaHeWuKu> selectTdmHuaHeWuKuList(TdmHuaHeWuKu tdmHuaHeWuKu);

    /**
     * 新增 ID-05 -23 化合物库
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return 结果
     */
    public int insertTdmHuaHeWuKu(TdmHuaHeWuKu tdmHuaHeWuKu);

    /**
     * 修改 ID-05 -23 化合物库
     * 
     * @param tdmHuaHeWuKu  ID-05 -23 化合物库
     * @return 结果
     */
    public int updateTdmHuaHeWuKu(TdmHuaHeWuKu tdmHuaHeWuKu);

    /**
     * 删除 ID-05 -23 化合物库
     * 
     * @param id  ID-05 -23 化合物库主键
     * @return 结果
     */
    public int deleteTdmHuaHeWuKuById(Long id);

    /**
     * 批量删除 ID-05 -23 化合物库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmHuaHeWuKuByIds(Long[] ids);
}
