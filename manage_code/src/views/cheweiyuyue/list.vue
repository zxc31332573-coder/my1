<template>
  <div>
    <div class="center_view">
      <div class="list_search_view">
        <el-form :model="searchQuery" class="search_form">
          <div class="search_view">
            <div class="search_label">
              车位编号：
            </div>
            <div class="search_box">
              <el-input v-model="searchQuery.cheweibianhao" class="search_inp" clearable
                        placeholder="车位编号">
              </el-input>
            </div>
          </div>
          <div class="search_view">
            <div class="search_label">
              审核状态：
            </div>
            <div class="search_box">
              <el-select
                  v-model="searchQuery.sfsh"
                  class="search_sel"
                  clearable
                  placeholder="审核状态"
              >
                <el-option v-for="item in approvalLists" :label="item" :value="item"></el-option>
              </el-select>
            </div>
          </div>
          <div class="search_btn_view">
            <el-button class="search_btn" size="small" type="primary" @click="searchClick()">搜索</el-button>
          </div>
        </el-form>
        <div class="btn_view">
          <el-button v-if="btnAuth('cheweiyuyue','新增')" class="add_btn" type="success" @click="addClick">
            新增
          </el-button>
          <el-button v-if="btnAuth('cheweiyuyue','删除')" :disabled="selRows.length?false:true" class="del_btn" type="danger"
                     @click="delClick(null)">
            删除
          </el-button>
        </div>
      </div>
      <el-table
          v-if="btnAuth('cheweiyuyue','查看')"
          ref="table"
          v-loading="listLoading"
          :data="list"
          :stripe='false'
          border
          @selection-change="handleSelectionChange"
          @row-click="listChange">
        <el-table-column :resizable='true' align="left" header-align="left" type="selection" width="55"/>
        <el-table-column :resizable='true' align="left" header-align="left" label="序号" width="70">
          <template #default="scope">{{ (listQuery.page - 1) * listQuery.limit + scope.$index + 1 }}</template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="车位编号"
                         min-width="140"
                         prop="cheweibianhao">
          <template #default="scope">
            {{ scope.row.cheweibianhao }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="车位位置"
                         min-width="140"
                         prop="cheweiweizhi">
          <template #default="scope">
            {{ scope.row.cheweiweizhi }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="预约时间段"
                         min-width="140"
                         prop="yuyueshijianduan">
          <template #default="scope">
            {{ scope.row.yuyueshijianduan }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="预约时间"
                         min-width="140"
                         prop="yuyueshijian">
          <template #default="scope">
            {{ scope.row.yuyueshijian }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="价格"
                         min-width="140"
                         prop="jiage">
          <template #default="scope">
            {{ scope.row.jiage }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="用户账号"
                         min-width="140"
                         prop="yonghuzhanghao">
          <template #default="scope">
            {{ scope.row.yonghuzhanghao }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="用户姓名"
                         min-width="140"
                         prop="yonghuxingming">
          <template #default="scope">
            {{ scope.row.yonghuxingming }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="车牌号"
                         min-width="140"
                         prop="chepaihao">
          <template #default="scope">
            {{ scope.row.chepaihao }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="车位图片" min-width="140"
                         width="120">
          <template #default="scope">
            <div v-if="scope.row.cheweitupian">
              <el-image v-if="scope.row.cheweitupian.substring(0,4)=='http'" :preview-src-list="[scope.row.cheweitupian.split(',')[0]]"
                        :src="scope.row.cheweitupian.split(',')[0]"
                        preview-teleported style="width:100px;height:100px"></el-image>
              <el-image v-else :preview-src-list="[$config.url+scope.row.cheweitupian.split(',')[0]]"
                        :src="$config.url+scope.row.cheweitupian.split(',')[0]"
                        preview-teleported style="width:100px;height:100px">
              </el-image>
            </div>
            <div v-else>无图片</div>
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="状态"
                         min-width="140"
                         prop="zhuangtai">
          <template #default="scope">
            {{ scope.row.zhuangtai }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="审核回复"
                         min-width="140">
          <template #default="scope">
            {{ scope.row.shhf }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="审核状态" min-width="140"
                         prop="sfsh">
          <template #default="scope">
            <div v-if="scope.row.sfsh=='是'" style="text-align: center">
              <img src="@/assets/img/pass.png" style="width: 50px;"/>
              <div>通过</div>
            </div>
            <div v-else-if="scope.row.sfsh=='否'" style="text-align: center">
              <img src="@/assets/img/reject.png" style="width: 50px;"/>
              <div>未通过</div>
            </div>
            <div v-else style="text-align: center">
              <img src="@/assets/img/wait.png" style="width: 50px;"/>
              <div>待审核</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column v-if="btnAuth('cheweiyuyue','审核')" :resizable='true' :sortable='true' align="left"
                         header-align="left" label="审核">
          <template #default="scope">
            <el-button v-if="scope.row.sfsh!='是'" link @click="approvalClick(scope.row)">审核</el-button>
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="操作" width="300">
          <template #default="scope">
            <el-button v-if=" btnAuth('cheweiyuyue','查看')" class="view_btn" type="info"
                       @click="infoClick(scope.row.id)">
              详情
            </el-button>
            <el-button v-if=" btnAuth('cheweiyuyue','修改')" class="edit_btn" type="primary"
                       @click="editClick(scope.row.id)">
              修改
            </el-button>
            <el-button v-if="btnAuth('cheweiyuyue','删除')" class="del_btn" type="danger"
                       @click="delClick(scope.row.id)">
              删除
            </el-button>
            <el-button v-if="btnAuth('cheweiyuyue','取消')" class="cross_btn" type="success"
                       @click="quxiaojiluCrossAddOrUpdateHandler(scope.row,'cross','否','','zhuangtai','已取消','已取消,正常'.split(',')[0])">
              取消
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
          v-model:current-page="listQuery.page"
          :hide-on-single-page="false"
          :layout="layouts.join(',')"
          :page-size="listQuery.limit"
          :page-sizes="[10, 20, 30, 40, 50, 100]"
          :style='{}'
          :total="total"
          background
          next-text="➨"
          prev-text="➨"
          @size-change="sizeChange"
          @current-change="currentChange"/>
    </div>
    <formModel ref="formRef" @formModelChange="formModelChange"></formModel>
    <Approval ref="approvalRef" :tableName="tableName" @shChange="shChange"></Approval>
    <quxiaojiluFormModel ref="quxiaojiluFormModelRef" @formModelChange="formModelChange"></quxiaojiluFormModel>
  </div>
</template>
<script setup>
import axios from 'axios'
import {computed, getCurrentInstance, nextTick, onMounted, ref,} from 'vue'
import {useRoute} from 'vue-router'
import {ElMessageBox} from 'element-plus'
import {useStore} from 'vuex';
import formModel from './formModel.vue'
//审核
import Approval from '@/components/common/approval.vue'
import quxiaojiluFormModel from '@/views/quxiaojilu/formModel'

const store = useStore()
const user = computed(() => store.getters['user/session'])
const avatar = ref(store.state.user.avatar)
const context = getCurrentInstance()?.appContext.config.globalProperties;
//基础信息

const tableName = 'cheweiyuyue'
const formName = '车位预约'
const route = useRoute()
//基础信息
onMounted(() => {
})
//列表数据
const list = ref(null)
const table = ref(null)
const listQuery = ref({
  page: 1,
  limit: 20,
  sort: 'id',
  order: 'desc'
})
const searchQuery = ref({})
const selRows = ref([])
const listLoading = ref(false)
const listChange = (row) => {
  nextTick(() => {
    //table.value.clearSelection()
    table.value.toggleRowSelection(row)
  })
}
//列表
const getList = () => {
  listLoading.value = true
  let params = JSON.parse(JSON.stringify(listQuery.value))
  params['sort'] = 'id'
  params['order'] = 'desc'
  if (searchQuery.value.cheweibianhao && searchQuery.value.cheweibianhao != '') {
    params['cheweibianhao'] = '%' + searchQuery.value.cheweibianhao + '%'
  }
  if (searchQuery.value.sfsh && searchQuery.value.sfsh != '') {
    params['sfsh'] = searchQuery.value.sfsh
  }
  context.$http({
    url: `${tableName}/page`,
    method: 'get',
    params: params
  }).then(res => {
    listLoading.value = false
    list.value = res.data.data.list
    total.value = Number(res.data.data.total)
  })
}
//删
const delClick = (id) => {
  let ids = ref([])
  if (id) {
    ids.value = [id]
  } else {
    if (selRows.value.length) {
      for (let x in selRows.value) {
        ids.value.push(selRows.value[x].id)
      }
    } else {
      return false
    }
  }
  ElMessageBox.confirm(`是否删除选中${formName}`, '提示', {
    confirmButtonText: '是',
    cancelButtonText: '否',
    type: 'warning',
  }).then(() => {
    context.$http({
      url: `${tableName}/delete`,
      method: 'post',
      data: ids.value
    }).then(res => {
      context?.$toolUtil.message('删除成功', 'success', () => {
        getList()
      })
    })
  })
}
//多选
const handleSelectionChange = (e) => {
  selRows.value = e
}
//列表数据
//分页
const total = ref(0)
const layouts = ref(["total", "prev", "pager", "next", "sizes", "jumper"])
const sizeChange = (size) => {
  listQuery.value.limit = size
  getList()
}
const currentChange = (page) => {
  listQuery.value.page = page
  getList()
}
//分页
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
const shChange = async (type, row) => {
  searchClick()
}
//搜索
const searchClick = () => {
  listQuery.value.page = 1
  getList()
}
//表单
const formRef = ref(null)
const formModelChange = () => {
  searchClick()
}
const addClick = () => {
  formRef.value.init()
}
const editClick = (id = null) => {
  if (id) {
    formRef.value.init(id, 'edit')
    return
  }
  if (selRows.value.length) {
    formRef.value.init(selRows.value[0].id, 'edit')
  }
}

const infoClick = (id = null) => {
  if (id) {
    formRef.value.init(id, 'info')
  } else if (selRows.value.length) {
    formRef.value.init(selRows.value[0].id, 'info')
  }
}
// 表单
// 预览文件
const preClick = (file) => {
  if (!file) {
    context?.$toolUtil.message('文件不存在', 'error')
  }
  window.open(context?.$config.url + file)
}
// 下载文件
const download = (file) => {
  if (!file) {
    context?.$toolUtil.message('文件不存在', 'error')
  }
  let arr = file.replace(new RegExp('file/', "g"), "")
  axios.get((location.href.split(context?.$config.name).length > 1 ? location.href.split(context?.$config.name)[0] : '') + context?.$config.name + '/file/download?fileName=' + arr, {
    headers: {
      token: context?.$toolUtil.storageGet('Token')
    },
    responseType: "blob"
  }).then(({
             data
           }) => {
    const binaryData = [];
    binaryData.push(data);
    const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
      type: 'application/pdf;chartset=UTF-8'
    }))
    const a = document.createElement('a')
    a.href = objectUrl
    a.download = arr
    // a.click()
    // 下面这个写法兼容火狐
    a.dispatchEvent(new MouseEvent('click', {
      bubbles: true,
      cancelable: true,
      view: window
    }))
    window.URL.revokeObjectURL(data)
  })
}

const approvalRef = ref(null)
const approvalClick = (row) => {
  let params = {
    id: row.id,
    cheweibianhao: row.cheweibianhao,
    cheweiweizhi: row.cheweiweizhi,
    yuyueshijianduan: row.yuyueshijianduan,
    yuyueshijian: row.yuyueshijian,
    jiage: row.jiage,
    yonghuzhanghao: row.yonghuzhanghao,
    yonghuxingming: row.yonghuxingming,
    chepaihao: row.chepaihao,
    cheweitupian: row.cheweitupian,
    sfsh: row.sfsh,
    shhf: row.shhf,
    zhuangtai: row.zhuangtai,
  }
  nextTick(() => {
    approvalRef.value.approvalClick(params)
  })
}

const quxiaojiluFormModelRef = ref(null)
const quxiaojiluCrossAddOrUpdateHandler = (row, type, crossOptAudit, crossOptPay, statusColumnName, tips, statusColumnValue) => {
  if (crossOptAudit == '是' && row.sfsh != '是') {
    context?.$toolUtil.message('请审核通过后再操作！', 'error')
    return
  }
  if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
    var obj = row
    for (var o in obj) {
      if (o == statusColumnName && obj[o] == statusColumnValue) {
        context?.$toolUtil.message(tips, 'error')
        return;
      }
    }
  }
  nextTick(() => {
    quxiaojiluFormModelRef.value.init(row.id, 'cross', '取消', row, 'cheweiyuyue', statusColumnName, tips, statusColumnValue)
  })
}
//查询审核状态列表
const approvalLists = ref([])
//初始化
const init = () => {
  approvalLists.value = "是,否,待审核".split(',');
  getList()
}
init()
</script>
<style lang="scss" scoped>

// 操作盒子
.list_search_view {
  // 搜索盒子
  .search_form {
    // 子盒子
    .search_view {
      // 搜索label
      .search_label {
      }

      // 搜索item
      .search_box {
        // 输入框
        :deep(.search_inp) {
        }

        // 下拉框
        :deep(.search_sel) {
          //去掉默认样式
          .select-trigger {
            height: 100%;

            .el-input {
              height: 100%;
            }
          }
        }
      }
    }

    // 搜索按钮盒子
    .search_btn_view {
      // 搜索按钮
      .search_btn {
      }

      // 搜索按钮-悬浮
      .search_btn:hover {
      }
    }
  }

  //头部按钮盒子
  .btn_view {
    // 其他
    :deep(.el-button--default) {
    }

    // 其他-悬浮
    :deep(.el-button--default:hover) {
    }

    // 新增
    :deep(.el-button--success) {
    }

    // 新增-悬浮
    :deep(.el-button--success:hover) {
    }

    // 删除
    :deep(.el-button--danger) {
    }

    // 删除-悬浮
    :deep(.el-button--danger:hover) {
    }

    // 统计
    :deep(.el-button--warning) {
    }

    // 统计-悬浮
    :deep(.el-button--warning:hover) {
    }
  }
}

// 表格样式
.el-table {
  :deep(.el-table__header-wrapper) {
    thead {
      tr {
        th {
          .cell {
          }
        }
      }
    }
  }

  :deep(.el-table__body-wrapper) {
    tbody {
      tr {
        td {
          .cell {
            // 编辑
            .el-button--primary {
            }

            // 编辑-悬浮
            .el-button--primary:hover {
            }

            // 详情
            .el-button--info {
            }

            // 详情-悬浮
            .el-button--info:hover {
            }

            // 删除
            .el-button--danger {
            }

            // 删除-悬浮
            .el-button--danger:hover {
            }

            // 跨表
            .el-button--success {
            }

            // 跨表-悬浮
            .el-button--success:hover {
            }

            // 操作
            .el-button--warning {
            }

            // 操作-悬浮
            .el-button--warning:hover {
            }
          }
        }
      }

      tr:hover {
        td {
        }
      }
    }
  }
}

// 分页器
.el-pagination {
  // 总页码
  :deep(.el-pagination__total) {
  }

  // 上一页
  :deep(.btn-prev) {
  }

  // 下一页
  :deep(.btn-next) {
  }

  // 上一页禁用
  :deep(.btn-prev:disabled) {
  }

  // 下一页禁用
  :deep(.btn-next:disabled) {
  }

  // 页码
  :deep(.el-pager) {
    // 数字
    .number {
    }

    // 数字悬浮
    .number:hover {
    }

    // 选中
    .number.is-active {
    }
  }

  // sizes
  :deep(.el-pagination__sizes) {
    display: inline-block;
    vertical-align: top;
    font-size: 13px;
    line-height: 28px;
    height: 28px;

    .el-select {
    }
  }

  // 跳页
  :deep(.el-pagination__jump) {
    // 输入框
    .el-input {
    }
  }
}
</style>
