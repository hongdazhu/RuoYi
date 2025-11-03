<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item>
<!--        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>-->
<!--        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>-->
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
          v-hasPermi="['admin:TdmCmcZhuangBei:add']"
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
          v-hasPermi="['admin:TdmCmcZhuangBei:edit']"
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
          v-hasPermi="['admin:TdmCmcZhuangBei:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:TdmCmcZhuangBei:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmCmcZhuangBeiList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="yiQiLeiXing" >
        <template slot-scope="scope">
          <span v-if="scope.row.yiQiLeiXing == 1">CMC 复杂体系目标分析仪</span>
          <span v-if="scope.row.yiQiLeiXing == 2">中药注射液类过敏物分析仪</span>
          <span v-if="scope.row.yiQiLeiXing == 3">配体/受体作用分析仪</span>
          <span v-if="scope.row.yiQiLeiXing == 4">CMC 2D/TDM仪</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="仪器图片" align="center" prop="yiQiTuPian" width="100">-->
<!--        <template slot-scope="scope">-->
<!--          <image-preview :src="scope.row.yiQiTuPian" :width="50" :height="50"/>-->
<!--        </template>-->
<!--      </el-table-column>-->
<!--      <el-table-column label="创建人" align="center" prop="createByName" />-->
<!--      <el-table-column label="修改人" align="center" prop="updateByName" />-->
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
<!--      <el-table-column label="审核状态" align="center" key="shenHe" id="colourType">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button type="success">-->
<!--            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 0 ">未审核</span>-->
<!--            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 1 ">已初审</span>-->
<!--            <span @click="getValue(scope.row)" v-if="scope.row.shenHe == 2 ">已终审</span>-->
<!--          </el-button>-->
<!--        </template>-->
<!--      </el-table-column>-->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['admin:TdmCmcZhuangBei:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:TdmCmcZhuangBei:remove']"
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
    <div class="orderInfo">
    <!-- 添加或修改CMC装备对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body="false">
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="类型" >
          <el-select v-model="form.yiQiLeiXing" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="仪器图片">
          <image-upload v-model="form.yiQiTuPian"/>
        </el-form-item>
        <el-form-item label="仪器用途及介绍" prop="yiQiYongTu">
          <el-input v-model="form.yiQiYongTu" type="textarea" placeholder="请输入内容" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    </div>
  </div>
</template>

<script>
import { listTdmCmcZhuangBei, getTdmCmcZhuangBei, delTdmCmcZhuangBei, addTdmCmcZhuangBei, updateTdmCmcZhuangBei,to_examine } from "@/api/admin/TdmCmcZhuangBei";

export default {
  name: "TdmCmcZhuangBei",
  data() {
    return {
      stateArr: [
        {value: '1',label: 'CMC 复杂体系目标分析仪'},
        {value: '2',label: '中药注射液类过敏物分析仪'},
        {value: '3',label: '配体/受体作用分析仪'},
        {value: '4',label: 'CMC 2D/TDM仪'}
      ],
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
      // CMC装备表格数据
      TdmCmcZhuangBeiList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        yiQiLeiXing: null,
        yiQiTuPian: null,
        yiQiYongTu: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        typeId: [],
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        yiQiLeiXing: [
          { required: true, message: "1:CMC 复杂体系目标分析仪 2: 中药注射液类过敏物分析仪3:配体/受体作用分析仪 4:CMC 2D/TDM仪不能为空", trigger: "change" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询CMC装备列表 */
    getList() {
      this.loading = true;
      listTdmCmcZhuangBei(this.queryParams).then(response => {
        this.TdmCmcZhuangBeiList = response.rows;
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
        yiQiLeiXing: 1,
        yiQiTuPian: null,
        yiQiYongTu: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        typeId: ['10'],
        shenHe: null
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
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_cmc_zhuang_bei');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_cmc_zhuang_bei');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加CMC装备";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmCmcZhuangBei(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改CMC装备";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmCmcZhuangBei(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmCmcZhuangBei(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除CMC装备编号为"' + ids + '"的数据项？').then(function() {
        return delTdmCmcZhuangBei(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('admin/TdmCmcZhuangBei/export', {
        ...this.queryParams
      }, `TdmCmcZhuangBei_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style scoped>
  .orderInfo /deep/ .el-form-item {margin-bottom:0;}
</style>
