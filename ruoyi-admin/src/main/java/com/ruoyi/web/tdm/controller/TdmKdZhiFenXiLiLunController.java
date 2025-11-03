package com.ruoyi.web.tdm.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.tdm.domain.TdmKdZhiFenXiLiLun;
import com.ruoyi.web.tdm.service.ITdmKdZhiFenXiLiLunService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * KD值分析理论Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmKdZhiFenXiLiLun")
public class TdmKdZhiFenXiLiLunController extends BaseController
{
    @Autowired
    private ITdmKdZhiFenXiLiLunService tdmKdZhiFenXiLiLunService;

    /**
     * 查询KD值分析理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        startPage();
        List<TdmKdZhiFenXiLiLun> list = tdmKdZhiFenXiLiLunService.selectTdmKdZhiFenXiLiLunList(tdmKdZhiFenXiLiLun);
        return getDataTable(list);
    }

    /**
     * 导出KD值分析理论列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:export')")
    @Log(title = "KD值分析理论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        List<TdmKdZhiFenXiLiLun> list = tdmKdZhiFenXiLiLunService.selectTdmKdZhiFenXiLiLunList(tdmKdZhiFenXiLiLun);
        ExcelUtil<TdmKdZhiFenXiLiLun> util = new ExcelUtil<TdmKdZhiFenXiLiLun>(TdmKdZhiFenXiLiLun.class);
        util.exportExcel(response, list, "KD值分析理论数据");
    }

    /**
     * 获取KD值分析理论详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmKdZhiFenXiLiLunService.selectTdmKdZhiFenXiLiLunById(id));
    }

    /**
     * 新增KD值分析理论
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:add')")
    @Log(title = "KD值分析理论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        return toAjax(tdmKdZhiFenXiLiLunService.insertTdmKdZhiFenXiLiLun(tdmKdZhiFenXiLiLun));
    }

    /**
     * 修改KD值分析理论
     */
    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:edit')")
    @Log(title = "KD值分析理论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmKdZhiFenXiLiLun tdmKdZhiFenXiLiLun)
    {
        return toAjax(tdmKdZhiFenXiLiLunService.updateTdmKdZhiFenXiLiLun(tdmKdZhiFenXiLiLun));
    }

    /**
     * 删除KD值分析理论
     */
    @PreAuthorize("@ss.hasPermi('tdm:TdmKdZhiFenXiLiLun:remove')")
    @Log(title = "KD值分析理论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmKdZhiFenXiLiLunService.deleteTdmKdZhiFenXiLiLunByIds(ids));
    }
}
