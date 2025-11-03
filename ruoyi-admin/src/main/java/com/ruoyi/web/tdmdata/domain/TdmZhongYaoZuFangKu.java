package com.ruoyi.web.tdmdata.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 中药组方剂对象 tdm_zhong_yao_zu_fang_ku
 * 
 * @author ly
 * @date 2022-03-14
 */
public class TdmZhongYaoZuFangKu extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 类型 */
    @Excel(name = "类型")
    private String typeId;

    /** 中文名称 */
    @Excel(name = "中文名称")
    private String zhongWenMingCheng;

    /** 英文名称 */
    @Excel(name = "英文名称")
    private String yingWenMingCheng;

    /** CAS登录号 */
    @Excel(name = "CAS登录号")
    private String dengLuHao;

    /** 分子式 */
    @Excel(name = "分子式")
    private String fenZiShi;

    /** 分子量 */
    @Excel(name = "分子量")
    private String fenZiLiang;

    /** 物理化学性质 */
    @Excel(name = "物理化学性质")
    private String wuLiHuaXueXingZhi;

    /** 生物活性数据 */
    @Excel(name = "生物活性数据")
    private String shengWuHuoXingShuJu;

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
    public void setZhongWenMingCheng(String zhongWenMingCheng) 
    {
        this.zhongWenMingCheng = zhongWenMingCheng;
    }

    public String getZhongWenMingCheng() 
    {
        return zhongWenMingCheng;
    }
    public void setYingWenMingCheng(String yingWenMingCheng) 
    {
        this.yingWenMingCheng = yingWenMingCheng;
    }

    public String getYingWenMingCheng() 
    {
        return yingWenMingCheng;
    }
    public void setDengLuHao(String dengLuHao) 
    {
        this.dengLuHao = dengLuHao;
    }

    public String getDengLuHao() 
    {
        return dengLuHao;
    }
    public void setFenZiShi(String fenZiShi) 
    {
        this.fenZiShi = fenZiShi;
    }

    public String getFenZiShi() 
    {
        return fenZiShi;
    }
    public void setFenZiLiang(String fenZiLiang) 
    {
        this.fenZiLiang = fenZiLiang;
    }

    public String getFenZiLiang() 
    {
        return fenZiLiang;
    }
    public void setWuLiHuaXueXingZhi(String wuLiHuaXueXingZhi) 
    {
        this.wuLiHuaXueXingZhi = wuLiHuaXueXingZhi;
    }

    public String getWuLiHuaXueXingZhi() 
    {
        return wuLiHuaXueXingZhi;
    }
    public void setShengWuHuoXingShuJu(String shengWuHuoXingShuJu) 
    {
        this.shengWuHuoXingShuJu = shengWuHuoXingShuJu;
    }

    public String getShengWuHuoXingShuJu() 
    {
        return shengWuHuoXingShuJu;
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
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("zhongWenMingCheng", getZhongWenMingCheng())
            .append("yingWenMingCheng", getYingWenMingCheng())
            .append("dengLuHao", getDengLuHao())
            .append("fenZiShi", getFenZiShi())
            .append("fenZiLiang", getFenZiLiang())
            .append("wuLiHuaXueXingZhi", getWuLiHuaXueXingZhi())
            .append("shengWuHuoXingShuJu", getShengWuHuoXingShuJu())
            .append("shenHe", getShenHe())
            .toString();
    }
}
