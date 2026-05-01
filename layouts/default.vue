<template>
  <div class="min-h-screen flex flex-col">
    <AppNavbar />
    <main class="flex-1">
      <Nuxt />
    </main>
    <AppFooter />
  </div>
</template>

<script>
export default {
  name: 'DefaultLayout',
  pageTransition: {
    name: 'page',
    mode: 'out-in'
  }
}
</script>

