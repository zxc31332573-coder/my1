<template>
  <div>
    <div class="center_view">
      <div class="list_search_view">
        <el-form :model="searchQuery" class="search_form">
          <div class="search_view">
            <div class="search_label">
              车牌号：
            </div>
            <div class="search_box">
              <el-input v-model="searchQuery.chepaihao" class="search_inp" clearable
                        placeholder="车牌号">
              </el-input>
            </div>
          </div>
          <div class="search_view">
            <div class="search_label">
              支付状态：
            </div>
            <div class="search_box">
              <el-select
                  v-model="searchQuery.ispay"
                  class="search_sel"
                  clearable
                  placeholder="支付状态"
              >
                <el-option label="已支付" value="已支付"></el-option>
                <el-option label="未支付" value="未支付"></el-option>
              </el-select>
            </div>
          </div>
          <div class="search_btn_view">
            <el-button class="search_btn" size="small" type="primary" @click="searchClick()">搜索</el-button>
          </div>
        </el-form>
        <div class="btn_view">
          <el-button v-if="btnAuth('chuchangxinxi','新增')" class="add_btn" type="success" @click="addClick">
            新增
          </el-button>
          <el-button v-if="btnAuth('chuchangxinxi','删除')" :disabled="selRows.length?false:true" class="del_btn" type="danger"
                     @click="delClick(null)">
            删除
          </el-button>
          <el-button v-if="btnAuth('chuchangxinxi','打印')" class="other_btn" type="default" @click="printClick">
            打印
          </el-button>
        </div>
      </div>
      <el-table
          v-if="btnAuth('chuchangxinxi','查看')"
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
                         label="订单编号"
                         min-width="140"
                         prop="dingdanbianhao">
          <template #default="scope">
            {{ scope.row.dingdanbianhao }}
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
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="车牌图片" min-width="140"
                         width="120">
          <template #default="scope">
            <div v-if="scope.row.chepaitupian">
              <el-image v-if="scope.row.chepaitupian.substring(0,4)=='http'" :preview-src-list="[scope.row.chepaitupian.split(',')[0]]"
                        :src="scope.row.chepaitupian.split(',')[0]"
                        preview-teleported style="width:100px;height:100px"></el-image>
              <el-image v-else :preview-src-list="[$config.url+scope.row.chepaitupian.split(',')[0]]"
                        :src="$config.url+scope.row.chepaitupian.split(',')[0]"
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
                         label="出场时间"
                         min-width="140"
                         prop="chuchangshijian">
          <template #default="scope">
            {{ scope.row.chuchangshijian }}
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
                         label="停车时长"
                         min-width="140"
                         prop="tingcheshizhang">
          <template #default="scope">
            {{ scope.row.tingcheshizhang }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="停车费用"
                         min-width="140"
                         prop="tingchefeiyong">
          <template #default="scope">
            {{ scope.row.tingchefeiyong }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true'
                         :sortable='true'
                         align="left"
                         header-align="left"
                         label="进场时间"
                         min-width="140"
                         prop="jinchangshijian">
          <template #default="scope">
            {{ scope.row.jinchangshijian }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="支付状态" min-width="140"
                         prop="ispay">
          <template #default="scope">
            <span style="margin-right:10px">{{ scope.row.ispay == '已支付' ? '已支付' : '未支付' }}</span>
            <el-button v-if="scope.row.ispay!='已支付' && btnAuth('chuchangxinxi','支付')" link size="small"
                       @click.stop="payClick(scope.row)">支付
            </el-button>
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='true' align="left" header-align="left" label="操作" width="300">
          <template #default="scope">
            <el-button v-if=" btnAuth('chuchangxinxi','查看')" class="view_btn" type="info"
                       @click="infoClick(scope.row.id)">
              详情
            </el-button>
            <el-button v-if=" btnAuth('chuchangxinxi','修改')" class="edit_btn" type="primary"
                       @click="editClick(scope.row.id)">
              修改
            </el-button>
            <el-button v-if="btnAuth('chuchangxinxi','删除')" class="del_btn" type="danger"
                       @click="delClick(scope.row.id)">
              删除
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
    <el-dialog v-model="payVisible" :title="'二维码支付'" width="30%">
      <img src="@/assets/img/QRcode.png" style="width:100%">
      <template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="payVisible=false">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="paySave">支付成功</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>
<script setup>
import axios from 'axios'
import {computed, getCurrentInstance, nextTick, onMounted, ref,} from 'vue'
import {useRoute} from 'vue-router'
import {ElMessageBox} from 'element-plus'
import {useStore} from 'vuex';
import formModel from './formModel.vue'

const store = useStore()
const user = computed(() => store.getters['user/session'])
const avatar = ref(store.state.user.avatar)
const context = getCurrentInstance()?.appContext.config.globalProperties;
//基础信息

const tableName = 'chuchangxinxi'
const formName = '出场信息'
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
  if (searchQuery.value.chepaihao && searchQuery.value.chepaihao != '') {
    params['chepaihao'] = '%' + searchQuery.value.chepaihao + '%'
  }
  if (searchQuery.value.ispay && searchQuery.value.ispay != '') {
    params['ispay'] = searchQuery.value.ispay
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
//打印
const printClick = () => {
  let data = []
  for (let x in list.value) {
    data.push({
      dingdanbianhao: list.value[x].dingdanbianhao,
      chepaihao: list.value[x].chepaihao,
      chuchangshijian: list.value[x].chuchangshijian,
      yonghuzhanghao: list.value[x].yonghuzhanghao,
      jiage: list.value[x].jiage,
      tingcheshizhang: list.value[x].tingcheshizhang,
      tingchefeiyong: list.value[x].tingchefeiyong,
      jinchangshijian: list.value[x].jinchangshijian,
      ispay: list.value[x].ispay,
    })
  }
  printJS({
    printable: data,
    properties: [
      {
        field: 'dingdanbianhao',
        displayName: '订单编号',
        columnSize: 1
      },
      {
        field: 'chepaihao',
        displayName: '车牌号',
        columnSize: 1
      },
      {
        field: 'chuchangshijian',
        displayName: '出场时间',
        columnSize: 1
      },
      {
        field: 'yonghuzhanghao',
        displayName: '用户账号',
        columnSize: 1
      },
      {
        field: 'jiage',
        displayName: '价格',
        columnSize: 1
      },
      {
        field: 'tingcheshizhang',
        displayName: '停车时长',
        columnSize: 1
      },
      {
        field: 'tingchefeiyong',
        displayName: '停车费用',
        columnSize: 1
      },
      {
        field: 'jinchangshijian',
        displayName: '进场时间',
        columnSize: 1
      },
      {
        field: 'ispay',
        displayName: '是否支付',
        columnSize: 1
      },
    ],
    type: 'json',
    header: '出场信息',
    gridStyle: 'border: 1px solid #3971A5; text-align: center; padding: 6px 10px',
    gridHeaderStyle: 'color: #000; border: 1px solid #3971A5; padding: 6px 10px'
  })
}
//二维码支付
const payVisible = ref(false)
const payForm = ref({})
const payClick = (row) => {
  payVisible.value = true
  payForm.value = row
}
//支付成功
const paySave = () => {
  payForm.value.ispay = '已支付'
  context.$http({
    url: `${tableName}/update`,
    method: 'post',
    data: payForm.value
  }).then(res => {
    context?.$toolUtil.message('支付成功', 'success', () => {
      payVisible.value = false
      searchClick()
    })
  })
}
//初始化
const init = () => {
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
