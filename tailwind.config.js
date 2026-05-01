/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    './components/**/*.{vue,js}',
    './layouts/**/*.vue',
    './pages/**/*.vue',
    './plugins/**/*.{js,ts}',
    './nuxt.config.{js,ts}'
  ],
  theme: {
    extend: {
      colors: {
        ink: {
          50: '#eef2ff',
          100: '#e0e7ff',
          200: '#c7d2fe',
          300: '#a5b4fc',
          400: '#818cf8',
          500: '#6366f1',
          600: '#4f46e5',
          700: '#4338ca',
          800: '#3730a3',
          900: '#312e81'
        },
        navy: {
          950: '#070E1E',
          900: '#0B1630',
          850: '#0E1C3B',
          800: '#132650'
        },
        gold: {
          500: '#D6B15E',
          600: '#B8923E'
        },
        green: {
          500: '#2FA66A',
          600: '#278A58'
        }
      },
      boxShadow: {
        glow: '0 0 0 1px rgba(214,177,94,0.25), 0 24px 60px rgba(0,0,0,0.35)'
      },
      backgroundImage: {
        'hero-grid':
          'radial-gradient(circle at 20% 20%, rgba(214,177,94,0.12), transparent 40%), radial-gradient(circle at 80% 30%, rgba(47,166,106,0.10), transparent 45%), radial-gradient(circle at 50% 80%, rgba(99,102,241,0.10), transparent 55%)'
      }
    }
  },
  plugins: []
}

