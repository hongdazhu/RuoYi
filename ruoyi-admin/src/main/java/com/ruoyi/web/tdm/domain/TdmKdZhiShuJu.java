package com.ruoyi.web.tdm.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 值数据库管理对象 tdm_kd_zhi_shu_ju
 * 
 * @author ly
 * @date 2022-03-11
 */
public class TdmKdZhiShuJu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 方法 */
    @Excel(name = "方法")
    private String fangFa;

    /** 受体 */
    @Excel(name = "受体")
    private String shouTi;

    /** 药物 */
    @Excel(name = "药物")
    private String yaoWu;

    /** 受体材料 */
    @Excel(name = "受体材料")
    private String shouTiCaiLiao;

    /** kd值 */
    @Excel(name = "kd值")
    private String kd;

    /** 参考链接 */
    @Excel(name = "参考链接")
    private String canKaoLianJie;

    /** 参考附件 */
    @Excel(name = "参考附件")
    private String canKaoFuJian;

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
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }
    public void setFangFa(String fangFa) 
    {
        this.fangFa = fangFa;
    }

    public String getFangFa() 
    {
        return fangFa;
    }
    public void setShouTi(String shouTi) 
    {
        this.shouTi = shouTi;
    }

    public String getShouTi() 
    {
        return shouTi;
    }
    public void setYaoWu(String yaoWu) 
    {
        this.yaoWu = yaoWu;
    }

    public String getYaoWu() 
    {
        return yaoWu;
    }
    public void setShouTiCaiLiao(String shouTiCaiLiao) 
    {
        this.shouTiCaiLiao = shouTiCaiLiao;
    }

    public String getShouTiCaiLiao() 
    {
        return shouTiCaiLiao;
    }
    public void setKd(String kd) 
    {
        this.kd = kd;
    }

    public String getKd() 
    {
        return kd;
    }
    public void setCanKaoLianJie(String canKaoLianJie) 
    {
        this.canKaoLianJie = canKaoLianJie;
    }

    public String getCanKaoLianJie() 
    {
        return canKaoLianJie;
    }
    public void setCanKaoFuJian(String canKaoFuJian) 
    {
        this.canKaoFuJian = canKaoFuJian;
    }

    public String getCanKaoFuJian() 
    {
        return canKaoFuJian;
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
            .append("typeId", getTypeId())
            .append("fangFa", getFangFa())
            .append("shouTi", getShouTi())
            .append("yaoWu", getYaoWu())
            .append("shouTiCaiLiao", getShouTiCaiLiao())
            .append("kd", getKd())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .toString();
    }
}
