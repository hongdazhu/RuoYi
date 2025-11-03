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
import com.ruoyi.web.tdm.domain.TdmJiangXueTang;
import com.ruoyi.web.tdm.service.ITdmJiangXueTangService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药Controller
 * 
 * @author ly
 * @date 2022-03-11
 */
@RestController
@RequestMapping("/tdm/TdmJiangXueTang")
public class TdmJiangXueTangController extends BaseController
{
    @Autowired
    private ITdmJiangXueTangService tdmJiangXueTangService;

    /**
     * 查询ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:list')")
    @GetMapping("/list")
    public TableDataInfo list(TdmJiangXueTang tdmJiangXueTang)
    {
        startPage();
        List<TdmJiangXueTang> list = tdmJiangXueTangService.selectTdmJiangXueTangList(tdmJiangXueTang);
        return getDataTable(list);
    }

    /**
     * 导出ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药列表
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:export')")
    @Log(title = "ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TdmJiangXueTang tdmJiangXueTang)
    {
        List<TdmJiangXueTang> list = tdmJiangXueTangService.selectTdmJiangXueTangList(tdmJiangXueTang);
        ExcelUtil<TdmJiangXueTang> util = new ExcelUtil<TdmJiangXueTang>(TdmJiangXueTang.class);
        util.exportExcel(response, list, "ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药数据");
    }

    /**
     * 获取ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药详细信息
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(tdmJiangXueTangService.selectTdmJiangXueTangById(id));
    }

    /**
     * 新增ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:add')")
    @Log(title = "ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TdmJiangXueTang tdmJiangXueTang)
    {
        return toAjax(tdmJiangXueTangService.insertTdmJiangXueTang(tdmJiangXueTang));
    }

    /**
     * 修改ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:edit')")
    @Log(title = "ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TdmJiangXueTang tdmJiangXueTang)
    {
        return toAjax(tdmJiangXueTangService.updateTdmJiangXueTang(tdmJiangXueTang));
    }

    /**
     * 删除ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药
     */
//    @PreAuthorize("@ss.hasPermi('tdm:TdmJiangXueTang:remove')")
    @Log(title = "ID-05 -21 -39 降血糖药物,骨质疏松治疗药物及利尿药", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tdmJiangXueTangService.deleteTdmJiangXueTangByIds(ids));
    }
}
