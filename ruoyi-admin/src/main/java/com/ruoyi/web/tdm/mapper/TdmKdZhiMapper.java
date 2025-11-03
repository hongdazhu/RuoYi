package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmKdZhi;

/**
 * KD值数据库Mapper接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface TdmKdZhiMapper 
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
     * 删除KD值数据库
     * 
     * @param id KD值数据库主键
     * @return 结果
     */
    public int deleteTdmKdZhiById(Long id);

    /**
     * 批量删除KD值数据库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmKdZhiByIds(Long[] ids);
}
