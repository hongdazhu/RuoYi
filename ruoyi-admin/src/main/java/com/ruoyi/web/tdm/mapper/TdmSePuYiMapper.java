package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmSePuYi;

/**
 * 色谱仪Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmSePuYiMapper 
{
    /**
     * 查询色谱仪
     * 
     * @param id 色谱仪主键
     * @return 色谱仪
     */
    public TdmSePuYi selectTdmSePuYiById(Long id);

    /**
     * 查询色谱仪列表
     * 
     * @param tdmSePuYi 色谱仪
     * @return 色谱仪集合
     */
    public List<TdmSePuYi> selectTdmSePuYiList(TdmSePuYi tdmSePuYi);

    /**
     * 新增色谱仪
     * 
     * @param tdmSePuYi 色谱仪
     * @return 结果
     */
    public int insertTdmSePuYi(TdmSePuYi tdmSePuYi);

    /**
     * 修改色谱仪
     * 
     * @param tdmSePuYi 色谱仪
     * @return 结果
     */
    public int updateTdmSePuYi(TdmSePuYi tdmSePuYi);

    /**
     * 删除色谱仪
     * 
     * @param id 色谱仪主键
     * @return 结果
     */
    public int deleteTdmSePuYiById(Long id);

    /**
     * 批量删除色谱仪
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmSePuYiByIds(Long[] ids);
}
