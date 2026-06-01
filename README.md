# TownRise Holdings — Business web

Nuxt 2 corporate site and SaaS product directory for **TownRise Holdings (Pty) Ltd**.

## Scripts

| Command | Description |
|---------|-------------|
| `npm run dev` | Local development server |
| `npm run generate` | Static export to `docs/` (GitHub Pages) |
| `npm run build` | Production build |

## Deployment

See [DEPLOYMENT.md](DEPLOYMENT.md). Pushes to `main` deploy via GitHub Actions to GitHub Pages (`/Business-web/`).

## Product data

Portfolio apps from the **Done** workspace are defined in [data/products.js](data/products.js) (`bucket: 'done-folder'`). Update descriptions there when apps change, then regenerate:

```bash
set DEPLOY_ENV=gh-pages
npm run generate
```
