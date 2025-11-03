package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-12 -21 -31 链接数据库对象 tdm_lian_jie_shu_ju_ku
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmLianJieShuJuKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 网址链接地址 */
    @Excel(name = "网址链接地址")
    private String wangZhiLianJie;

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
    public void setWangZhiLianJie(String wangZhiLianJie) 
    {
        this.wangZhiLianJie = wangZhiLianJie;
    }

    public String getWangZhiLianJie() 
    {
        return wangZhiLianJie;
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
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("wangZhiLianJie", getWangZhiLianJie())
            .append("typeId", getTypeId())
            .append("shenHe", getShenHe())
            .toString();
    }
}
