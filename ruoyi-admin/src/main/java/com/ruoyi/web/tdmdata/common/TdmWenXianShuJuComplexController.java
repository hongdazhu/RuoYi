package com.ruoyi.web.tdmdata.common;

import com.jhlabs.image.ShineFilter;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.web.tdmdata.domain.TdmWenXianShuJu;
import com.ruoyi.web.tdmdata.service.ITdmWenXianShuJuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 文献数据库管理Controller
 * 复杂样品 Complex
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdmdata/TdmWenXianShuJuComplex")
public class TdmWenXianShuJuComplexController extends BaseController
{
    @Autowired
    private ITdmWenXianShuJuService tdmWenXianShuJuService;

    /**
     * 查询    复杂样品管理列表
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmWenXianShuJu tdmWenXianShuJu)
    {
        // 获取当前登录人
        String username = SecurityUtils.getUsername();
        startPage();
        List<TdmWenXianShuJu> list = tdmWenXianShuJuService.selectTdmWenXianShuJuListComplex(tdmWenXianShuJu);
        return getDataTable(list);
    }

    /**
     * 导出文献数据库管理列表
     */
    // @PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:export')")
    @Log(title = "文献数据库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmWenXianShuJu tdmWenXianShuJu)
    {
        List<TdmWenXianShuJu> list = tdmWenXianShuJuService.selectTdmWenXianShuJuList(tdmWenXianShuJu);
        ExcelUtil<TdmWenXianShuJu> util = new ExcelUtil<TdmWenXianShuJu>(TdmWenXianShuJu.class);
        util.exportExcel(response, list, "文献数据库管理数据");
    }

    /**
     * 获取文献数据库管理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmWenXianShuJuService.selectTdmWenXianShuJuById(id));
    }

    /**
     * 新增文献数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:add')")
    @Log(title = "文献数据库管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmWenXianShuJu tdmWenXianShuJu)
    {
        return toAjax(tdmWenXianShuJuService.insertTdmWenXianShuJuComplex(tdmWenXianShuJu));
    }

    /**
     * 修改文献数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:edit')")
    @Log(title = "文献数据库管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmWenXianShuJu tdmWenXianShuJu)
    {
        return toAjax(tdmWenXianShuJuService.updateTdmWenXianShuJu(tdmWenXianShuJu));
    }

    /**
     * 删除文献数据库管理
     */
    //@PreAuthorize("@ss.hasPermi('tdmdata:TdmWenXianShuJu:remove')")
    @Log(title = "文献数据库管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmWenXianShuJuService.deleteTdmWenXianShuJuByIds(ids));
    }
}
