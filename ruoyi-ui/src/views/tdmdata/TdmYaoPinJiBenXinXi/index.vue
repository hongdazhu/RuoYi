<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="药品名称" prop="yaoPinMingCheng">
        <el-input
          v-model="queryParams.yaoPinMingCheng"
          placeholder="请输入药品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmYaoPinJiBenXinXiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="药品名称" align="center" prop="yaoPinMingCheng" />
      <el-table-column label="分子量" align="center" prop="fenZiLiang" />
      <el-table-column label="处理状态" align="center" key="shenHe" id="colourType">
        <template slot-scope="scope">
          <el-button type="success">
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 0 ">未审核</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 1 ">已初审</span>
            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 2 ">已终审</span>
          </el-button>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdmdata:TdmYaoPinJiBenXinXi:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改药品基本信息管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="药品名称" prop="yaoPinMingCheng">
          <el-input v-model="form.yaoPinMingCheng" placeholder="请输入药品名称" />
        </el-form-item>
<!--        <el-form-item label="药品号" prop="yaoPinNo">-->
<!--          <el-input v-model="form.yaoPinNo" placeholder="请输入药品号" />-->
<!--        </el-form-item>-->
        <el-form-item label="规格" prop="guiGe">
          <el-input v-model="form.guiGe" placeholder="请输入规格" />
        </el-form-item>
<!--        <el-form-item label="生产企业" prop="shengChanQiYe">-->
<!--          <el-input v-model="form.shengChanQiYe" placeholder="请输入生产企业" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="药品批准文号" prop="yaoPinPiZhunWenHao">-->
<!--          <el-input v-model="form.yaoPinPiZhunWenHao" type="textarea" placeholder="请输入内容" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="产品批号" prop="chanPinPiHao">-->
<!--          <el-input v-model="form.chanPinPiHao" type="textarea" placeholder="请输入内容" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="有效期" prop="youXiaoQi">-->
<!--          <el-input v-model="form.youXiaoQi" placeholder="请输入有效期" />-->
<!--        </el-form-item>-->
        <el-form-item label="主要成分" prop="zhuYaoChengFen">
          <el-input v-model="form.zhuYaoChengFen" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="适应症" prop="gongNengZhuZhi">
          <el-input v-model="form.gongNengZhuZhi" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="用法用量" prop="yongFa">
          <el-input v-model="form.yongFa" type="textarea" placeholder="请输入内容" />
        </el-form-item>
<!--        <el-form-item label="用量" prop="yongLiang">-->
<!--          <el-input v-model="form.yongLiang" type="textarea" placeholder="请输入内容" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="禁忌" prop="jinJi">-->
<!--          <el-input v-model="form.jinJi" type="textarea" placeholder="请输入内容" />-->
<!--        </el-form-item>-->
        <el-form-item label="不良反应" prop="zhuYiShiXiang">
          <el-input v-model="form.zhuYiShiXiang" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="分子量" prop="fenZiLiang">
          <el-input v-model="form.fenZiLiang" placeholder="请输入分子量" />
        </el-form-item>
        <el-form-item label="作用靶标" prop="zuoYongBaBiao">
          <el-input v-model="form.zuoYongBaBiao" placeholder="请输入作用靶标" />
        </el-form-item>
<!--        <el-form-item label="通用名" prop="tongYongMing">-->
<!--          <el-input v-model="form.tongYongMing" placeholder="请输入通用名" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="英文名称" prop="yingWenMingChen">-->
<!--          <el-input v-model="form.yingWenMingChen" placeholder="请输入英文名称" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="腹泻和药物性肝损伤" prop="buLiangFuXie">-->
<!--          <el-input v-model="form.buLiangFuXie" placeholder="请输入腹泻和药物性肝损伤" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="皮肤反应" prop="buLiangPiFu">-->
<!--          <el-input v-model="form.buLiangPiFu" placeholder="请输入皮肤反应" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="口腔粘膜病" prop="buLiangKouQiang">-->
<!--          <el-input v-model="form.buLiangKouQiang" placeholder="请输入口腔粘膜病" />-->
<!--        </el-form-item>-->
<!--        <el-form-item label="间质性肺疾病" prop="buLiangJiBing">-->
<!--          <el-input v-model="form.buLiangJiBing" placeholder="请输入间质性肺疾病" />-->
<!--        </el-form-item>-->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTdmYaoPinJiBenXinXi, getTdmYaoPinJiBenXinXi, delTdmYaoPinJiBenXinXi, addTdmYaoPinJiBenXinXi, updateTdmYaoPinJiBenXinXi,to_examine } from "@/api/tdmdata/TdmYaoPinJiBenXinXi";

export default {
  name: "TdmYaoPinJiBenXinXi",
  data() {
    return {
      typeIdArr: [
        {key: "10", label: "通用",},
        {key: "1001", label: "复杂体系",},
        {key: "1002", label: "肿瘤药物",},
        {key: "100101", label: "过敏物",}],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 药品基本信息管理表格数据
      TdmYaoPinJiBenXinXiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        yaoPinMingCheng: null,
        yaoPinNo: null,
        guiGe: null,
        shengChanQiYe: null,
        yaoPinPiZhunWenHao: null,
        chanPinPiHao: null,
        youXiaoQi: null,
        zhuYaoChengFen: null,
        gongNengZhuZhi: null,
        yongFa: null,
        yongLiang: null,
        jinJi: null,
        zhuYiShiXiang: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        shenHe: null,
        fenZiLiang: null,
        zuoYongBaBiao: null,
        tongYongMing: null,
        yingWenMingChen: null,
        buLiangFuXie: null,
        buLiangPiFu: null,
        buLiangKouQiang: null,
        buLiangJiBing: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询药品基本信息管理列表 */
    getList() {
      this.loading = true;
      listTdmYaoPinJiBenXinXi(this.queryParams).then(response => {
        this.TdmYaoPinJiBenXinXiList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        typeId: ['10'],
        yaoPinMingCheng: null,
        yaoPinNo: null,
        guiGe: null,
        shengChanQiYe: null,
        yaoPinPiZhunWenHao: null,
        chanPinPiHao: null,
        youXiaoQi: null,
        zhuYaoChengFen: null,
        gongNengZhuZhi: null,
        yongFa: null,
        yongLiang: null,
        jinJi: null,
        zhuYiShiXiang: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        shenHe: null,
        fenZiLiang: null,
        zuoYongBaBiao: null,
        tongYongMing: null,
        yingWenMingChen: null,
        buLiangFuXie: null,
        buLiangPiFu: null,
        buLiangKouQiang: null,
        buLiangJiBing: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加药品基本信息管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmYaoPinJiBenXinXi(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改药品基本信息管理";
      });
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_yao_pin_ji_ben_xin_xi');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_yao_pin_ji_ben_xin_xi');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmYaoPinJiBenXinXi(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmYaoPinJiBenXinXi(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除药品基本信息管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmYaoPinJiBenXinXi(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdmdata/TdmYaoPinJiBenXinXi/export', {
        ...this.queryParams
      }, `TdmYaoPinJiBenXinXi_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
