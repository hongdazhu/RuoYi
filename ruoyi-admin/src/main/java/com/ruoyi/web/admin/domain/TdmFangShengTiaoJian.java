package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 仿生条件对象 tdm_fang_sheng_tiao_jian
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmFangShengTiaoJian extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 流动相选择 */
    @Excel(name = "流动相选择")
    private String liuDongXiangXuanZe;

    /** 柱温 */
    @Excel(name = "柱温")
    private String zhuWen;

    /** 创建人id */
    private String createById;

    /** 创建人 */
    private String createByName;

    /** 修改人id */
    private String updateById;

    /** 修改人 */
    private String updateByName;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setLiuDongXiangXuanZe(String liuDongXiangXuanZe) 
    {
        this.liuDongXiangXuanZe = liuDongXiangXuanZe;
    }

    public String getLiuDongXiangXuanZe() 
    {
        return liuDongXiangXuanZe;
    }
    public void setZhuWen(String zhuWen) 
    {
        this.zhuWen = zhuWen;
    }

    public String getZhuWen() 
    {
        return zhuWen;
    }
    public void setCreateById(String createById) 
    {
        this.createById = createById;
    }

    public String getCreateById() 
    {
        return createById;
    }
    public void setCreateByName(String createByName) 
    {
        this.createByName = createByName;
    }

    public String getCreateByName() 
    {
        return createByName;
    }
    public void setUpdateById(String updateById) 
    {
        this.updateById = updateById;
    }

    public String getUpdateById() 
    {
        return updateById;
    }
    public void setUpdateByName(String updateByName) 
    {
        this.updateByName = updateByName;
    }

    public String getUpdateByName() 
    {
        return updateByName;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("liuDongXiangXuanZe", getLiuDongXiangXuanZe())
            .append("zhuWen", getZhuWen())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
