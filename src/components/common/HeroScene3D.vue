<script setup lang="ts">
/**
 * Lightweight CSS 3D scene — no WebGL. Decorative only.
 */
</script>

<template>
  <div class="scene" aria-hidden="true">
    <div class="scene-stage">
      <div class="orb orb-a" />
      <div class="orb orb-b" />
      <div class="orb orb-c" />

      <div class="stack">
        <div class="panel panel-1">
          <span />
          <span />
          <span />
        </div>
        <div class="panel panel-2">
          <span />
          <span />
        </div>
        <div class="panel panel-3">
          <span />
          <span />
          <span />
          <span />
        </div>
      </div>

      <div class="cube cube-a">
        <i class="f f-front" />
        <i class="f f-back" />
        <i class="f f-left" />
        <i class="f f-right" />
        <i class="f f-top" />
        <i class="f f-bottom" />
      </div>

      <div class="cube cube-b">
        <i class="f f-front" />
        <i class="f f-back" />
        <i class="f f-left" />
        <i class="f f-right" />
        <i class="f f-top" />
        <i class="f f-bottom" />
      </div>

      <div class="ring" />
    </div>
  </div>
</template>

<style scoped>
.scene {
  position: absolute;
  inset: 0;
  z-index: 1;
  pointer-events: none;
  overflow: hidden;
}

.scene-stage {
  position: absolute;
  right: -4%;
  top: 8%;
  width: min(52vw, 560px);
  height: min(70vh, 560px);
  perspective: 900px;
  transform-style: preserve-3d;
}

.orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(1px);
  opacity: 0.7;
}

.orb-a {
  width: 180px;
  height: 180px;
  right: 12%;
  top: 8%;
  background: radial-gradient(circle at 30% 30%, rgba(153, 246, 228, 0.85), rgba(13, 148, 136, 0.15) 58%, transparent 72%);
  animation: float-y 7s ease-in-out infinite;
}

.orb-b {
  width: 110px;
  height: 110px;
  right: 48%;
  top: 42%;
  background: radial-gradient(circle at 35% 30%, rgba(186, 230, 253, 0.9), rgba(3, 105, 161, 0.2) 60%, transparent 72%);
  animation: float-y 9s ease-in-out infinite reverse;
}

.orb-c {
  width: 70px;
  height: 70px;
  right: 22%;
  bottom: 18%;
  background: radial-gradient(circle at 40% 35%, rgba(255, 255, 255, 0.55), rgba(8, 145, 178, 0.2) 65%, transparent);
  animation: float-y 6.5s ease-in-out infinite;
}

.stack {
  position: absolute;
  right: 14%;
  top: 22%;
  width: 220px;
  height: 240px;
  transform-style: preserve-3d;
  transform: rotateX(58deg) rotateZ(-28deg);
  animation: stack-sway 10s ease-in-out infinite alternate;
}

.panel {
  position: absolute;
  inset: 0 0 auto;
  height: 120px;
  border-radius: 18px;
  border: 1px solid rgba(255, 255, 255, 0.28);
  background: linear-gradient(145deg, rgba(255, 255, 255, 0.22), rgba(13, 148, 136, 0.18));
  box-shadow: 0 18px 40px rgba(0, 0, 0, 0.22);
  backdrop-filter: blur(6px);
  display: grid;
  gap: 8px;
  padding: 16px;
  transform-style: preserve-3d;
}

.panel span {
  display: block;
  height: 8px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.28);
}

.panel span:first-child {
  width: 42%;
  background: rgba(153, 246, 228, 0.7);
}

.panel-1 {
  transform: translateZ(0);
}

.panel-2 {
  transform: translate3d(18px, -42px, 48px);
  opacity: 0.9;
}

.panel-3 {
  transform: translate3d(34px, -84px, 96px);
  opacity: 0.78;
}

.cube {
  position: absolute;
  width: 56px;
  height: 56px;
  transform-style: preserve-3d;
}

.cube-a {
  right: 8%;
  bottom: 28%;
  animation: cube-spin 14s linear infinite;
}

.cube-b {
  right: 42%;
  top: 12%;
  width: 36px;
  height: 36px;
  animation: cube-spin 18s linear infinite reverse;
}

.f {
  position: absolute;
  inset: 0;
  border: 1px solid rgba(255, 255, 255, 0.35);
  background: linear-gradient(145deg, rgba(94, 234, 212, 0.35), rgba(3, 105, 161, 0.28));
  box-shadow: inset 0 0 18px rgba(255, 255, 255, 0.12);
}

.cube-a .f-front {
  transform: translateZ(28px);
}
.cube-a .f-back {
  transform: rotateY(180deg) translateZ(28px);
}
.cube-a .f-left {
  transform: rotateY(-90deg) translateZ(28px);
}
.cube-a .f-right {
  transform: rotateY(90deg) translateZ(28px);
}
.cube-a .f-top {
  transform: rotateX(90deg) translateZ(28px);
}
.cube-a .f-bottom {
  transform: rotateX(-90deg) translateZ(28px);
}

.cube-b .f-front {
  transform: translateZ(18px);
}
.cube-b .f-back {
  transform: rotateY(180deg) translateZ(18px);
}
.cube-b .f-left {
  transform: rotateY(-90deg) translateZ(18px);
}
.cube-b .f-right {
  transform: rotateY(90deg) translateZ(18px);
}
.cube-b .f-top {
  transform: rotateX(90deg) translateZ(18px);
}
.cube-b .f-bottom {
  transform: rotateX(-90deg) translateZ(18px);
}

.ring {
  position: absolute;
  right: 18%;
  bottom: 12%;
  width: 160px;
  height: 160px;
  border-radius: 50%;
  border: 1.5px solid rgba(153, 246, 228, 0.35);
  box-shadow:
    0 0 0 10px rgba(13, 148, 136, 0.08),
    inset 0 0 24px rgba(186, 230, 253, 0.15);
  transform: rotateX(68deg) rotateZ(18deg);
  animation: ring-spin 12s linear infinite;
}

@keyframes float-y {
  0%,
  100% {
    transform: translate3d(0, 0, 0);
  }
  50% {
    transform: translate3d(0, -16px, 0);
  }
}

@keyframes stack-sway {
  from {
    transform: rotateX(58deg) rotateZ(-28deg) translate3d(0, 0, 0);
  }
  to {
    transform: rotateX(54deg) rotateZ(-22deg) translate3d(8px, -10px, 0);
  }
}

@keyframes cube-spin {
  from {
    transform: rotateX(-18deg) rotateY(0deg);
  }
  to {
    transform: rotateX(-18deg) rotateY(360deg);
  }
}

@keyframes ring-spin {
  from {
    transform: rotateX(68deg) rotateZ(18deg);
  }
  to {
    transform: rotateX(68deg) rotateZ(378deg);
  }
}

@media (max-width: 959px) {
  .scene-stage {
    right: -18%;
    top: auto;
    bottom: 6%;
    width: min(78vw, 340px);
    height: 280px;
    opacity: 0.55;
  }

  .stack {
    width: 150px;
    height: 170px;
    right: 18%;
  }

  .cube-b,
  .ring {
    display: none;
  }
}

@media (prefers-reduced-motion: reduce) {
  .orb,
  .stack,
  .cube,
  .ring {
    animation: none;
  }
}
</style>
