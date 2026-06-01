# Deployment Guide — TownRise Holdings (Business web)

**Last updated:** June 2026

Nuxt 2 static corporate site and SaaS product directory. Output is generated into the `docs/` folder for GitHub Pages.

## Hosting

**GitHub Pages** via [.github/workflows/deploy.yml](.github/workflows/deploy.yml) on push to `main`.

Live site base path: `/Business-web/` (see `router.base` in [nuxt.config.js](nuxt.config.js)).

## Pre-deployment checklist

- [ ] Product entries updated in [data/products.js](data/products.js) for apps in the Done folder
- [ ] `npm run generate` succeeds locally
- [ ] GitHub repo **Settings → Pages → Source: GitHub Actions**

## Build locally

```bash
npm ci
set DEPLOY_ENV=gh-pages   # Windows CMD
# export DEPLOY_ENV=gh-pages   # macOS/Linux
npm run generate
```

Static files are written to **`docs/`** (`generate.dir` in `nuxt.config.js`).

## CI deploy

Workflow steps:

1. `DEPLOY_ENV=gh-pages` → `npm run generate`
2. Upload **`docs/`** artifact
3. Deploy to GitHub Pages

## Product catalog

The **Done folder** portfolio (Job Search, Lift Club, LendHand, MarketPlace, Product Store, Wheel Hub, Dev Management Tool, My Portfolio) is listed under `bucket: 'done-folder'` on [/products](pages/products/index.vue). TownRise SaaS products use `bucket: 'supports-web'`.

After changing `data/products.js`, run `npm run generate` and commit `docs/` if you publish from the branch (or rely on CI to regenerate on push).

## Rollback

Revert the commit on `main` or redeploy a previous successful GitHub Actions run.

## Related deployment docs (Done apps)

Each app in the parent **Done** workspace has its own `DEPLOYMENT.md` (e.g. Wheel Hub → `docs/DEPLOYMENT.md`, Loan Shark, MarketPlace, etc.).
