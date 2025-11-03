package com.ruoyi.web.tdm.service;

import java.util.List;
import com.ruoyi.web.tdm.domain.TdmLinChuangYouXiao;

/**
 * ID-11 -23 临床有效浓度Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmLinChuangYouXiaoService 
{
    /**
     * 查询ID-11 -23 临床有效浓度
     * 
     * @param id ID-11 -23 临床有效浓度主键
     * @return ID-11 -23 临床有效浓度
     */
    public TdmLinChuangYouXiao selectTdmLinChuangYouXiaoById(Long id);

    /**
     * 查询ID-11 -23 临床有效浓度列表
     * 
     * @param tdmLinChuangYouXiao ID-11 -23 临床有效浓度
     * @return ID-11 -23 临床有效浓度集合
     */
    public List<TdmLinChuangYouXiao> selectTdmLinChuangYouXiaoList(TdmLinChuangYouXiao tdmLinChuangYouXiao);

    /**
     * 新增ID-11 -23 临床有效浓度
     * 
     * @param tdmLinChuangYouXiao ID-11 -23 临床有效浓度
     * @return 结果
     */
    public int insertTdmLinChuangYouXiao(TdmLinChuangYouXiao tdmLinChuangYouXiao);

    /**
     * 修改ID-11 -23 临床有效浓度
     * 
     * @param tdmLinChuangYouXiao ID-11 -23 临床有效浓度
     * @return 结果
     */
    public int updateTdmLinChuangYouXiao(TdmLinChuangYouXiao tdmLinChuangYouXiao);

    /**
     * 批量删除ID-11 -23 临床有效浓度
     * 
     * @param ids 需要删除的ID-11 -23 临床有效浓度主键集合
     * @return 结果
     */
    public int deleteTdmLinChuangYouXiaoByIds(Long[] ids);

    /**
     * 删除ID-11 -23 临床有效浓度信息
     * 
     * @param id ID-11 -23 临床有效浓度主键
     * @return 结果
     */
    public int deleteTdmLinChuangYouXiaoById(Long id);
}
