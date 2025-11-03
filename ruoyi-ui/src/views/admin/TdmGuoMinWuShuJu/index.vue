<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="mingCheng">
        <el-input
          v-model="queryParams.mingCheng"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="英文名" prop="yingWenMing">
        <el-input
          v-model="queryParams.yingWenMing"
          placeholder="请输入英文名"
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
          v-hasPermi="['admin:TdmGuoMinWuShuJu:add']"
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
          v-hasPermi="['admin:TdmGuoMinWuShuJu:edit']"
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
          v-hasPermi="['admin:TdmGuoMinWuShuJu:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['admin:TdmGuoMinWuShuJu:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="TdmGuoMinWuShuJuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="类型" prop="guoMinWuFenLei" >
        <template slot-scope="scope">
          <span v-if="scope.row.guoMinWuFenLei == 1">中药注射剂</span>
          <span v-if="scope.row.guoMinWuFenLei == 2">复杂体系目标物</span>
        </template>
      </el-table-column>
      <el-table-column label="名称" align="center" prop="mingCheng" />
      <el-table-column label="英文名" align="center" prop="yingWenMing" />
      <el-table-column label="状态" align="center" prop="zhuangTai" />
<!--      <el-table-column label="审核状态" align="center" prop="shenHe" />-->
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
            v-hasPermi="['admin:TdmGuoMinWuShuJu:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['admin:TdmGuoMinWuShuJu:remove']"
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

    <!-- 添加或修改过敏物数据库管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="类型" >
          <el-select v-model="form.guoMinWuFenLei" placeholder="请选择" style="width: 100%;">
            <el-option v-for="item in stateArr" :key="item.value" :label="item.label" :value="parseInt(item.value)">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="药物类型" prop="typeId">
          <el-checkbox-group v-model="form.typeId" @change="handleSelectionChange">
            <el-checkbox v-for="date in typeIdArr" :label="date.key" :key="date.key">{{date.label}}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="名称" prop="mingCheng">
          <el-input v-model="form.mingCheng" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="英文名" prop="yingWenMing">
          <el-input v-model="form.yingWenMing" placeholder="请输入英文名" />
        </el-form-item>
        <el-form-item label="详细内容" prop="xiangXiNeiRong">
          <el-input v-model="form.xiangXiNeiRong" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="组分" prop="zuFen">
          <el-input v-model="form.zuFen" placeholder="请输入组分" />
        </el-form-item>
        <el-form-item label="参考链接" prop="canKaoLianJie">
          <el-input v-model="form.canKaoLianJie" placeholder="请输入参考链接" />
        </el-form-item>
        <el-form-item label="参考附件">
          <file-upload v-model="form.canKaoFuJian"/>
        </el-form-item>
        <el-form-item label="状态" prop="zhuangTai">
          <el-input v-model="form.zhuangTai" placeholder="请输入状态" />
        </el-form-item>
        <el-form-item label="备注" prop="beiZhu">
          <el-input v-model="form.beiZhu" placeholder="请输入备注" />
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
import { listTdmGuoMinWuShuJu, getTdmGuoMinWuShuJu, delTdmGuoMinWuShuJu, addTdmGuoMinWuShuJu, updateTdmGuoMinWuShuJu ,to_examine} from "@/api/admin/TdmGuoMinWuShuJu";

export default {
  name: "TdmGuoMinWuShuJu",
  data() {
    return {
      stateArr: [
        {value: '1',label: '中药注射剂'},
        {value: '2',label: '复杂体系目标物'}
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
      // 过敏物数据库管理表格数据
      TdmGuoMinWuShuJuList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        typeId: [],
        guoMinWuFenLei: null,
        mingCheng: null,
        yingWenMing: null,
        xiangXiNeiRong: null,
        zuFen: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        updateById: null,
        updateByName: null,
        zhuangTai: null,
        beiZhu: null,
        shenHe: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        guoMinWuFenLei: [
          { required: true, message: "1：中药注射剂 2：复杂体系目标物不能为空", trigger: "blur" }
        ],
        mingCheng: [
          { required: true, message: "名称不能为空", trigger: "blur" }
        ],
        yingWenMing: [
          { required: true, message: "英文名不能为空", trigger: "blur" }
        ],
        xiangXiNeiRong: [
          { required: true, message: "详细内容不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询过敏物数据库管理列表 */
    getList() {
      this.loading = true;
      listTdmGuoMinWuShuJu(this.queryParams).then(response => {
        this.TdmGuoMinWuShuJuList = response.rows;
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
        typeId: [],
        guoMinWuFenLei: 1,
        mingCheng: null,
        yingWenMing: null,
        xiangXiNeiRong: null,
        zuFen: null,
        canKaoLianJie: null,
        canKaoFuJian: null,
        createById: null,
        createByName: null,
        createTime: null,
        updateById: null,
        updateByName: null,
        updateTime: null,
        zhuangTai: null,
        beiZhu: null,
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
      this.title = "添加过敏物数据库管理";
    },
    getValue: function(row) {
      // 修改值为已初审
      if (row.shenHe == 0){
        to_examine(row.id,1,'tdm_guo_min_wu_shu_ju');
        // 修改值为已终审
      } else if (row.shenHe == 1){
        to_examine(row.id,2,'tdm_guo_min_wu_shu_ju');
      } else if (row.shenHe == 2){
        this.$modal.msgSuccess("已终审！");
      }
      this.getList();
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getTdmGuoMinWuShuJu(id).then(response => {
        this.form = response.data;
        this.form.typeId = this.form.typeId.split(",");
        this.open = true;
        this.title = "修改过敏物数据库管理";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.form.typeId = this.form.typeId.join(",");
          if (this.form.id != null) {
            updateTdmGuoMinWuShuJu(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTdmGuoMinWuShuJu(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除过敏物数据库管理编号为"' + ids + '"的数据项？').then(function() {
        return delTdmGuoMinWuShuJu(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('admin/TdmGuoMinWuShuJu/export', {
        ...this.queryParams
      }, `TdmGuoMinWuShuJu_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
