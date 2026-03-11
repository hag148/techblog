import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router'
import { MdEditor, MdPreview } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'

const app = createApp(App)
app.use(router)
app.component('MdEditor', MdEditor)
app.component('MdPreview', MdPreview)
app.mount('#app')
