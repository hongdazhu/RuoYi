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
import com.ruoyi.web.tdm.domain.TdmHplcMsTof;
import com.ruoyi.web.tdm.service.ITdmHplcMsTofService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * HPLC-MS/TOFController
 *
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmHplcMsTof")
public class TdmHplcMsTofController extends BaseController
{
    @Autowired
    private ITdmHplcMsTofService tdmHplcMsTofService;

    /**
     * 查询HPLC-MS/TOF列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmHplcMsTof tdmHplcMsTof)
    {
        startPage();
        List<TdmHplcMsTof> list = tdmHplcMsTofService.selectTdmHplcMsTofList(tdmHplcMsTof);
        return getDataTable(list);
    }

    /**
     * 导出HPLC-MS/TOF列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:export')")
    @Log(title = "HPLC-MS/TOF", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmHplcMsTof tdmHplcMsTof)
    {
        List<TdmHplcMsTof> list = tdmHplcMsTofService.selectTdmHplcMsTofList(tdmHplcMsTof);
        ExcelUtil<TdmHplcMsTof> util = new ExcelUtil<TdmHplcMsTof>(TdmHplcMsTof.class);
        util.exportExcel(response, list, "HPLC-MS/TOF数据");
    }

    /**
     * 获取HPLC-MS/TOF详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmHplcMsTofService.selectTdmHplcMsTofById(id));
    }

    /**
     * 新增HPLC-MS/TOF
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:add')")
    @Log(title = "HPLC-MS/TOF", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmHplcMsTof tdmHplcMsTof)
    {
        return toAjax(tdmHplcMsTofService.insertTdmHplcMsTof(tdmHplcMsTof));
    }

    /**
     * 修改HPLC-MS/TOF
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:edit')")
    @Log(title = "HPLC-MS/TOF", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmHplcMsTof tdmHplcMsTof)
    {
        return toAjax(tdmHplcMsTofService.updateTdmHplcMsTof(tdmHplcMsTof));
    }

    /**
     * 删除HPLC-MS/TOF
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHplcMsTof:remove')")
    @Log(title = "HPLC-MS/TOF", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmHplcMsTofService.deleteTdmHplcMsTofByIds(ids));
    }
}
