import { createPinia } from 'pinia'
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { createVuetifyPlugin } from './plugins/vuetify'
import { useThemeStore } from './stores/theme'
import './styles/main.scss'
import './styles/btn-design-rules.css'
import 'vuetify/styles'
import '@mdi/font/css/materialdesignicons.css'

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(createVuetifyPlugin())
app.use(router)

const themeStore = useThemeStore(pinia)
themeStore.hydrate()

app.mount('#app')
