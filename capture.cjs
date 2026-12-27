const { chromium } = require('playwright');
(async () => {
  const browser = await chromium.launch({channel:'chrome'});
  try {
    const page = await browser.newPage({viewport:{width:1440,height:820}});
    await page.goto('http://localhost:3000/d/spring/spring?orgId=1&kiosk');
    await page.getByText('UP',{exact:true}).first().waitFor();
    await page.waitForTimeout(4000);
    await page.screenshot({path:'captures/grafana.png'});
    await page.goto('http://localhost:9090/targets');
    await page.getByText('spring-boot-app',{exact:false}).first().waitFor();
    await page.waitForTimeout(1500);
    await page.screenshot({path:'captures/prometheus.png'});
  } finally { await browser.close(); }
})();
