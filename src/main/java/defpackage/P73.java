package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class P73 {
    public static C6986pz0 a;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-2127341259);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C7792t.R, c7639sQ, 3080, 6);
            c7639sQ.b0(-1675484380);
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            Object obj = C6300nQ.a;
            if (zBooleanValue) {
                c7639sQ.b0(-1675482604);
                boolean zG = c7639sQ.g(interfaceC6123mk1);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == obj) {
                    objQ = new r(interfaceC6123mk1, 0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                AbstractC8373v83.c((InterfaceC0035Ai0) objQ, c7639sQ, 0);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7524s(i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C7792t.S, c7639sQ, 3080, 6);
            c7639sQ.b0(-1675472896);
            if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                c7639sQ.b0(-1675471306);
                boolean zG2 = c7639sQ.g(interfaceC6123mk2);
                Object objQ2 = c7639sQ.Q();
                if (zG2 || objQ2 == obj) {
                    objQ2 = new r(interfaceC6123mk2, 1);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC8229uc3.a((InterfaceC0035Ai0) objQ2, c7639sQ, 0);
                c7639sQ.r(false);
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C7524s(i, 1);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            AbstractC3692df3.a(a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6), null, false, ZF2.m(-2034665077, c7639sQ, new C8060u(context, interfaceC6123mk2, interfaceC6123mk1)), c7639sQ, 3072);
        }
        BO1 bo1V3 = c7639sQ.v();
        if (bo1V3 != null) {
            bo1V3.d = new C7524s(i, 2);
        }
    }

    public static String b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && (cCharAt < ' ' || cCharAt == 65534 || cCharAt == 65535)) {
                StringBuilder sb = new StringBuilder(str.length());
                int length2 = str.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == '\t' || cCharAt2 == '\n' || cCharAt2 == '\r' || (cCharAt2 >= ' ' && cCharAt2 != 65534 && cCharAt2 != 65535)) {
                        sb.append(cCharAt2);
                    }
                }
                str = sb.toString();
                break;
            }
        }
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false);
    }

    public static final C6986pz0 c() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1D = NK.d(12.0f, 21.35f, -1.45f, -1.32f);
        c0724Gy1D.c(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
        c0724Gy1D.c(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
        c0724Gy1D.d(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
        c0724Gy1D.c(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
        c0724Gy1D.c(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
        c0724Gy1D.d(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
        c0724Gy1D.g(12.0f, 21.35f);
        c0724Gy1D.b();
        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static void d(PdfDocument pdfDocument, File file, ArrayList arrayList) {
        float f;
        float f2;
        Paint paint;
        char c;
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        boolean z = true;
        c5230jQ1.O = 1;
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        PdfDocument.Page pageStartPage = pdfDocument.startPage(new PdfDocument.PageInfo.Builder(595, 842, c5230jQ1.O).create());
        c5766lQ1.O = pageStartPage;
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        c5766lQ2.O = pageStartPage.getCanvas();
        C4964iQ1 c4964iQ1 = new C4964iQ1();
        c4964iQ1.O = 48.0f;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-15658735);
        float f3 = 595;
        float f4 = f3 - (2 * 48.0f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1727Qp1 abstractC1727Qp1 = (AbstractC1727Qp1) it.next();
            if (abstractC1727Qp1 instanceof C1623Pp1) {
                paint2.setTextSize(22.0f);
                paint2.setFakeBoldText(z);
                paint2.setTextAlign(Paint.Align.CENTER);
                for (String str : h(((C1623Pp1) abstractC1727Qp1).a, paint2, f4)) {
                    f(c4964iQ1, pdfDocument, c5766lQ1, c5230jQ1, c5766lQ2, 33.0f);
                    ((Canvas) c5766lQ2.O).drawText(str, f3 / 2.0f, c4964iQ1.O, paint2);
                    c4964iQ1.O += 33.0f;
                }
                paint2.setTextAlign(Paint.Align.LEFT);
                c4964iQ1.O += 8.0f;
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
            } else if (abstractC1727Qp1 instanceof C1311Mp1) {
                C1311Mp1 c1311Mp1 = (C1311Mp1) abstractC1727Qp1;
                c1311Mp1.getClass();
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
                e(paint2, f4, c4964iQ1, c5766lQ2, pdfDocument, c5766lQ1, c5230jQ1, c1311Mp1.a, 15.0f, true);
                paint.setStrokeWidth(1.0f);
                Canvas canvas = (Canvas) c5766lQ2.O;
                float f5 = c4964iQ1.O - 4.5f;
                canvas.drawLine(48.0f, f5, f2 - 48.0f, f5, paint);
                c4964iQ1.O += 4.0f;
            } else {
                f = f4;
                f2 = f3;
                paint = paint2;
                c = 0;
                if (abstractC1727Qp1 instanceof C1415Np1) {
                    C1415Np1 c1415Np1 = (C1415Np1) abstractC1727Qp1;
                    StringBuilder sbI = AbstractC6079mb1.i(c1415Np1.a, " :  ");
                    sbI.append(c1415Np1.b);
                    e(paint, f, c4964iQ1, c5766lQ2, pdfDocument, c5766lQ1, c5230jQ1, sbI.toString(), 12.0f, false);
                } else if (abstractC1727Qp1 instanceof C1208Lp1) {
                    e(paint, f, c4964iQ1, c5766lQ2, pdfDocument, c5766lQ1, c5230jQ1, AbstractC1329Mu.h("•  ", ((C1208Lp1) abstractC1727Qp1).a), 12.0f, false);
                } else if (abstractC1727Qp1 instanceof C1519Op1) {
                    e(paint, f, c4964iQ1, c5766lQ2, pdfDocument, c5766lQ1, c5230jQ1, ((C1519Op1) abstractC1727Qp1).a, 12.0f, false);
                }
            }
            paint2 = paint;
            f4 = f;
            f3 = f2;
            z = true;
        }
        pdfDocument.finishPage((PdfDocument.Page) c5766lQ1.O);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            pdfDocument.writeTo(fileOutputStream);
            AbstractC8254uh3.a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void e(Paint paint, float f, C4964iQ1 c4964iQ1, C5766lQ1 c5766lQ1, PdfDocument pdfDocument, C5766lQ1 c5766lQ2, C5230jQ1 c5230jQ1, String str, float f2, boolean z) {
        paint.setTextSize(f2);
        paint.setFakeBoldText(z);
        paint.setTextAlign(Paint.Align.LEFT);
        float f3 = 1.5f * f2;
        for (String str2 : h(str, paint, f)) {
            f(c4964iQ1, pdfDocument, c5766lQ2, c5230jQ1, c5766lQ1, f3);
            ((Canvas) c5766lQ1.O).drawText(str2, 48.0f, c4964iQ1.O, paint);
            c4964iQ1.O += f3;
        }
        c4964iQ1.O = (f2 * 0.4f) + c4964iQ1.O;
    }

    public static final void f(C4964iQ1 c4964iQ1, PdfDocument pdfDocument, C5766lQ1 c5766lQ1, C5230jQ1 c5230jQ1, C5766lQ1 c5766lQ2, float f) {
        if (c4964iQ1.O + f > 842 - 48.0f) {
            pdfDocument.finishPage((PdfDocument.Page) c5766lQ1.O);
            c5230jQ1.O++;
            PdfDocument.Page pageStartPage = pdfDocument.startPage(new PdfDocument.PageInfo.Builder(595, 842, c5230jQ1.O).create());
            c5766lQ1.O = pageStartPage;
            c5766lQ2.O = pageStartPage.getCanvas();
            c4964iQ1.O = 48.0f;
        }
    }

    public static String g(String str) {
        return AbstractC6079mb1.e("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"", str, "\"/></Relationships>");
    }

    public static List h(String str, Paint paint, float f) {
        if (AbstractC8011tn2.o(str)) {
            return Collections.singletonList("");
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (String str2 : new LQ1("\\s+").h(0, str)) {
            String str3 = sb.length() == 0 ? str2 : ((Object) sb) + " " + str2;
            if (paint.measureText(str3) <= f) {
                sb = new StringBuilder(str3);
            } else {
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb = new StringBuilder(str2);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static void i(File file, ArrayList arrayList) {
        PdfDocument pdfDocument = new PdfDocument();
        try {
            d(pdfDocument, file, arrayList);
        } finally {
            pdfDocument.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    public static void j(File file, String str, List list) {
        int i;
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>");
        int i2 = 0;
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            sb.append("<row r=\"" + i4 + "\">");
            int i5 = i2;
            for (Object obj2 : (List) obj) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                String str2 = (String) obj2;
                StringBuilder sb2 = new StringBuilder();
                while (i5 >= 0) {
                    sb2.insert(i2, (char) ((i5 % 26) + 65));
                    i5 = (i5 / 26) - 1;
                }
                String str3 = sb2.toString() + i4;
                String string = AbstractC5868ln2.s0(str2).toString();
                if (string.length() != 0) {
                    int i7 = string.charAt(i2) == '-' ? 1 : i2;
                    if (i7 >= string.length()) {
                        i = i2;
                    } else {
                        int i8 = i2;
                        int i9 = i8;
                        int i10 = i9;
                        while (true) {
                            if (i7 < string.length()) {
                                char cCharAt = string.charAt(i7);
                                if (Character.isDigit(cCharAt)) {
                                    i9++;
                                    if (i10 == 0) {
                                        i8++;
                                    }
                                } else if (cCharAt != '.' || (i10 = i10 + 1) > 1) {
                                }
                                i7++;
                            } else if (i9 != 0) {
                                i = 0;
                                if (string.charAt(0) == '-') {
                                    string = string.substring(1);
                                }
                                if ((string.length() <= 1 || string.charAt(0) != '0' || string.charAt(1) == '.') && i8 <= 9) {
                                    sb.append(AbstractC6079mb1.f("<c r=\"", str3, "\"><v>", AbstractC5868ln2.s0(str2).toString(), "</v></c>"));
                                }
                            }
                            i = 0;
                        }
                    }
                    sb.append(AbstractC6079mb1.f("<c r=\"", str3, "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">", b(str2), "</t></is></c>"));
                } else {
                    i = i2;
                    sb.append(AbstractC6079mb1.f("<c r=\"", str3, "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">", b(str2), "</t></is></c>"));
                }
                i5 = i6;
                i2 = i;
            }
            sb.append("</row>");
            i3 = i4;
            i2 = i2;
        }
        sb.append("</sheetData></worksheet>");
        k(file, new C5911ly1("[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/><Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>"), new C5911ly1("_rels/.rels", g("xl/workbook.xml")), new C5911ly1("xl/workbook.xml", AbstractC6079mb1.e("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\"><sheets><sheet name=\"", b(AbstractC5868ln2.p0(31, AbstractC8011tn2.o(str) ? "Sheet1" : str)), "\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>")), new C5911ly1("xl/_rels/workbook.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>"), new C5911ly1("xl/worksheets/sheet1.xml", sb.toString()));
    }

    public static void k(File file, C5911ly1... c5911ly1Arr) {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        try {
            for (C5911ly1 c5911ly1 : c5911ly1Arr) {
                String str = (String) c5911ly1.O;
                String str2 = (String) c5911ly1.P;
                zipOutputStream.putNextEntry(new ZipEntry(str));
                zipOutputStream.write(str2.getBytes(SD.a));
                zipOutputStream.closeEntry();
            }
            AbstractC8254uh3.a(zipOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(zipOutputStream, th);
                throw th2;
            }
        }
    }
}
