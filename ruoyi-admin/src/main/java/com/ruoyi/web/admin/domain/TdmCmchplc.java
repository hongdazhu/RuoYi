package com.ruoyi.web.admin.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * cmc_hplc对象 tdm_cmchplc
 * 
 * @author ly
 * @date 2022-03-10
 */
public class TdmCmchplc extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 维类型 */
    @Excel(name = "维类型")
    private Long weiId;

    /** 分析物 */
    @Excel(name = "分析物")
    private String fenXiWu;

    /** 受体类型 */
    @Excel(name = "受体类型")
    private String shouTiLeiXin;

    /** 细胞株 */
    @Excel(name = "细胞株")
    private String xiBaoZhu;

    /** 色谱柱 */
    @Excel(name = "色谱柱")
    private String sePuZhu;

    /** 流动相 */
    @Excel(name = "流动相")
    private String liuDongXiang;

    /** 流速 */
    @Excel(name = "流速")
    private String liuSu;

    /** 柱温 */
    @Excel(name = "柱温")
    private String zhuWen;

    /** 进样量 */
    @Excel(name = "进样量")
    private String jinYangLiagn;

    /** 检测波长 */
    @Excel(name = "检测波长")
    private String jianCeBoChang;

    /** 保留时间 */
    @Excel(name = "保留时间")
    private String baoLiuShiJian;

    /** 色谱图 */
    @Excel(name = "色谱图")
    private String sePuTu;

    /** 色谱仪 */
    @Excel(name = "色谱仪")
    private String sePuYi;

    /** 样品前处理 */
    @Excel(name = "样品前处理")
    private String yangPinQian;

    /** 审核 */
    @Excel(name = "审核")
    private Long shenHe;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setWeiId(Long weiId) 
    {
        this.weiId = weiId;
    }

    public Long getWeiId() 
    {
        return weiId;
    }
    public void setFenXiWu(String fenXiWu) 
    {
        this.fenXiWu = fenXiWu;
    }

    public String getFenXiWu() 
    {
        return fenXiWu;
    }
    public void setShouTiLeiXin(String shouTiLeiXin) 
    {
        this.shouTiLeiXin = shouTiLeiXin;
    }

    public String getShouTiLeiXin() 
    {
        return shouTiLeiXin;
    }
    public void setXiBaoZhu(String xiBaoZhu) 
    {
        this.xiBaoZhu = xiBaoZhu;
    }

    public String getXiBaoZhu() 
    {
        return xiBaoZhu;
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
    public void setLiuSu(String liuSu) 
    {
        this.liuSu = liuSu;
    }

    public String getLiuSu() 
    {
        return liuSu;
    }
    public void setZhuWen(String zhuWen) 
    {
        this.zhuWen = zhuWen;
    }

    public String getZhuWen() 
    {
        return zhuWen;
    }
    public void setJinYangLiagn(String jinYangLiagn) 
    {
        this.jinYangLiagn = jinYangLiagn;
    }

    public String getJinYangLiagn() 
    {
        return jinYangLiagn;
    }
    public void setJianCeBoChang(String jianCeBoChang) 
    {
        this.jianCeBoChang = jianCeBoChang;
    }

    public String getJianCeBoChang() 
    {
        return jianCeBoChang;
    }
    public void setBaoLiuShiJian(String baoLiuShiJian) 
    {
        this.baoLiuShiJian = baoLiuShiJian;
    }

    public String getBaoLiuShiJian() 
    {
        return baoLiuShiJian;
    }
    public void setSePuTu(String sePuTu) 
    {
        this.sePuTu = sePuTu;
    }

    public String getSePuTu() 
    {
        return sePuTu;
    }
    public void setSePuYi(String sePuYi) 
    {
        this.sePuYi = sePuYi;
    }

    public String getSePuYi() 
    {
        return sePuYi;
    }
    public void setYangPinQian(String yangPinQian) 
    {
        this.yangPinQian = yangPinQian;
    }

    public String getYangPinQian() 
    {
        return yangPinQian;
    }
    public void setShenHe(Long shenHe) 
    {
        this.shenHe = shenHe;
    }

    public Long getShenHe() 
    {
        return shenHe;
    }
    public void setTypeId(String typeId) 
    {
        this.typeId = typeId;
    }

    public String getTypeId() 
    {
        return typeId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("weiId", getWeiId())
            .append("fenXiWu", getFenXiWu())
            .append("shouTiLeiXin", getShouTiLeiXin())
            .append("xiBaoZhu", getXiBaoZhu())
            .append("sePuZhu", getSePuZhu())
            .append("liuDongXiang", getLiuDongXiang())
            .append("liuSu", getLiuSu())
            .append("zhuWen", getZhuWen())
            .append("jinYangLiagn", getJinYangLiagn())
            .append("jianCeBoChang", getJianCeBoChang())
            .append("baoLiuShiJian", getBaoLiuShiJian())
            .append("sePuTu", getSePuTu())
            .append("sePuYi", getSePuYi())
            .append("yangPinQian", getYangPinQian())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("shenHe", getShenHe())
            .append("typeId", getTypeId())
            .toString();
    }
}
