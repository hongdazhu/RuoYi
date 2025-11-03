package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmChina;

/**
 * -32中国天然产物化学成分库Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmChinaService 
{
    /**
     * 查询-32中国天然产物化学成分库
     * 
     * @param id -32中国天然产物化学成分库主键
     * @return -32中国天然产物化学成分库
     */
    public TdmChina selectTdmChinaById(Long id);

    /**
     * 查询-32中国天然产物化学成分库列表
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return -32中国天然产物化学成分库集合
     */
    public List<TdmChina> selectTdmChinaList(TdmChina tdmChina);

    /**
     * 新增-32中国天然产物化学成分库
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return 结果
     */
    public int insertTdmChina(TdmChina tdmChina);

    /**
     * 修改-32中国天然产物化学成分库
     * 
     * @param tdmChina -32中国天然产物化学成分库
     * @return 结果
     */
    public int updateTdmChina(TdmChina tdmChina);

    /**
     * 批量删除-32中国天然产物化学成分库
     * 
     * @param ids 需要删除的-32中国天然产物化学成分库主键集合
     * @return 结果
     */
    public int deleteTdmChinaByIds(Long[] ids);

    /**
     * 删除-32中国天然产物化学成分库信息
     * 
     * @param id -32中国天然产物化学成分库主键
     * @return 结果
     */
    public int deleteTdmChinaById(Long id);
}
