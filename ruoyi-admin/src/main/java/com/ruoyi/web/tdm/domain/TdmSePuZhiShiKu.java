package com.ruoyi.web.tdm.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 色谱知识库管理对象 tdm_se_pu_zhi_shi_ku
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmSePuZhiShiKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private Long typeId;

    /** 分析物 */
    @Excel(name = "分析物")
    private String fenXiWu;

    /** 色谱柱 */
    @Excel(name = "色谱柱")
    private String sePuZhu;

    /** 流动相 */
    @Excel(name = "流动相")
    private String liuDongXiang;

    /** 流速 */
    @Excel(name = "流速")
    private BigDecimal liuSu;

    /** 柱温 */
    @Excel(name = "柱温")
    private BigDecimal zhuWen;

    /** 进样量 */
    @Excel(name = "进样量")
    private BigDecimal jinYangLiang;

    /** 波长 */
    @Excel(name = "波长")
    private Long boChang;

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

    /** 备注 */
    @Excel(name = "备注")
    private String beiZhu;

    /** 保留时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "保留时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date baoLiuShiJian;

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
    public void setTypeId(Long typeId) 
    {
        this.typeId = typeId;
    }

    public Long getTypeId() 
    {
        return typeId;
    }
    public void setFenXiWu(String fenXiWu) 
    {
        this.fenXiWu = fenXiWu;
    }

    public String getFenXiWu() 
    {
        return fenXiWu;
    }
    public void setSePuZhu(String sePuZhu) 
    {
        this.sePuZhu = sePuZhu;
    }

    public String getSePuZhu() 
    {
        return sePuZhu;
    }
    public void setLiuDongXiang(String liuDongXiang) 
    {
        this.liuDongXiang = liuDongXiang;
    }

    public String getLiuDongXiang() 
    {
        return liuDongXiang;
    }
    public void setLiuSu(BigDecimal liuSu) 
    {
        this.liuSu = liuSu;
    }

    public BigDecimal getLiuSu() 
    {
        return liuSu;
    }
    public void setZhuWen(BigDecimal zhuWen) 
    {
        this.zhuWen = zhuWen;
    }

    public BigDecimal getZhuWen() 
    {
        return zhuWen;
    }
    public void setJinYangLiang(BigDecimal jinYangLiang) 
    {
        this.jinYangLiang = jinYangLiang;
    }

    public BigDecimal getJinYangLiang() 
    {
        return jinYangLiang;
    }
    public void setBoChang(Long boChang) 
    {
        this.boChang = boChang;
    }

    public Long getBoChang() 
    {
        return boChang;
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
    public void setBeiZhu(String beiZhu) 
    {
        this.beiZhu = beiZhu;
    }

    public String getBeiZhu() 
    {
        return beiZhu;
    }
    public void setBaoLiuShiJian(Date baoLiuShiJian) 
    {
        this.baoLiuShiJian = baoLiuShiJian;
    }

    public Date getBaoLiuShiJian() 
    {
        return baoLiuShiJian;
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
            .append("fenXiWu", getFenXiWu())
            .append("sePuZhu", getSePuZhu())
            .append("liuDongXiang", getLiuDongXiang())
            .append("liuSu", getLiuSu())
            .append("zhuWen", getZhuWen())
            .append("jinYangLiang", getJinYangLiang())
            .append("boChang", getBoChang())
            .append("canKaoLianJie", getCanKaoLianJie())
            .append("canKaoFuJian", getCanKaoFuJian())
            .append("createById", getCreateById())
            .append("createByName", getCreateByName())
            .append("createTime", getCreateTime())
            .append("updateById", getUpdateById())
            .append("updateByName", getUpdateByName())
            .append("updateTime", getUpdateTime())
            .append("beiZhu", getBeiZhu())
            .append("baoLiuShiJian", getBaoLiuShiJian())
            .append("shenHe", getShenHe())
            .toString();
    }
}
