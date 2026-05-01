// Lightweight, Vue2-friendly motion helpers (Framer-like feel via CSS + IntersectionObserver).
// Used by <MotionInView> component for premium entrance animations without heavy deps.
export default (_ctx, inject) => {
  const inView = (el, { once = true, rootMargin = '0px 0px -10% 0px' } = {}) => {
    if (!process.client || !el) return () => {}
    const obs = new IntersectionObserver(
      (entries) => {
        const entry = entries[0]
        if (!entry) return
        if (entry.isIntersecting) {
          el.classList.add('is-inview')
          if (once) obs.disconnect()
        }
      },
      { root: null, threshold: 0.1, rootMargin }
    )
    obs.observe(el)
    return () => obs.disconnect()
  }

  inject('inView', inView)
}

