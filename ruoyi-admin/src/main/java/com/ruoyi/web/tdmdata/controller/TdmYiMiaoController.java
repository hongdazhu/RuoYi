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
import com.ruoyi.web.tdmdata.domain.TdmYiMiao;
import com.ruoyi.web.tdmdata.service.ITdmYiMiaoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 疫苗Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmYiMiao")
public class TdmYiMiaoController extends BaseController
{
    @Autowired
    private ITdmYiMiaoService tdmYiMiaoService;

    /**
     * 查询疫苗列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmYiMiao tdmYiMiao)
    {
        startPage();
        List<TdmYiMiao> list = tdmYiMiaoService.selectTdmYiMiaoList(tdmYiMiao);
        return getDataTable(list);
    }

    /**
     * 导出疫苗列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:export')")
    @Log(title = "疫苗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmYiMiao tdmYiMiao)
    {
        List<TdmYiMiao> list = tdmYiMiaoService.selectTdmYiMiaoList(tdmYiMiao);
        ExcelUtil<TdmYiMiao> util = new ExcelUtil<TdmYiMiao>(TdmYiMiao.class);
        util.exportExcel(response, list, "疫苗数据");
    }

    /**
     * 获取疫苗详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmYiMiaoService.selectTdmYiMiaoById(id));
    }

    /**
     * 新增疫苗
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:add')")
    @Log(title = "疫苗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmYiMiao tdmYiMiao)
    {
        return toAjax(tdmYiMiaoService.insertTdmYiMiao(tdmYiMiao));
    }

    /**
     * 修改疫苗
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:edit')")
    @Log(title = "疫苗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmYiMiao tdmYiMiao)
    {
        return toAjax(tdmYiMiaoService.updateTdmYiMiao(tdmYiMiao));
    }

    /**
     * 删除疫苗
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmYiMiao:remove')")
    @Log(title = "疫苗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmYiMiaoService.deleteTdmYiMiaoByIds(ids));
    }
}
