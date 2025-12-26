const config = {
    get() {
        return {
            url: process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
        }
    },
    getProjectName() {
        return {
            projectName: "停车场预约小程序"
        }
    }
}
export default config
