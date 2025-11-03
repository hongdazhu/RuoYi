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
          v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:add']"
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
          v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:edit']"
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
          v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmZhongGuoYaoDianList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="化合物名称" align="center" prop="huaHeWuMingCheng" />
      <el-table-column label="含量测定" align="center" prop="hanLiangCeDing" />
<!--      <el-table-column label="审核" align="center" prop="shenHe" />-->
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
            v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['tdmdata:TdmZhongGuoYaoDian:remove']"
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

    <!-- 添加或修改中国药典数据库管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="化合物名称" prop="huaHeWuMingCheng">
          <el-input v-model="form.huaHeWuMingCheng" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="形状" prop="xingZhuang">
          <el-input v-model="form.xingZhuang" placeholder="请输入形状" />
        </el-form-item>
        <el-form-item label="物理特性" prop="wuLiTeXing">
          <el-input v-model="form.wuLiTeXing" type="textarea" placeholder="请输入物理特性" />
        </el-form-item>
        <el-form-item label="鉴别方法" prop="jianBieFangFa">
          <el-input v-model="form.jianBieFangFa" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="检查" prop="jianCha">
          <el-input v-model="form.jianCha" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="含量测定" prop="hanLiangCeDing">
          <el-input v-model="form.hanLiangCeDing" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="类别" prop="leiBie">
          <el-input v-model="form.leiBie" placeholder="请输入类别" />
        </el-form-item>
        <el-form-item label="贮藏" prop="zhuCang">
          <el-input v-model="form.zhuCang" placeholder="请输入贮藏" />
        </el-form-item>
        <el-form-item label="参考链接" prop="canKaoLianJie">
          <el-input v-model="form.canKaoLianJie" placeholder="请输入参考链接" />
        </el-form-item>
        <el-form-item label="参考附件">
          <file-upload v-model="form.canKaoFuJian"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTdmZhongGuoYaoDian, getTdmZhongGuoYaoDian, delTdmZhongGuoYaoDian, addTdmZhongGuoYaoDian, updateTdmZhongGuoYaoDian ,to_examine} from "@/api/tdmdata/TdmZhongGuoYaoDian";

export default {
  name: "TdmZhongGuoYaoDian",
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
      // 中国药典数据库管理表格数据
      TdmZhongGuoYaoDianList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        huaHeWuMingCheng: null,
        xingZhuang: null,
        wuLiTeXing: null,
        jianBieFangFa: null,
        jianCha: null,
        hanLiangCeDing: null,
        leiBie: null,
        zhuCang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        huaHeWuMingCheng: [
          { required: true, message: "化合物名称不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询中国药典数据库管理列表 */
    getList() {
      this.loading = true;
      listTdmZhongGuoYaoDian(this.queryParams).then(response => {
        this.TdmZhongGuoYaoDianList = response.rows;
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
        huaHeWuMingCheng: null,
        xingZhuang: null,
        wuLiTeXing: null,
        jianBieFangFa: null,
        jianCha: null,
        hanLiangCeDing: null,
        leiBie: null,
        zhuCang: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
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
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加中国药典数据库管理";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmZhongGuoYaoDian(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改中国药典数据库管理";
      });
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_zhong_guo_yao_dian');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_zhong_guo_yao_dian');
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
            updateTdmZhongGuoYaoDian(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmZhongGuoYaoDian(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除中国药典数据库管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmZhongGuoYaoDian(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('tdmdata/TdmZhongGuoYaoDian/export', {
        ...this.queryParams
      }, `TdmZhongGuoYaoDian_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
