<template>
  <div class="min-h-[70vh]">
    <div class="container-pad section-pad">
      <MotionInView :in-view="true" variant="rise">
        <div class="mx-auto max-w-2xl">
          <div class="card p-8 sm:p-10">
            <div class="flex items-start justify-between gap-6">
              <div>
                <div class="text-xs font-semibold tracking-widest text-gold-500/90 uppercase">
                  {{ titleEyebrow }}
                </div>
                <h1 class="mt-3 heading-page">
                  {{ title }}
                </h1>
                <p class="mt-4 text-lead">
                  {{ description }}
                </p>
              </div>
              <div class="hidden sm:grid h-12 w-12 place-items-center rounded-2xl bg-white/5 ring-1 ring-white/10">
                <span class="text-gold-500 font-extrabold">{{ icon }}</span>
              </div>
            </div>

            <div class="mt-8 flex flex-col gap-3 sm:flex-row">
              <NuxtLink to="/" class="btn btn-primary w-full sm:w-auto">Back to the home page</NuxtLink>
              <NuxtLink to="/products" class="btn btn-secondary w-full sm:w-auto">Browse products</NuxtLink>
              <NuxtLink to="/contact" class="btn btn-secondary w-full sm:w-auto">Contact</NuxtLink>
            </div>
          </div>

          <p class="mt-6 text-center text-xs text-white/50">
            Error {{ statusCode }} · {{ errorMessage }}
          </p>
        </div>
      </MotionInView>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ErrorLayout',
  props: {
    error: {
      type: Object,
      default: () => ({ statusCode: 500, message: 'Something went wrong' })
    }
  },
  computed: {
    statusCode() {
      return this.error && this.error.statusCode ? this.error.statusCode : 500
    },
    titleEyebrow() {
      return this.statusCode === 404 ? 'Not found' : 'Something went wrong'
    },
    title() {
      return this.statusCode === 404 ? 'Product not found' : 'We hit an unexpected error'
    },
    description() {
      if (this.statusCode === 404) {
        return 'The product link you followed doesn’t exist yet (or was renamed). Use the directory to pick an available demo product, or head back home.'
      }
      return 'Please refresh the page, or head back home. If this keeps happening, contact us and we’ll fix it.'
    },
    icon() {
      return this.statusCode === 404 ? '⎋' : '⚠'
    },
    errorMessage() {
      return (this.error && this.error.message) || 'Unknown error'
    }
  },
  head() {
    return {
      title: this.statusCode === 404 ? 'Not found' : 'Error'
    }
  }
}
</script>

