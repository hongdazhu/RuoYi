package com.ruoyi.web.tdm.mapper;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmSePuBaiNian;

/**
 * 色谱百年Mapper接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface TdmSePuBaiNianMapper 
{
    /**
     * 查询色谱百年
     * 
     * @param id 色谱百年主键
     * @return 色谱百年
     */
    public TdmSePuBaiNian selectTdmSePuBaiNianById(Long id);

    /**
     * 查询色谱百年列表
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 色谱百年集合
     */
    public List<TdmSePuBaiNian> selectTdmSePuBaiNianList(TdmSePuBaiNian tdmSePuBaiNian);

    /**
     * 新增色谱百年
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 结果
     */
    public int insertTdmSePuBaiNian(TdmSePuBaiNian tdmSePuBaiNian);

    /**
     * 修改色谱百年
     * 
     * @param tdmSePuBaiNian 色谱百年
     * @return 结果
     */
    public int updateTdmSePuBaiNian(TdmSePuBaiNian tdmSePuBaiNian);

    /**
     * 删除色谱百年
     * 
     * @param id 色谱百年主键
     * @return 结果
     */
    public int deleteTdmSePuBaiNianById(Long id);

    /**
     * 批量删除色谱百年
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmSePuBaiNianByIds(Long[] ids);
}
