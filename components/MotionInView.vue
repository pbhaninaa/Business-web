<template>
  <component
    :is="as"
    ref="root"
    class="motion"
    :class="[
      variantClass,
      { 'is-inview': manualInView }
    ]"
    :style="styleVars"
  >
    <slot />
  </component>
</template>

<script>
export default {
  name: 'MotionInView',
  props: {
    as: { type: String, default: 'div' },
    variant: { type: String, default: 'rise' }, // rise | fade | left | right
    delay: { type: Number, default: 0 },
    duration: { type: Number, default: 650 },
    once: { type: Boolean, default: true },
    inView: { type: Boolean, default: false } // allow manual control (e.g. above the fold)
  },
  data() {
    return { cleanup: null, manualInView: false }
  },
  computed: {
    variantClass() {
      return `motion--${this.variant}`
    },
    styleVars() {
      return {
        '--motion-delay': `${this.delay}ms`,
        '--motion-duration': `${this.duration}ms`
      }
    }
  },
  mounted() {
    if (this.inView) {
      this.manualInView = true
      return
    }
    if (this.$inView && this.$refs.root) {
      this.cleanup = this.$inView(this.$refs.root, { once: this.once })
    }
  },
  beforeDestroy() {
    if (typeof this.cleanup === 'function') this.cleanup()
  }
}
</script>

<style scoped>
.motion {
  --motion-delay: 0ms;
  --motion-duration: 650ms;
  opacity: 0;
  transform: translate3d(0, 14px, 0);
  transition:
    opacity var(--motion-duration) cubic-bezier(0.2, 0.8, 0.2, 1) var(--motion-delay),
    transform var(--motion-duration) cubic-bezier(0.2, 0.8, 0.2, 1) var(--motion-delay);
}

.motion--fade {
  transform: none;
}
.motion--left {
  transform: translate3d(-18px, 0, 0);
}
.motion--right {
  transform: translate3d(18px, 0, 0);
}
.motion--rise {
  transform: translate3d(0, 14px, 0);
}

.motion.is-inview {
  opacity: 1;
  transform: translate3d(0, 0, 0);
}

@media (prefers-reduced-motion: reduce) {
  .motion {
    opacity: 1;
    transform: none;
    transition: none;
  }
}
</style>

