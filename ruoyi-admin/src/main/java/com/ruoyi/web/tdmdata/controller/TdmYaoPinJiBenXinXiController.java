package com.ruoyi.web.tdmdata.controller;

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
import com.ruoyi.web.tdmdata.domain.TdmYaoPinJiBenXinXi;
import com.ruoyi.web.tdmdata.service.ITdmYaoPinJiBenXinXiService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药品基本信息管理Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYaoPinJiBenXinXi")
public class TdmYaoPinJiBenXinXiController extends BaseController
{
    @Autowired
    private ITdmYaoPinJiBenXinXiService tdmYaoPinJiBenXinXiService;

    /**
     * 查询药品基本信息管理列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        startPage();
        List<TdmYaoPinJiBenXinXi> list = tdmYaoPinJiBenXinXiService.selectTdmYaoPinJiBenXinXiList(tdmYaoPinJiBenXinXi);
        return getDataTable(list);
    }

    /**
     * 导出药品基本信息管理列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:export')")
    @Log(title = "药品基本信息管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        List<TdmYaoPinJiBenXinXi> list = tdmYaoPinJiBenXinXiService.selectTdmYaoPinJiBenXinXiList(tdmYaoPinJiBenXinXi);
        ExcelUtil<TdmYaoPinJiBenXinXi> util = new ExcelUtil<TdmYaoPinJiBenXinXi>(TdmYaoPinJiBenXinXi.class);
        util.exportExcel(response, list, "药品基本信息管理数据");
    }

    /**
     * 获取药品基本信息管理详细信息
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYaoPinJiBenXinXiService.selectTdmYaoPinJiBenXinXiById(id));
    }

    /**
     * 新增药品基本信息管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:add')")
    @Log(title = "药品基本信息管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        return toAjax(tdmYaoPinJiBenXinXiService.insertTdmYaoPinJiBenXinXi(tdmYaoPinJiBenXinXi));
    }

    /**
     * 修改药品基本信息管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:edit')")
    @Log(title = "药品基本信息管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYaoPinJiBenXinXi tdmYaoPinJiBenXinXi)
    {
        return toAjax(tdmYaoPinJiBenXinXiService.updateTdmYaoPinJiBenXinXi(tdmYaoPinJiBenXinXi));
    }

    /**
     * 删除药品基本信息管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoPinJiBenXinXi:remove')")
    @Log(title = "药品基本信息管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYaoPinJiBenXinXiService.deleteTdmYaoPinJiBenXinXiByIds(ids));
    }
}
