# How to Convert HTML Report to PDF

The comprehensive testing report has been created as an HTML file. Here are multiple ways to convert it to PDF:

## Method 1: Using Browser (Easiest - Recommended)

### Step-by-Step:

1. **The HTML report is already open in your browser**
   - File: `COMPREHENSIVE_TESTING_REPORT.html`

2. **Print to PDF:**
   - **On Mac:** Press `Cmd + P` (or File → Print)
   - In the print dialog:
     - Destination/Printer: Select **"Save as PDF"**
     - Layout: **Portrait**
     - Paper Size: **A4** or **Letter**
     - Margins: **Default** or **None** (for full-width)
     - Background graphics: **✓ Check this** (to include colors and backgrounds)
   
3. **Save the PDF:**
   - Click **"Save"** or **"PDF"** button (bottom left)
   - Choose location: Same folder as HTML
   - Filename: `Expense_Tracker_Testing_Report.pdf`
   - Click **"Save"**

4. **Done!**
   - Your PDF is ready with all colors, charts, and formatting

---

## Method 2: Using Command Line (wkhtmltopdf)

### Install wkhtmltopdf:
```bash
# Install via Homebrew
brew install wkhtmltopdf
```

### Convert to PDF:
```bash
cd testing-framework/reports

wkhtmltopdf \
  --enable-local-file-access \
  --print-media-type \
  --page-size A4 \
  --margin-top 10mm \
  --margin-bottom 10mm \
  --margin-left 10mm \
  --margin-right 10mm \
  COMPREHENSIVE_TESTING_REPORT.html \
  Expense_Tracker_Testing_Report.pdf
```

---

## Method 3: Using Python (weasyprint)

### Install weasyprint:
```bash
pip3 install weasyprint
```

### Convert to PDF:
```bash
cd testing-framework/reports

python3 -c "from weasyprint import HTML; HTML('COMPREHENSIVE_TESTING_REPORT.html').write_pdf('Expense_Tracker_Testing_Report.pdf')"
```

---

## Method 4: Online Converter

If the above methods don't work:

1. Upload `COMPREHENSIVE_TESTING_REPORT.html` to any of these sites:
   - https://html2pdf.com/
   - https://www.sejda.com/html-to-pdf
   - https://cloudconvert.com/html-to-pdf

2. Download the generated PDF

---

## Recommended Settings for Best Quality

When printing to PDF from browser:

- ✅ **Enable background graphics** (shows colors and styling)
- ✅ **Paper size:** A4 (210mm × 297mm)
- ✅ **Orientation:** Portrait
- ✅ **Margins:** Default (or Minimum)
- ✅ **Scale:** 100% (or "Fit to Page")
- ✅ **Headers/Footers:** Remove (for cleaner look)

---

## Expected Result

The PDF will include:

- 📄 **18 pages** of comprehensive report
- 🎨 **Full color** with purple/blue theme
- 📊 **Tables and charts** preserved
- 📋 **Table of contents** with page numbers
- ✅ **Status badges** and icons
- 📝 **Professional formatting**
- 🖼️ **Placeholders for screenshots** (note: actual screenshots need to be manually added if desired)

---

## Screenshot Integration (Optional)

If you want to add actual screenshots to the report:

### Manual Method:
1. Open the HTML file in a text editor
2. Find the `<!-- Screenshot placeholders -->` comments
3. Add image tags with your screenshot paths:
   ```html
   <img src="../cypress/cypress/screenshots/expense-tracker.cy.js/01-login-page.png" class="screenshot">
   <p class="screenshot-caption">Login Page</p>
   ```
4. Save and re-convert to PDF

### Or Use Image Editing:
1. Convert HTML to PDF first
2. Use PDF editor (Adobe Acrobat, Preview on Mac) to insert images
3. Add screenshots at relevant sections

---

## Quick Command (Mac - Easiest)

```bash
# Navigate to reports folder
cd "/Users/kirthishshetty/Desktop/Software Testing/Wallet-sotware-testing/testing-framework/reports"

# Open in browser and use Cmd+P → Save as PDF
open COMPREHENSIVE_TESTING_REPORT.html

# Then: Cmd+P → Save as PDF → Done!
```

---

## Troubleshooting

### Issue: Colors not showing in PDF
**Solution:** Enable "Background graphics" in print settings

### Issue: Pages cut off
**Solution:** Adjust margins or use "Fit to page" option

### Issue: Text too small
**Solution:** Increase scale to 110-120% before printing

### Issue: Want better quality
**Solution:** Use Method 2 (wkhtmltopdf) for professional output

---

## File Locations

- **HTML Report:** `testing-framework/reports/COMPREHENSIVE_TESTING_REPORT.html`
- **PDF Output:** Save as `testing-framework/reports/Expense_Tracker_Testing_Report.pdf`
- **Cypress Screenshots:** `testing-framework/cypress/cypress/screenshots/`
- **Selenium Screenshots:** `testing-framework/selenium-pom/screenshots/`

---

**Recommended:** Use Method 1 (Browser Print to PDF) - It's the fastest and easiest!

Just press **Cmd + P** in the browser window that just opened! 🚀
