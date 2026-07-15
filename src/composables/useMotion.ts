import { onMounted, onBeforeUnmount, type Ref } from 'vue'

const prefersReduced =
  typeof window !== 'undefined' &&
  window.matchMedia('(prefers-reduced-motion: reduce)').matches

/** Lightweight scroll-reveal (CSS + IntersectionObserver). */
export function useReveal(el: Ref<HTMLElement | null>) {
  let observer: IntersectionObserver | undefined

  onMounted(() => {
    const node = el.value
    if (!node) return

    if (prefersReduced) {
      node.classList.add('is-inview')
      return
    }

    node.classList.add('reveal-ready')
    observer = new IntersectionObserver(
      (entries) => {
        const entry = entries[0]
        if (!entry?.isIntersecting) return
        node.classList.add('is-inview')
        observer?.disconnect()
      },
      { threshold: 0.15, rootMargin: '0px 0px -8% 0px' },
    )
    observer.observe(node)
  })

  onBeforeUnmount(() => observer?.disconnect())
}
