package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmSePuBaiNian;

/**
 * 色谱百年Service接口
 * 
 * @author ly
 * @date 2022-03-14
 */
public interface ITdmSePuBaiNianService 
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
     * 批量删除色谱百年
     * 
     * @param ids 需要删除的色谱百年主键集合
     * @return 结果
     */
    public int deleteTdmSePuBaiNianByIds(Long[] ids);

    /**
     * 删除色谱百年信息
     * 
     * @param id 色谱百年主键
     * @return 结果
     */
    public int deleteTdmSePuBaiNianById(Long id);
}
