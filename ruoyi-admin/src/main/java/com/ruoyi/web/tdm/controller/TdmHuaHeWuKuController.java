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
import com.ruoyi.web.tdm.domain.TdmHuaHeWuKu;
import com.ruoyi.web.tdm.service.ITdmHuaHeWuKuService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 *  ID-05 -23 化合物库Controller
 * 
 * @author ly
 * @date 2022-03-14
 */
@RestController
@RequestMapping("/tdm/TdmHuaHeWuKu")
public class TdmHuaHeWuKuController extends BaseController
{
    @Autowired
    private ITdmHuaHeWuKuService tdmHuaHeWuKuService;

    /**
     * 查询 ID-05 -23 化合物库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        startPage();
        List<TdmHuaHeWuKu> list = tdmHuaHeWuKuService.selectTdmHuaHeWuKuList(tdmHuaHeWuKu);
        return getDataTable(list);
    }

    /**
     * 导出 ID-05 -23 化合物库列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:export')")
    @Log(title = " ID-05 -23 化合物库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        List<TdmHuaHeWuKu> list = tdmHuaHeWuKuService.selectTdmHuaHeWuKuList(tdmHuaHeWuKu);
        ExcelUtil<TdmHuaHeWuKu> util = new ExcelUtil<TdmHuaHeWuKu>(TdmHuaHeWuKu.class);
        util.exportExcel(response, list, " ID-05 -23 化合物库数据");
    }

    /**
     * 获取 ID-05 -23 化合物库详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmHuaHeWuKuService.selectTdmHuaHeWuKuById(id));
    }

    /**
     * 新增 ID-05 -23 化合物库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:add')")
    @Log(title = " ID-05 -23 化合物库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        return toAjax(tdmHuaHeWuKuService.insertTdmHuaHeWuKu(tdmHuaHeWuKu));
    }

    /**
     * 修改 ID-05 -23 化合物库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:edit')")
    @Log(title = " ID-05 -23 化合物库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmHuaHeWuKu tdmHuaHeWuKu)
    {
        return toAjax(tdmHuaHeWuKuService.updateTdmHuaHeWuKu(tdmHuaHeWuKu));
    }

    /**
     * 删除 ID-05 -23 化合物库
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmHuaHeWuKu:remove')")
    @Log(title = " ID-05 -23 化合物库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmHuaHeWuKuService.deleteTdmHuaHeWuKuByIds(ids));
    }
}
