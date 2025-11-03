package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKdZhi;

/**
 * KD值数据库Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmKdZhiService 
{
    /**
     * 查询KD值数据库
     * 
     * @param id KD值数据库主键
     * @return KD值数据库
     */
    public TdmKdZhi selectTdmKdZhiById(Long id);

    /**
     * 查询KD值数据库列表
     * 
     * @param tdmKdZhi KD值数据库
     * @return KD值数据库集合
     */
    public List<TdmKdZhi> selectTdmKdZhiList(TdmKdZhi tdmKdZhi);

    /**
     * 新增KD值数据库
     * 
     * @param tdmKdZhi KD值数据库
     * @return 结果
     */
    public int insertTdmKdZhi(TdmKdZhi tdmKdZhi);

    /**
     * 修改KD值数据库
     * 
     * @param tdmKdZhi KD值数据库
     * @return 结果
     */
    public int updateTdmKdZhi(TdmKdZhi tdmKdZhi);

    /**
     * 批量删除KD值数据库
     * 
     * @param ids 需要删除的KD值数据库主键集合
     * @return 结果
     */
    public int deleteTdmKdZhiByIds(Long[] ids);

    /**
     * 删除KD值数据库信息
     * 
     * @param id KD值数据库主键
     * @return 结果
     */
    public int deleteTdmKdZhiById(Long id);
}
