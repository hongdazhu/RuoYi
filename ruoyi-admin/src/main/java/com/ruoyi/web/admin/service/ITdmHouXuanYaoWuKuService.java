package com.ruoyi.web.admin.service;

import java.util.List;
import com.ruoyi.web.admin.domain.TdmHouXuanYaoWuKu;

/**
 * 候选药物库Service接口
 * 
 * @author ly
 * @date 2022-03-11
 */
public interface ITdmHouXuanYaoWuKuService 
{
    /**
     * 查询候选药物库
     * 
     * @param id 候选药物库主键
     * @return 候选药物库
     */
    public TdmHouXuanYaoWuKu selectTdmHouXuanYaoWuKuById(Long id);

    /**
     * 查询候选药物库列表
     * 
     * @param tdmHouXuanYaoWuKu 候选药物库
     * @return 候选药物库集合
     */
    public List<TdmHouXuanYaoWuKu> selectTdmHouXuanYaoWuKuList(TdmHouXuanYaoWuKu tdmHouXuanYaoWuKu);

    /**
     * 新增候选药物库
     * 
     * @param tdmHouXuanYaoWuKu 候选药物库
     * @return 结果
     */
    public int insertTdmHouXuanYaoWuKu(TdmHouXuanYaoWuKu tdmHouXuanYaoWuKu);

    /**
     * 修改候选药物库
     * 
     * @param tdmHouXuanYaoWuKu 候选药物库
     * @return 结果
     */
    public int updateTdmHouXuanYaoWuKu(TdmHouXuanYaoWuKu tdmHouXuanYaoWuKu);

    /**
     * 批量删除候选药物库
     * 
     * @param ids 需要删除的候选药物库主键集合
     * @return 结果
     */
    public int deleteTdmHouXuanYaoWuKuByIds(Long[] ids);

    /**
     * 删除候选药物库信息
     * 
     * @param id 候选药物库主键
     * @return 结果
     */
    public int deleteTdmHouXuanYaoWuKuById(Long id);
}
