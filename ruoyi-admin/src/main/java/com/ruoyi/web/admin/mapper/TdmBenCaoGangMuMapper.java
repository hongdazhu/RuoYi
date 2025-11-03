package com.ruoyi.web.admin.mapper;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmBenCaoGangMu;

/**
 * 本草纲目Mapper接口
 * 
 * @author ly
 * @date 2022-03-10
 */
public interface TdmBenCaoGangMuMapper 
{
    /**
     * 查询本草纲目
     * 
     * @param id 本草纲目主键
     * @return 本草纲目
     */
    public TdmBenCaoGangMu selectTdmBenCaoGangMuById(Integer id);

    /**
     * 查询本草纲目列表
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 本草纲目集合
     */
    public List<TdmBenCaoGangMu> selectTdmBenCaoGangMuList(TdmBenCaoGangMu tdmBenCaoGangMu);

    /**
     * 新增本草纲目
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 结果
     */
    public int insertTdmBenCaoGangMu(TdmBenCaoGangMu tdmBenCaoGangMu);

    /**
     * 修改本草纲目
     * 
     * @param tdmBenCaoGangMu 本草纲目
     * @return 结果
     */
    public int updateTdmBenCaoGangMu(TdmBenCaoGangMu tdmBenCaoGangMu);

    /**
     * 删除本草纲目
     * 
     * @param id 本草纲目主键
     * @return 结果
     */
    public int deleteTdmBenCaoGangMuById(Integer id);

    /**
     * 批量删除本草纲目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTdmBenCaoGangMuByIds(Integer[] ids);
}
