// pages/edit/edit.js

const {
  detail,
  option,
  update,
  add,
  list,
  follow,
  faceMatch,
  session,
  rubbish,
  levelOption,
  baiduIdentify
} = require("../../api/index.js")

const des = require('../../utils/des.js')
const utils = require("../../utils/index.js")

Page({

  /**
   * 页面的初始数据
   */
  data: {
    imgIcon: "../../static/upload.png",
    editStatus: false,
    baseURL: '',
    sessionReadArr: [],

    detailList: null,
    id: "",
    cross: "",
    ruleForm: {},
    userid: getApp().globalData.userInfo.id,
    userInfo: getApp().globalData.userInfo,
    ro: {},

    dingdanbianhao: "",
    chepaihao: "",
    chepaitupian: "",
    chuchangshijian: "请选择时间",
    showchuchangshijian: false,
    yonghuzhanghao: "",
    jiage: 0,
    jinchangshijian: "请选择时间",
    showjinchangshijian: false,
  },


  /**
   * 生命周期函数--监听页面加载
   */
  async onLoad(options) {
    let userid
    if (options?.id) {
      this.setData({
        editStatus: true
      })

    }
    let nowTable = wx.getStorageSync("nowTable");
    const res = await session(nowTable)
    if (res.data.code == 0) {
      getApp().globalData.userInfo = res?.data
      userid = res?.data.id
      this.setData({
        userid
      })

    }
    let baseURL = wx.getStorageSync('baseURL') + '/'
    const id = getApp().globalData.detailId
    this.setData({
      refid: id,
      baseURL
    })
    //人脸识别
    let ro = this.data.ro
    if (options?.cross) {
      var obj = wx.getStorageSync('crossObj');
      let refobjempty = {}
      for (var o in obj) {
        if (o == 'dingdanbianhao') {
          refobjempty["dingdanbianhao"] = obj[o]
          ro.dingdanbianhao = true;
          continue;
        } else {
          refobjempty["dingdanbianhao"] = this.getUUID()
        }

        if (o == 'chepaihao') {
          refobjempty["chepaihao"] = obj[o]
          ro.chepaihao = true;
          continue;
        } else {}

        if (o == 'chepaitupian') {
          refobjempty['chepaitupian'] = obj[o];
          refobjempty['chepaitupianPath'] = baseURL + obj[o].split(",")[0];
          ro.chepaitupian = true;
          continue;
        } else {}

        if (o == 'chuchangshijian') {
          refobjempty["chuchangshijian"] = obj[o]
          ro.chuchangshijian = true;
          continue;
        } else {}

        if (o == 'yonghuzhanghao') {
          refobjempty["yonghuzhanghao"] = obj[o]
          ro.yonghuzhanghao = true;
          continue;
        } else {}

        if (o == 'jiage') {
          refobjempty["jiage"] = obj[o]
          ro.jiage = true;
          continue;
        } else {}

        if (o == 'tingcheshizhang') {
          refobjempty["tingcheshizhang"] = obj[o]
          ro.tingcheshizhang = true;
          continue;
        } else {}

        if (o == 'tingchefeiyong') {
          refobjempty["tingchefeiyong"] = obj[o]
          ro.tingchefeiyong = true;
          continue;
        } else {}

        if (o == 'jinchangshijian') {
          refobjempty["jinchangshijian"] = obj[o]
          ro.jinchangshijian = true;
          continue;
        } else {}

      }

      let statusColumnName = wx.getStorageSync('statusColumnName');
      statusColumnName = statusColumnName.replace('[', "").replace(']', "");
      this.setData({
        ro,
        cross: options?.cross,
        statusColumnName
      })
      this.setData(refobjempty)
    }
    if (id) {
      // 如果上一级页面传递了id，获取改id数据信息
      const data = getApp().globalData.detailList;
      let dataEmpty = {};
      for (var o in data) {



        if (o == 'chepaitupian') {
          dataEmpty['chepaitupian'] = data[o];
          dataEmpty['chepaitupianPath'] = baseURL + data[o].split(",")[0];
        }






      }
      const url = wx.getStorageSync("baseURL") + "/"
      const detailList = data
      let objtemp = {
        detailList,
        'ro.dingdanbianhao': true,
        dingdanbianhao: data.dingdanbianhao ? data.dingdanbianhao : this.getUUID(),
        chepaitupian: data?.chepaitupian?.split(',')[0],
        chepaitupianPath: baseURL + data?.chepaitupian?.split(',')[0],
        chuchangshijian: utils.getCurrentDate("yMDhms"),
        jinchangshijian: utils.getCurrentDate("yMDhms"),
      }
      this.setData(objtemp);

      //ss读取
      let h = this.data
      let c = this.data
      let d1 = this.data
      let d2 = this.data
      this.setData({
        tingcheshizhang: (h.jinchangshijian - h.chuchangshijian).toFixed(2),
        tingchefeiyong: (c.tingcheshizhang * c.jiage).toFixed(2),
      });
      this.setData(dataEmpty)
    } else {
      this.setData({
        dingdanbianhao: this.getUUID(),
      })
    }
    // ss读取
    let sessionReadArr = []
    if (getApp().globalData.userInfo.yonghuzhanghao) {
      let yonghuzhanghao = getApp().globalData.userInfo.yonghuzhanghao
      ro.yonghuzhanghao = true
      this.setData({
        yonghuzhanghao,
      })
      sessionReadArr.push('yonghuzhanghao')

    }
    this.setData({
      cross: options?.cross,
      ro,
      id,
    })

    if (wx.getStorageSync('raffleType')) {
      wx.removeStorageSync('raffleType')
      setTimeout(() => {
        this.submit()
      }, 300)
    }
    this.tingcheshizhang()
    this.tingchefeiyong()




    this.setData({
      chuchangshijian: utils.getCurrentDate("yMDhms")
    })






    this.setData({
      jinchangshijian: utils.getCurrentDate("yMDhms")
    })


  },
  getUUID() {
    return new Date().getTime();
  },
  onUnload: function () {},
  onShow() {

    this.tingcheshizhang()
    this.tingchefeiyong()
  },
  commentScore(e) {
    if (this.data?.commentScore) {
      this.setData({
        commentScore: e.detail
      })
    }
  },


  tingcheshizhang() {

    //`h.jinchangshijian-h.chuchangshijian`
    let h = this.data
    let c = this.data
    let d1 = this.data
    let d2 = this.data
    let a = h.jinchangshijian - h.chuchangshijian
    this.setData({
      tingcheshizhang: a.toFixed(2) == 'NaN' ? 0 : a.toFixed(2)
    })
  },

  tingchefeiyong() {

    //`c.tingcheshizhang*c.jiage`
    let h = this.data
    let c = this.data
    let d1 = this.data
    let d2 = this.data
    let a = c.tingcheshizhang * c.jiage
    this.setData({
      tingchefeiyong: a.toFixed(2) == 'NaN' ? 0 : a.toFixed(2)
    })
  },

























  async baiduOcr(fileName) {
    let res = await baiduIdentify(`chuchangxinxi`, 'ocr', fileName);
    this.setData({
      chepaihao: res.data,
    })
  },
  uploadchepaitupian() {
    wx.chooseImage({
      count: 1,
      sizeType: ['compressed'],
      sourceType: ['album', 'camera'],
      success: async (res) => {
        const tempFilePaths = res.tempFilePaths;
        // 本地临时图片的路径
        this.setData({
          chepaitupianPath: tempFilePaths[0]
        })
        let _this = this;
        // 上传网络图片
        const baseURL = wx.getStorageSync('baseURL')
        wx.uploadFile({
          url: `${baseURL}/file/upload`,
          filePath: res.tempFilePaths[0],
          name: 'file',
          header: {
            'Token': wx.getStorageSync('token')
          },
          success: (uploadFileRes) => {
            let result = JSON.parse(uploadFileRes.data);
            // result.file是上传成功为网络图片的名称
            if (result.code == 0) {
              _this.baiduOcr(result.file);
              this.setData({
                chepaitupian: 'file/' + result.file
              })
            } else {
              wx.showToast({
                title: result.msg,
                icon: 'none',
                duration: 2000
              });
            }
          }
        })

        this.setData({
          face: tempFilePaths[0]
        });

      }
    })
  },











  onchuchangshijianTap() {
    this.setData({
      showchuchangshijian: true,
    })
    let c = this.data;
    let a0 = 'h.jinchangshijian-h.chuchangshijian'
    let n0 = a0.split('-')
    const tingcheshizhang = this.getHour(this.data[n0[0].split('h.')[1]], this.data[n0[1].split('h.')[1]])
    this.setData({
      tingcheshizhang,
    })
    let a1 = c.tingcheshizhang * c.jiage
    const tingchefeiyong = a1.toFixed(2)
    this.setData({
      tingchefeiyong,
    })
  },
  chuchangshijianTap(e) {
    this.setData({
      chuchangshijian: e.detail.data
    })

    let c = this.data;

    let a0 = 'h.jinchangshijian-h.chuchangshijian'
    let n0 = a0.split('-')
    const tingcheshizhang = this.getHour(this.data[n0[0].split('h.')[1]], this.data[n0[1].split('h.')[1]])
    this.setData({
      tingcheshizhang,
    })
    let a1 = c.tingcheshizhang * c.jiage
    const tingchefeiyong = a1.toFixed(2)
    this.setData({
      tingchefeiyong,
    })

  },























  onjinchangshijianTap() {
    this.setData({
      showjinchangshijian: true,
    })
    let c = this.data;
    let a0 = 'h.jinchangshijian-h.chuchangshijian'
    let n0 = a0.split('-')
    const tingcheshizhang = this.getHour(this.data[n0[0].split('h.')[1]], this.data[n0[1].split('h.')[1]])
    this.setData({
      tingcheshizhang,
    })
    let a1 = c.tingcheshizhang * c.jiage
    const tingchefeiyong = a1.toFixed(2)
    this.setData({
      tingchefeiyong,
    })
  },
  jinchangshijianTap(e) {
    this.setData({
      jinchangshijian: e.detail.data
    })

    let c = this.data;

    let a0 = 'h.jinchangshijian-h.chuchangshijian'
    let n0 = a0.split('-')
    const tingcheshizhang = this.getHour(this.data[n0[0].split('h.')[1]], this.data[n0[1].split('h.')[1]])
    this.setData({
      tingcheshizhang,
    })
    let a1 = c.tingcheshizhang * c.jiage
    const tingchefeiyong = a1.toFixed(2)
    this.setData({
      tingchefeiyong,
    })

  },






  async submit() {
    let that = this
    var query = wx.createSelectorQuery();
    if (this.data.chuchangshijian?.includes("请选择") || this.data.chuchangshijian == "") {
      wx.showToast({
        icon: "none",
        title: `出场时间不能为空`,
      })
      return
    }
    if (this.data.jinchangshijian?.includes("请选择") || this.data.jinchangshijian == "") {
      wx.showToast({
        icon: "none",
        title: `进场时间不能为空`,
      })
      return
    }

    const baseURL = wx.getStorageSync('baseURL') + "/"
    const regex = new RegExp(baseURL, "g");
    const obj = {
      dingdanbianhao: this.data.dingdanbianhao,
      chepaihao: this.data.chepaihao,
      chepaitupian: this.data.chepaitupian?.replace(regex, ""),
      chuchangshijian: this.data.chuchangshijian,
      yonghuzhanghao: this.data.yonghuzhanghao,
      jiage: this.data.jiage,
      tingcheshizhang: this.data.tingcheshizhang,
      tingchefeiyong: this.data.tingchefeiyong,
      jinchangshijian: this.data.jinchangshijian,
      ispay: this.data.ispay ? this.data.ispay : "未支付",
    }
    const detailId = getApp().globalData.detailId
    const tableName = `chuchangxinxi`
    //跨表计算判断
    var obj2;
    var ruleForm = obj
    obj2 = ruleForm
    this.data.refid == "" ? ruleForm['refid'] = getApp().globalData.detailId : ""
    ruleForm['userid'] = getApp().globalData.userInfo.id;
    var userInfo = getApp().globalData.userInfo
    const sessionReadArr = this.data.sessionReadArr
    const phonePattern = /^\(?\d{3}\)?[-.\s]?\d{3}[-.\s]?\d{4}$/;
    const mobilePattern = /^(?:\+?86)?1[3-9]\d{9}$/;
    const emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
    const idPattern = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[1-2]\d|3[0-1])\d{3}[\dxX]$/;
    const urlPattern = /^(http|https):\/\/[\w\-]+(\.[\w\-]+)+[/#?]?.*$/;




















    const valuejiage = this.data.jiage;
    if (isNaN(valuejiage) && this.data.jiage) {
      wx.showToast({
        icon: "none",
        title: `价格应输入数字`,
      })
      return
    }







    const valuetingcheshizhang = this.data.tingcheshizhang;
    const isIntegertingcheshizhang = /^[-+]?\d+$/.test(valuetingcheshizhang);
    if (!isIntegertingcheshizhang && this.data.tingcheshizhang) {
      wx.showToast({
        icon: "none",
        title: `停车时长应输入整数`,
      })
      return
    }





    const valuetingchefeiyong = this.data.tingchefeiyong;
    if (isNaN(valuetingchefeiyong) && this.data.tingchefeiyong) {
      wx.showToast({
        icon: "none",
        title: `停车费用应输入数字`,
      })
      return
    }















    //更新跨表属性
    var crossuserid;
    var crossrefid;
    var crossoptnum;
    if (this.data.cross) {
      wx.setStorageSync('crossCleanType', true);
      var statusColumnName = wx.getStorageSync('statusColumnName');
      var statusColumnValue = wx.getStorageSync('statusColumnValue');
      if (statusColumnName != '') {
        obj2 = wx.getStorageSync('crossObj');
        if (!statusColumnName.startsWith("[")) {
          for (var o in obj2) {
            if (statusColumnName == o) {
              obj2[o] = statusColumnValue;
            }

          }
          var table = wx.getStorageSync('crossTable');

          await update(table, obj2)
        } else {

          crossuserid = getApp().globalData.userInfo.id
          crossrefid = this.data.id
          crossoptnum = wx.getStorageSync('statusColumnName');
          crossoptnum = crossoptnum.replace(/\[/, "").replace(/\]/, "");
        }
      }
    }
    this.data.cross ? (crossrefid = obj2.id, crossuserid = getApp().globalData.userInfo.id) : ""
    ruleForm?.crossrefid == undefined ? (ruleForm["crossrefid"] = obj2.id, ruleForm["crossuserid"] = getApp().globalData.userInfo.id) : "";
    ruleForm?.shhf ? ruleForm.shhf = this.data.shhf : ''
    if (crossrefid && crossuserid) {
      ruleForm['crossuserid'] = getApp().globalData.userInfo.id;
      ruleForm['crossrefid'] = obj2.id;
      this.setData({
        ruleForm
      })
      let params = {
        page: 1,
        limit: 10,
        crossuserid: crossuserid,
        crossrefid: crossrefid,
      }
      const tips = wx.getStorageSync('tips')
      let corssRes = await list(`chuchangxinxi`, params)
      crossoptnum = wx.getStorageSync('statusColumnName');
      crossoptnum = crossoptnum.match(/\d+/g);
      if (corssRes?.data?.total >= parseInt(crossoptnum)) {
        wx.showToast({
          icon: "none",
          title: tips,
        })
        wx.removeStorageSync('crossCleanType');
        return;
      } else {
        //跨表计算
        if (ruleForm.id) {
          await update(`chuchangxinxi`, ruleForm)
        } else {
          this.data?.commentScore ? ruleForm['score'] = this.data.commentScore : '';
          await add(`chuchangxinxi`, ruleForm)
        }
      }
    } else {
      //跨表计算
      if (ruleForm.id || this.data.editStatus) {
        this.data.editStatus ? ruleForm['id'] = getApp().globalData.detailId : ""
        await update(`chuchangxinxi`, ruleForm)
      } else {
        this.data?.commentScore ? ruleForm['score'] = this.data.commentScore : '';
        await add(`chuchangxinxi`, ruleForm)
      }
    }
    getApp().globalData.editorContent = ''
    wx.showToast({
      title: '提交成功',
      icon: "none"
    })
    const preId = getApp().globalData.detailId

    if (table) {
      let res = await detail(table, preId)
      if (res.code == 0) {
        getApp().globalData.detailList = res.data
      }

    }
    wx.navigateBack({
      delta: 1,
      complete: () => {
        // 触发事件通知，传递需要更新的数据
        const pages = getCurrentPages();
        if (pages.length >= 1) {
          const prePage = pages[pages.length - 2];
          prePage.onLoad(); //
        }
      }
    })

  },
  // 获取时间间隔 单位小时
  getHour(first, last) {
    let date1 = new Date(first)
    let date2 = new Date(last)
    let a = date1.getTime();
    let b = date2.getTime();
    var count = 0;
    for (var i = a; i < b; i += 3600 * 1000) {
      count++;
    }
    return count;
  },
  onHide() {

  },


  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload() {

  },


  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh() {

  },

  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom() {

  },

  /**
   * 用户点击右上角分享
   */
  onShareAppMessage() {

  }
})