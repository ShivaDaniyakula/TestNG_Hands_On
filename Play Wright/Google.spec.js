import { test, expect } from '@playwright/test';

test('test', async ({ page }) => {
  await page.goto('https://www.google.com/?zx=1776502912967');
  await page.getByRole('combobox', { name: 'Search' }).click();
  await page.getByRole('combobox', { name: 'Search' }).fill('how can i help you');
  await page.goto('https://www.google.com/sorry/index?continue=https://www.google.com/search%3Fq%3Dhow%2Bcan%2Bi%2Bhelp%2Byou%26sca_esv%3D7f063fa5aeb92d1e%26source%3Dhp%26ei%3DdkjjacyNBeeOseMPuJbk6AY%26iflsig%3DAFdpzrgAAAAAaeNWhgDX6DQKyViUHWwDIrTZit8T75V-%26ved%3D0ahUKEwjMoK-DhfeTAxVnR2wGHTgLGW0Q4dUDCBY%26uact%3D5%26oq%3Dhow%2Bcan%2Bi%2Bhelp%2Byou%26gs_lp%3DEgdnd3Mtd2l6IhJob3cgY2FuIGkgaGVscCB5b3UyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAESKtDUOUJWMY_cAN4AJABAJgBuQGgAfwRqgEFMTAuMTC4AQPIAQD4AQGYAhegAssTqAIKwgIKEAAYAxjqAhiPAcICCxAAGIAEGLEDGIMBwgIOEC4YgAQYsQMY0QMYxwHCAgUQLhiABMICCBAAGIAEGLEDwgIIEC4YgAQYsQPCAg4QABiABBixAxiDARiKBcICCxAAGIAEGLEDGIoFwgILEC4YgAQYsQMYigXCAgYQABgWGB7CAgcQABiABBgNwgIHEC4YgAQYDZgDFPEFg1e4mSPmBaOSBwUxMy4xMKAH1JABsgcFMTAuMTC4B6cTwgcGMi0yMS4yyAefAYAIAA%26sclient%3Dgws-wiz%26sei%3DgUjjaYzTOveQnesP17ml8QE&q=EhAkAUkAiPUAzwFCCeZjd17iGIKRjc8GIjDqGaRGxfBkMVGmG7uD5XahMg9Sx0dBLeVvaXWCpe1Y8mTb35AJncrbTfPHh4VhKGcyAVJaAUM');
  await page.locator('iframe[name="a-rfryof4n9mhi"]').contentFrame().getByRole('checkbox', { name: 'I\'m not a robot' }).click();
  await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="1"]').click();
  await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="5"]').click();
  await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="6"]').click();
  await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().locator('[id="14"]').click();
  await page.locator('iframe[name="c-rfryof4n9mhi"]').contentFrame().getByRole('button', { name: 'Verify' }).click();
});