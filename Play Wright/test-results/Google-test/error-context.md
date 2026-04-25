# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: Google.spec.js >> test
- Location: Google.spec.js:3:5

# Error details

```
Test timeout of 30000ms exceeded.
```

```
Error: locator.click: Test timeout of 30000ms exceeded.
Call log:
  - waiting for locator('iframe[name="a-rfryof4n9mhi"]').contentFrame().getByRole('checkbox', { name: 'I\'m not a robot' })

```

# Page snapshot

```yaml
- generic [ref=e2]:
  - separator [ref=e3]
  - iframe [ref=e8]:
    - generic [ref=f1e2]:
      - generic [ref=f1e3]:
        - checkbox "I'm not a robot" [ref=f1e7]
        - generic [ref=f1e11]: I'm not a robot
      - generic [ref=f1e15]: reCAPTCHA
  - separator [ref=e9]
  - generic [ref=e10]:
    - text: About this page
    - text: Our systems have detected unusual traffic from your computer network. This page checks to see if it's really you sending the requests, and not a robot.
    - link "Why did this happen?" [ref=e11] [cursor=pointer]:
      - /url: "#"
    - generic [ref=e12]:
      - text: "IP address: 2401:4900:88f5:cf:142:9e6:6377:5ee2"
      - text: "Time: 2026-04-18T09:06:51Z"
      - text: "URL: https://www.google.com/search?q=how+can+i+help+you&sca_esv=7f063fa5aeb92d1e&source=hp&ei=dkjjacyNBeeOseMPuJbk6AY&iflsig=AFdpzrgAAAAAaeNWhgDX6DQKyViUHWwDIrTZit8T75V-&ved=0ahUKEwjMoK-DhfeTAxVnR2wGHTgLGW0Q4dUDCBY&uact=5&oq=how+can+i+help+you&gs_lp=Egdnd3Mtd2l6IhJob3cgY2FuIGkgaGVscCB5b3UyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAESKtDUOUJWMY_cAN4AJABAJgBuQGgAfwRqgEFMTAuMTC4AQPIAQD4AQGYAhegAssTqAIKwgIKEAAYAxjqAhiPAcICCxAAGIAEGLEDGIMBwgIOEC4YgAQYsQMY0QMYxwHCAgUQLhiABMICCBAAGIAEGLEDwgIIEC4YgAQYsQPCAg4QABiABBixAxiDARiKBcICCxAAGIAEGLEDGIoFwgILEC4YgAQYsQMYigXCAgYQABgWGB7CAgcQABiABBgNwgIHEC4YgAQYDZgDFPEFg1e4mSPmBaOSBwUxMy4xMKAH1JABsgcFMTAuMTC4B6cTwgcGMi0yMS4yyAefAYAIAA&sclient=gws-wiz&sei=gUjjaYzTOveQnesP17ml8QE"
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | test('test', async ({ page }) => {
  4  |   await page.goto('https://www.google.com/?zx=1776502912967');
  5  |   await page.getByRole('combobox', { name: 'Search' }).click();
  6  |   await page.getByRole('combobox', { name: 'Search' }).fill('how can i help you');
  7  |   await page.goto('https://www.google.com/sorry/index?continue=https://www.google.com/search%3Fq%3Dhow%2Bcan%2Bi%2Bhelp%2Byou%26sca_esv%3D7f063fa5aeb92d1e%26source%3Dhp%26ei%3DdkjjacyNBeeOseMPuJbk6AY%26iflsig%3DAFdpzrgAAAAAaeNWhgDX6DQKyViUHWwDIrTZit8T75V-%26ved%3D0ahUKEwjMoK-DhfeTAxVnR2wGHTgLGW0Q4dUDCBY%26uact%3D5%26oq%3Dhow%2Bcan%2Bi%2Bhelp%2Byou%26gs_lp%3DEgdnd3Mtd2l6IhJob3cgY2FuIGkgaGVscCB5b3UyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAESKtDUOUJWMY_cAN4AJABAJgBuQGgAfwRqgEFMTAuMTC4AQPIAQD4AQGYAhegAssTqAIKwgIKEAAYAxjqAhiPAcICCxAAGIAEGLEDGIMBwgIOEC4YgAQYsQMY0QMYxwHCAgUQLhiABMICCBAAGIAEGLEDwgIIEC4YgAQYsQPCAg4QABiABBixAxiDARiKBcICCxAAGIAEGLEDGIoFwgILEC4YgAQYsQMYigXCAgYQABgWGB7CAgcQABiABBgNwgIHEC4YgAQYDZgDFPEFg1e4mSPmBaOSBwUxMy4xMKAH1JABsgcFMTAuMTC4B6cTwgcGMi0yMS4yyAefAYAIAA%26sclient%3Dgws-wiz%26sei%3DgUjjaYzTOveQnesP17ml8QE&q=EhAkAUkAiPUAzwFCCeZjd17iGIKRjc8GIjDqGaRGxfBkMVGmG7uD5XahMg9Sx0dBLeVvaXWCpe1Y8mTb35AJncrbTfPHh4VhKGcyAVJaAUM');
> 8  |   await page.locator('iframe[name="a-rfryof4n9mhi"]').contentFrame().getByRole('checkbox', { name: 'I\'m not a robot' }).click();
     |                                                                                                                          ^ Error: locator.click: Test timeout of 30000ms exceeded.
  9  |   await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="1"]').click();
  10 |   await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="5"]').click();
  11 |   await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="6"]').click();
  12 |   await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="14"]').click();
  13 |   await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().getByRole('button', { name: 'Verify' }).click();
  14 | });
```