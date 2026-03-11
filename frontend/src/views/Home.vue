<template>
  <div class="home-page">
    <div class="hero-section">
      <h1 class="hero-title">欢迎来到我的技术博客</h1>
      <p class="hero-subtitle">分享技术心得，记录学习历程</p>
    </div>
    <div class="content-section">
      <ArticleList />
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import ArticleList from '../components/ArticleList.vue'

export default defineComponent({
  name: 'Home',
  components: {
    ArticleList
  },
  setup() {
    return {}
  }
})
</script>

<style scoped>
.home-page {
  padding: 2rem 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
}

.hero-section {
  text-align: center;
  padding: 4rem 2rem;
  background: linear-gradient(135deg, #3B82F6 0%, #1D4ED8 100%);
  border-radius: 16px;
  margin-bottom: 3rem;
  color: white;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.hero-title {
  font-size: 3rem;
  font-weight: 700;
  margin: 0 0 1rem 0;
  line-height: 1.2;
}

.hero-subtitle {
  font-size: 1.25rem;
  font-weight: 400;
  margin: 0;
  opacity: 0.95;
}

.content-section {
  background: white;
  border-radius: 12px;
  padding: 2rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}
</style>