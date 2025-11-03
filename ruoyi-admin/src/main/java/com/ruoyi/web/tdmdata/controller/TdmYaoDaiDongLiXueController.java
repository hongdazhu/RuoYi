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
import com.ruoyi.web.tdmdata.domain.TdmYaoDaiDongLiXue;
import com.ruoyi.web.tdmdata.service.ITdmYaoDaiDongLiXueService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药代动力学管理Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYaoDaiDongLiXue")
public class TdmYaoDaiDongLiXueController extends BaseController
{
    @Autowired
    private ITdmYaoDaiDongLiXueService tdmYaoDaiDongLiXueService;

    /**
     * 查询药代动力学管理列表
     */
    //  @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        startPage();
        List<TdmYaoDaiDongLiXue> list = tdmYaoDaiDongLiXueService.selectTdmYaoDaiDongLiXueList(tdmYaoDaiDongLiXue);
        return getDataTable(list);
    }

    /**
     * 导出药代动力学管理列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:export')")
    @Log(title = "药代动力学管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        List<TdmYaoDaiDongLiXue> list = tdmYaoDaiDongLiXueService.selectTdmYaoDaiDongLiXueList(tdmYaoDaiDongLiXue);
        ExcelUtil<TdmYaoDaiDongLiXue> util = new ExcelUtil<TdmYaoDaiDongLiXue>(TdmYaoDaiDongLiXue.class);
        util.exportExcel(response, list, "药代动力学管理数据");
    }

    /**
     * 获取药代动力学管理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYaoDaiDongLiXueService.selectTdmYaoDaiDongLiXueById(id));
    }

    /**
     * 新增药代动力学管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:add')")
    @Log(title = "药代动力学管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        return toAjax(tdmYaoDaiDongLiXueService.insertTdmYaoDaiDongLiXue(tdmYaoDaiDongLiXue));
    }

    /**
     * 修改药代动力学管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:edit')")
    @Log(title = "药代动力学管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYaoDaiDongLiXue tdmYaoDaiDongLiXue)
    {
        return toAjax(tdmYaoDaiDongLiXueService.updateTdmYaoDaiDongLiXue(tdmYaoDaiDongLiXue));
    }

    /**
     * 删除药代动力学管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYaoDaiDongLiXue:remove')")
    @Log(title = "药代动力学管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYaoDaiDongLiXueService.deleteTdmYaoDaiDongLiXueByIds(ids));
    }
}
