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
import com.ruoyi.web.tdm.domain.TdmSePuYi;
import com.ruoyi.web.tdm.service.ITdmSePuYiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 色谱仪Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdm/TdmSePuYi")
public class TdmSePuYiController extends BaseController
{
    @Autowired
    private ITdmSePuYiService tdmSePuYiService;

    /**
     * 查询色谱仪列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmSePuYi tdmSePuYi)
    {
        startPage();
        List<TdmSePuYi> list = tdmSePuYiService.selectTdmSePuYiList(tdmSePuYi);
        return getDataTable(list);
    }

    /**
     * 导出色谱仪列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:export')")
    @Log(title = "色谱仪", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmSePuYi tdmSePuYi)
    {
        List<TdmSePuYi> list = tdmSePuYiService.selectTdmSePuYiList(tdmSePuYi);
        ExcelUtil<TdmSePuYi> util = new ExcelUtil<TdmSePuYi>(TdmSePuYi.class);
        util.exportExcel(response, list, "色谱仪数据");
    }

    /**
     * 获取色谱仪详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmSePuYiService.selectTdmSePuYiById(id));
    }

    /**
     * 新增色谱仪
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:add')")
    @Log(title = "色谱仪", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmSePuYi tdmSePuYi)
    {
        return toAjax(tdmSePuYiService.insertTdmSePuYi(tdmSePuYi));
    }

    /**
     * 修改色谱仪
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:edit')")
    @Log(title = "色谱仪", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmSePuYi tdmSePuYi)
    {
        return toAjax(tdmSePuYiService.updateTdmSePuYi(tdmSePuYi));
    }

    /**
     * 删除色谱仪
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmSePuYi:remove')")
    @Log(title = "色谱仪", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmSePuYiService.deleteTdmSePuYiByIds(ids));
    }
}
