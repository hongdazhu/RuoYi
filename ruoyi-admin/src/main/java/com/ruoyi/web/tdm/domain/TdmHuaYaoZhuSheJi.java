package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ID-10 -22 化药注射剂对象 tdm_hua_yao_zhu_she_ji
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmHuaYaoZhuSheJi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 注射液名称及类型 */
    @Excel(name = "注射液名称及类型")
    private String zhuSheYe;

    /** 主要化学成分 */
    @Excel(name = "主要化学成分")
    private String huaXueChengFen;

    /** 功效 */
    @Excel(name = "功效")
    private String gongXiao;

    /** 致敏组分 */
    @Excel(name = "致敏组分")
    private String zhiMinZuFen;

    /** 致敏细胞 */
    @Excel(name = "致敏细胞")
    private String zhiMinXiBao;

    /** 创建人id */
    @Excel(name = "创建人id")
    private String createById;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createByName;

    /** 修改人id */
    @Excel(name = "修改人id")
    private String updateById;

    /** 修改人 */
    @Excel(name = "修改人")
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
    public void setZhuSheYe(String zhuSheYe) 
    {
        this.zhuSheYe = zhuSheYe;
    }

    public String getZhuSheYe() 
    {
        return zhuSheYe;
    }
    public void setHuaXueChengFen(String huaXueChengFen) 
    {
        this.huaXueChengFen = huaXueChengFen;
    }

    public String getHuaXueChengFen() 
    {
        return huaXueChengFen;
    }
    public void setGongXiao(String gongXiao) 
    {
        this.gongXiao = gongXiao;
    }

    public String getGongXiao() 
    {
        return gongXiao;
    }
    public void setZhiMinZuFen(String zhiMinZuFen) 
    {
        this.zhiMinZuFen = zhiMinZuFen;
    }

    public String getZhiMinZuFen() 
    {
        return zhiMinZuFen;
    }
    public void setZhiMinXiBao(String zhiMinXiBao) 
    {
        this.zhiMinXiBao = zhiMinXiBao;
    }

    public String getZhiMinXiBao() 
    {
        return zhiMinXiBao;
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
            .append("zhuSheYe", getZhuSheYe())
            .append("huaXueChengFen", getHuaXueChengFen())
            .append("gongXiao", getGongXiao())
            .append("zhiMinZuFen", getZhiMinZuFen())
            .append("zhiMinXiBao", getZhiMinXiBao())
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
