package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.URLEncoder;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ND2 implements InterfaceC3035bC2 {
    public static volatile C7590sD2 f;
    public static final Object g = new Object();
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final List d;
    public final Object e;

    public ND2(C6247nC2 c6247nC2, C6247nC2 c6247nC3, C6247nC2 c6247nC4) {
        this.a = 1;
        this.b = c6247nC2;
        this.c = c6247nC3;
        this.e = c6247nC4;
        this.d = AbstractC6820pM.i("find_tool", "run_tool");
    }

    public static String C(String str, R40 r40) {
        String string = AbstractC5868ln2.s0(r40.f).toString();
        if (string.length() == 0) {
            return AbstractC5868ln2.s0(str).toString();
        }
        String string2 = AbstractC5868ln2.s0(str).toString();
        return AbstractC5868ln2.x(string2, string, false) ? string2 : NK.g(string2, "\n\n", string);
    }

    public static final JSONObject d(ND2 nd2, String str) throws JSONException {
        nd2.getClass();
        String strX = nd2.x(AbstractC8011tn2.o(str) ? (String) nd2.b : str);
        if (strX == null) {
            return nd2.p(str);
        }
        JSONArray jSONArrayOptJSONArray = nd2.m("channels", "part=snippet,statistics&id=".concat(strX)).optJSONArray("items");
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
        if (jSONObjectOptJSONObject == null) {
            return AbstractC0094Ax.r("success", "message", "Us channel ki detail nahi mili.", false);
        }
        JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject("snippet");
        JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject("statistics");
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(jSONObject2.optString("viewCount", "0"), "\nVideos: ", jSONObject2.optString("videoCount", "0"), AbstractC0094Ax.n("Channel: ", jSONObject.optString("title"), "\nSubscribers: ", jSONObject2.optBoolean("hiddenSubscriberCount", false) ? "chhupaye hue" : jSONObject2.optString("subscriberCount", "0"), "\nTotal views: ")), true);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0258  */
    /* JADX WARN: Code duplicated, block: B:234:0x042e A[Catch: all -> 0x042a, TRY_LEAVE, TryCatch #12 {all -> 0x042a, blocks: (B:228:0x0423, B:234:0x042e), top: B:332:0x0423 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0440  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r4v16, types: [android.graphics.Matrix, android.graphics.Rect, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.graphics.pdf.PdfRenderer$Page, java.lang.AutoCloseable] */
    public static final Object e(ND2 nd2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException, InterruptedException {
        Throwable th;
        String str;
        Object nu1;
        String name;
        String strD;
        Object c6287nM2;
        String str2;
        Object c6287nM3;
        boolean z;
        Object nu2;
        String strConcat;
        Object c6019mM2;
        String str3;
        String str4;
        ?? nu3;
        String str5;
        JSONObject jSONObject2;
        Object nu4;
        String strG;
        ?? OpenInputStream;
        Throwable th2;
        nd2.getClass();
        String string = AbstractC5868ln2.s0(jSONObject.optString("path")).toString();
        if (string.length() == 0) {
            string = AbstractC0094Ax.j("query", jSONObject);
        }
        if (AbstractC6089md1.b(string)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", string, "' Termux ke apne private folder me hai — use sirf Termux khol sakta hai, main seedhe nahi. Pehle termux_run se file ko internal storage me copy karo (jaise: cp ", string, " /sdcard/Maya/), phir look_at_file ko us naye path ke saath dobara chalao. Text file ho to termux_read_file se seedha padh sakti ho."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        int length = string.length();
        Context context = (Context) nd2.e;
        C9304yd1 c9304yd1 = (C9304yd1) nd2.c;
        if (length == 0) {
            if (c9304yd1.d()) {
                C9036xd1 c9036xd1C = c9304yd1.c("", EnumC8768wd1.O);
                if (c9036xd1C == null) {
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Gallery me koi photo nahi mili.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                    c6287nM3 = new C6019mM2(jSONObjectR2);
                } else {
                    th = null;
                    c6019mM2 = new C6287nM2(new C6956pr2(c9036xd1C.a, c9036xd1C.b, th, c9036xd1C.d, 13));
                    c6287nM3 = c6019mM2;
                    str = "";
                }
            } else {
                c6287nM3 = new C6019mM2(q());
            }
            str = "";
            th = null;
        } else {
            th = null;
            if (!AbstractC6089md1.c(string)) {
                if (c9304yd1.d()) {
                    C9036xd1 c9036xd1C2 = c9304yd1.c(string, EnumC8768wd1.T);
                    if (c9036xd1C2 == null) {
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string, "' naam ki koi file gallery ya storage me nahi mili. Poora path do (jaise /sdcard/Maya/photo.jpg), ya find_files se naam dekh lo."), false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        c6019mM2 = new C6019mM2(jSONObjectR3);
                        c6287nM3 = c6019mM2;
                    } else {
                        c6287nM3 = new C6287nM2(new C6956pr2(c9036xd1C2.a, c9036xd1C2.b, th, c9036xd1C2.d, 13));
                    }
                } else {
                    c6287nM3 = new C6019mM2(q());
                }
                str = "";
            } else if (AbstractC8011tn2.u(string, "content://", false)) {
                C9036xd1 c9036xd1E = c9304yd1.e(string);
                if (c9036xd1E == null || (str3 = c9036xd1E.a) == null) {
                    str3 = "file";
                }
                c6287nM3 = new C6287nM2(new C6956pr2(str3, Uri.parse(string), th, (c9036xd1E == null || (str4 = c9036xd1E.d) == null) ? "*/*" : str4, 13));
                str = "";
            } else {
                String strE = AbstractC6089md1.e(string);
                if (strE == null) {
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string, "' phone ke internal storage ka path nahi hai — main sirf /sdcard (internal storage) ke andar ki files khol sakti hoon."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR4.put("_reason", "needs_input");
                    }
                    c6019mM2 = new C6019mM2(jSONObjectR4);
                    c6287nM3 = c6019mM2;
                    str = "";
                } else {
                    File file = new File(strE);
                    str = "";
                    C9036xd1 c9036xd1E2 = c9304yd1.e(strE);
                    try {
                        nu1 = Boolean.valueOf(file.isFile() && file.canRead());
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    boolean zBooleanValue = ((Boolean) nu1).booleanValue();
                    if (c9036xd1E2 != null || zBooleanValue) {
                        if (c9036xd1E2 == null || (name = c9036xd1E2.a) == null) {
                            name = file.getName();
                        }
                        String str6 = name;
                        Uri uri = c9036xd1E2 != null ? c9036xd1E2.b : null;
                        File file2 = zBooleanValue ? file : null;
                        if (c9036xd1E2 == null || (str2 = c9036xd1E2.d) == null) {
                            strD = AbstractC6089md1.d(str6);
                        } else {
                            if (!(!str2.equals("*/*"))) {
                                str2 = null;
                            }
                            if (str2 == null) {
                                strD = AbstractC6089md1.d(str6);
                            } else {
                                strD = str2;
                            }
                        }
                        c6287nM2 = new C6287nM2(new C6956pr2(str6, uri, file2, strD, 13));
                    } else {
                        if (AbstractC6089md1.c.contains(AbstractC6089md1.a(strE))) {
                            z = true;
                        } else {
                            String strD2 = AbstractC6089md1.d(strE);
                            if (AbstractC8011tn2.u(strD2, "video/", false) || AbstractC8011tn2.u(strD2, "audio/", false)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z && !c9304yd1.d()) {
                            strConcat = "Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow karo.";
                        } else if (z) {
                            strConcat = "Us path pe aisi koi file nahi mili — naam aur folder dobara check karo.";
                        } else {
                            try {
                                context.getPackageManager().getPackageInfo("com.termux", 0);
                                nu2 = Boolean.TRUE;
                            } catch (Throwable th4) {
                                nu2 = new NU1(th4);
                            }
                            Object obj2 = Boolean.FALSE;
                            if (nu2 instanceof NU1) {
                                nu2 = obj2;
                            }
                            strConcat = "Ya to file wahan nahi hai, ya Android is app ko photo/video/audio ke alawa doosri files seedhe kholne nahi deta.".concat(((Boolean) nu2).booleanValue() ? " Termux se padh lo: termux_read_file." : str);
                        }
                        JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", strE, "' khul nahi paayi. ", strConcat), false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR5.put("_reason", "not_found");
                        }
                        c6287nM2 = new C6019mM2(jSONObjectR5);
                    }
                    c6287nM3 = c6287nM2;
                }
            }
        }
        if (!(c6287nM3 instanceof C6287nM2)) {
            if (c6287nM3 instanceof C6019mM2) {
                return ((C6019mM2) c6287nM3).a;
            }
            throw new C6288nN();
        }
        C6956pr2 c6956pr2 = ((C6287nM2) c6287nM3).a;
        String str7 = (String) c6956pr2.P;
        String str8 = (String) c6956pr2.S;
        if (!AbstractC8011tn2.u(str8, "image/", false)) {
            if (!AbstractC6089md1.c.contains(AbstractC6089md1.a(str7))) {
                boolean zEquals = str8.equals("application/pdf");
                File file3 = (File) c6956pr2.R;
                Uri uri2 = (Uri) c6956pr2.Q;
                String str9 = (String) c6956pr2.P;
                if (!zEquals && !AbstractC6089md1.a(str7).equals("pdf")) {
                    th = null;
                    if (AbstractC8011tn2.u(str8, "video/", false) || AbstractC8011tn2.u(str8, "audio/", false)) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str7, "' ek ", AbstractC5868ln2.l0(str8, '/', str8), " file hai — ise main dekh ya sun kar samajh nahi sakti. open_file se chala sakti hoon, ya kisi ko bhej sakti hoon."), false);
                    }
                    int iOptInt = jSONObject.optInt("offset", 0);
                    int i = iOptInt < 0 ? 0 : iOptInt;
                    try {
                        if (uri2 != null) {
                            OpenInputStream = context.getContentResolver().openInputStream(uri2);
                        } else {
                            OpenInputStream = file3 != null ? new FileInputStream(file3) : th;
                        }
                        try {
                            if (OpenInputStream != 0) {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[16384];
                                    while (byteArrayOutputStream.size() < 524288) {
                                        try {
                                            int i2 = OpenInputStream.read(bArr);
                                            if (i2 < 0) {
                                                break;
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i2);
                                        } catch (Throwable th5) {
                                            th2 = th5;
                                            try {
                                                throw th2;
                                            } catch (Throwable th6) {
                                                AbstractC8254uh3.a(OpenInputStream, th2);
                                                throw th6;
                                            }
                                        }
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    th = th;
                                    AbstractC8254uh3.a(OpenInputStream, th);
                                    nu4 = byteArray;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } else {
                                th = th;
                                nu4 = th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            nu4 = new NU1(th);
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        th = th;
                    }
                    if (nu4 instanceof NU1) {
                        nu4 = th;
                    }
                    byte[] bArr2 = (byte[]) nu4;
                    if (bArr2 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str9, "' khul nahi paayi."), false);
                    }
                    if (bArr2.length == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str9, "' khaali hai — usme kuch likha nahi."), true);
                    }
                    List listM = AbstractC0450Ei.M(2048, bArr2);
                    if (!listM.isEmpty()) {
                        Iterator it = listM.iterator();
                        while (it.hasNext()) {
                            if (((Number) it.next()).byteValue() == 0) {
                                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC0094Ax.n("'", str9, "' text file nahi hai (", str8, ", "), bArr2.length / 1024, " KB) — ise main padh nahi sakti. open_file se uski app me khol sakti hoon."), false);
                            }
                        }
                    }
                    String str10 = new String(bArr2, SD.a);
                    if (i >= str10.length()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC1329Mu.l("'", str10.length(), str9, "' me ", " hi characters hain — offset "), i, " uske baad hai."), false);
                    }
                    int iMin = Math.min(str10.length(), i + 5000);
                    if (iMin < str10.length()) {
                        strG = AbstractC1329Mu.g("\n[Aage aur hai — baaki ke liye offset=", iMin, " ke saath dobara chalao.]");
                    } else {
                        strG = bArr2.length >= 524288 ? "\n[File bahut badi hai; sirf pehla 512 KB padha gaya.]" : str;
                    }
                    int length2 = str10.length();
                    String strSubstring = str10.substring(i, iMin);
                    StringBuilder sbL = AbstractC1329Mu.l("'", i, str9, "' (characters ", "-");
                    AbstractC0094Ax.x(sbL, iMin, ", kul ", length2, "):\n");
                    return AbstractC0094Ax.r("success", "message", NK.h(sbL, strSubstring, strG), true);
                }
                ?? r4 = th;
                int iOptInt2 = jSONObject.optInt("page", 1);
                if (file3 != null) {
                    try {
                        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 268435456);
                        nu3 = parcelFileDescriptorOpen;
                        if (parcelFileDescriptorOpen == null) {
                            if (uri2 != null) {
                                nu3 = context.getContentResolver().openFileDescriptor(uri2, "r");
                            } else {
                                nu3 = r4;
                            }
                        }
                    } catch (Throwable th10) {
                        nu3 = new NU1(th10);
                    }
                } else if (uri2 != null) {
                    nu3 = context.getContentResolver().openFileDescriptor(uri2, "r");
                } else {
                    nu3 = r4;
                }
                boolean z2 = nu3 instanceof NU1;
                ?? r15 = nu3;
                if (z2) {
                    r15 = r4;
                }
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) r15;
                if (parcelFileDescriptor == null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("PDF '", str9, "' khul nahi paayi."), false);
                }
                try {
                    try {
                        PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptor);
                        try {
                            int pageCount = pdfRenderer.getPageCount();
                            if (pageCount == 0) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("success", false);
                                jSONObject3.put("message", "PDF '" + str9 + "' me koi page nahi hai.");
                                try {
                                    pdfRenderer.close();
                                } catch (Throwable unused) {
                                }
                                try {
                                    parcelFileDescriptor.close();
                                } catch (Throwable unused2) {
                                }
                                return jSONObject3;
                            }
                            int i3 = AbstractC9316yf3.i(iOptInt2 - 1, 0, pageCount - 1);
                            ?? OpenPage = pdfRenderer.openPage(i3);
                            try {
                                float fMax = 1600.0f / Math.max(OpenPage.getWidth(), OpenPage.getHeight());
                                int width = (int) (OpenPage.getWidth() * fMax);
                                if (width < 1) {
                                    width = 1;
                                }
                                int height = (int) (OpenPage.getHeight() * fMax);
                                if (height < 1) {
                                    height = 1;
                                }
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                                bitmapCreateBitmap.eraseColor(-1);
                                OpenPage.render(bitmapCreateBitmap, r4, r4, 1);
                                AbstractC3944ec3.f(OpenPage, r4);
                                try {
                                    C6734p21 c6734p21 = (C6734p21) nd2.b;
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream2);
                                    int i4 = i3 + 1;
                                    boolean zC = c6734p21.c(String.format("[FILE] Ye PDF '%s' ka page %d (kul %d) hai, tasveer ke roop me. Ise padh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{str9, Integer.valueOf(i4), Integer.valueOf(pageCount)}, 3)), byteArrayOutputStream2.toByteArray());
                                    bitmapCreateBitmap.recycle();
                                    if (i4 < pageCount) {
                                        str5 = " Agla page: page=" + (i3 + 2) + ".";
                                    } else {
                                        str5 = str;
                                    }
                                    if (zC) {
                                        String str11 = "PDF '" + str9 + "' ka page " + i4 + " (kul " + pageCount + ") is result ke saath tumhe DIKH raha hai — padh kar batao." + str5;
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", true);
                                        jSONObject2.put("message", str11);
                                    } else {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", false);
                                        jSONObject2.put("message", "PDF '" + str9 + "' mil gayi (" + pageCount + " pages), par ise main page ki tasveer ke roop me hi dikha sakti hoon aur tumhara abhi ka model tasveer nahi dekh sakta — isliye padh nahi paayi. Andaza mat lagao; user ko batao ki image wala model chahiye.");
                                    }
                                    JSONObject jSONObject4 = jSONObject2;
                                    try {
                                        pdfRenderer.close();
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        parcelFileDescriptor.close();
                                        return jSONObject4;
                                    } catch (Throwable unused4) {
                                        return jSONObject4;
                                    }
                                } catch (Throwable th11) {
                                    bitmapCreateBitmap.recycle();
                                    throw th11;
                                }
                            } catch (Throwable th12) {
                                try {
                                    throw th12;
                                } catch (Throwable th13) {
                                    AbstractC3944ec3.f(OpenPage, th12);
                                    throw th13;
                                }
                            }
                        } catch (Throwable th14) {
                            try {
                                pdfRenderer.close();
                            } catch (Throwable unused5) {
                            }
                            try {
                                parcelFileDescriptor.close();
                                throw th14;
                            } catch (Throwable unused6) {
                                throw th14;
                            }
                        }
                    } catch (SecurityException unused7) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (Throwable unused8) {
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("PDF '", str9, "' pe password laga hai — ise khol nahi sakti."), false);
                    } catch (Exception unused9) {
                        parcelFileDescriptor.close();
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str9, "' sahi PDF nahi lag rahi — khul nahi paayi."), false);
                    }
                } catch (Throwable unused10) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str9, "' sahi PDF nahi lag rahi — khul nahi paayi."), false);
                }
            }
        }
        return nd2.s(c6956pr2, interfaceC4174fU);
    }

    public static final JSONObject f(ND2 nd2, String str, int i) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        nd2.getClass();
        int i2 = AbstractC9316yf3.i(i, 1, 15);
        String strX = nd2.x(AbstractC8011tn2.o(str) ? (String) nd2.b : str);
        if (strX == null) {
            return nd2.p(str);
        }
        JSONArray jSONArrayOptJSONArray = nd2.m("channels", "part=contentDetails&id=".concat(strX)).optJSONArray("items");
        List list = null;
        String strOptString = (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("contentDetails")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("relatedPlaylists")) == null) ? null : jSONObjectOptJSONObject3.optString("uploads");
        if (strOptString == null) {
            return AbstractC0094Ax.r("success", "message", "Channel ke uploads nahi mile.", false);
        }
        JSONArray jSONArrayOptJSONArray2 = nd2.m("playlistItems", AbstractC6079mb1.c(i2, "part=contentDetails&maxResults=", "&playlistId=", strOptString)).optJSONArray("items");
        if (jSONArrayOptJSONArray2 != null) {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.getJSONObject(it.a()).optJSONObject("contentDetails");
                String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("videoId") : null;
                if (strOptString2 != null) {
                    arrayList.add(strOptString2);
                }
            }
            list = arrayList;
        }
        if (list == null) {
            list = Q50.O;
        }
        List list2 = list;
        if (list2.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Is channel pe abhi koi video nahi hai.", true);
        }
        JSONArray jSONArrayOptJSONArray3 = nd2.m("videos", "part=snippet,statistics&id=".concat(AbstractC6552oM.Q(list2, ",", null, null, null, 62))).optJSONArray("items");
        return jSONArrayOptJSONArray3 == null ? AbstractC0094Ax.r("success", "message", "Video stats nahi mili.", false) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(jSONArrayOptJSONArray3.length(), "Recent ", " videos:\n", AbstractC6552oM.Q(AbstractC9316yf3.o(0, jSONArrayOptJSONArray3.length()), "\n", null, null, new C2316Wg2(jSONArrayOptJSONArray3, 20), 30)), true);
    }

    public static final JSONObject g(ND2 nd2, String str) {
        nd2.getClass();
        String string = AbstractC5868ln2.s0(str).toString();
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("(?:v=|youtu\\.be/|/shorts/|/embed/)([\\w-]{11})").matcher(string), 0, string);
        if (c6869pY0A != null) {
            string = (String) ((C6333nY0) c6869pY0A.a()).get(1);
        } else if (!Pattern.compile("[\\w-]{11}").matcher(string).matches()) {
            string = null;
        }
        if (string == null) {
            return AbstractC0094Ax.r("success", "message", "Video ID samajh nahi aayi — URL ya ID do.", false);
        }
        JSONArray jSONArrayOptJSONArray = nd2.m("videos", "part=snippet,statistics&id=".concat(string)).optJSONArray("items");
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
        if (jSONObjectOptJSONObject == null) {
            return AbstractC0094Ax.r("success", "message", "Us video ki detail nahi mili.", false);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("statistics");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(jSONObjectOptJSONObject2.optString("likeCount", "0"), "\nComments: ", jSONObjectOptJSONObject2.optString("commentCount", "0"), AbstractC0094Ax.n("Video: ", jSONObjectOptJSONObject.getJSONObject("snippet").optString("title"), "\nViews: ", jSONObjectOptJSONObject2.optString("viewCount", "0"), "\nLikes: ")), true);
    }

    public static String n(FD2 fd2) {
        C8930xD2 c8930xD2 = C8930xD2.a;
        boolean zA = fd2.a();
        SharedPreferences sharedPreferences = fd2.b;
        boolean z = sharedPreferences.getBoolean("voice_check", true) && FD2.j();
        boolean z2 = sharedPreferences.getBoolean("open_disarm", false);
        if (zA) {
            return "Band karne ke liye phone ke paas aakar bolo \"touch guard band karo\" - sirf tumhari awaaz se hoga, phone unlock karne se bhi nahi. God Mode khud sirf Settings / Advanced / Touch Guard se off hota hai.";
        }
        if (z) {
            return "Band karne ke liye bolo \"touch guard band karo\" - main tumhari awaaz pehchan lungi; ya phone unlock karke bolo.";
        }
        return z2 ? "Band karne ke liye koi bhi bol sakta hai \"touch guard band karo\" - ye setting tumne khud on ki hai." : "Band karne ke liye phone unlock karo aur bolo \"touch guard band karo\".";
    }

    public static JSONObject o() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Touch Guard matlab: tum phone rakh ke jao, aur koi usko haath lagaye to main uski front camera se photo loon, tumhe awaaz de kar bataun, usko warning doon aur siren bajaun. Ye abhi Settings me on nahi hai, isliye bolne se chalu nahi hua. Ek baar Settings / Advanced / Touch Guard me jaake \"Touch Guard chalu karo\" switch on karo - uske baad hamesha bas \"touch guard on karo\" aur \"touch guard band karo\" bolna kaafi hai.", false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR;
    }

    public static JSONObject q() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir main file dekh paungi.", false);
        if (!AbstractC8011tn2.o("needs_permission")) {
            jSONObjectR.put("_reason", "needs_permission");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:114:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:58:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0151  */
    /* JADX WARN: Code duplicated, block: B:78:0x0155  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x017c, please report this as an issue */
    public Object A(String str, double d, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C8986xR2 c8986xR2;
        String str4;
        ND2 nd2;
        String str5;
        double d2;
        String str6;
        Object obj;
        String str7;
        String str8;
        String str9;
        ND2 nd3;
        C0029Ag2 c0029Ag2;
        Boolean bool;
        Boolean bool2;
        String str10;
        Double d3;
        ZK1 zk1A;
        String str11;
        String strE;
        String str12;
        double d4;
        String str13;
        String str14;
        if (interfaceC4174fU instanceof C8986xR2) {
            c8986xR2 = (C8986xR2) interfaceC4174fU;
            int i = c8986xR2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8986xR2.Y = i - Integer.MIN_VALUE;
            } else {
                c8986xR2 = new C8986xR2(this, interfaceC4174fU);
            }
        } else {
            c8986xR2 = new C8986xR2(this, interfaceC4174fU);
        }
        Object obj2 = c8986xR2.W;
        XU xu = XU.O;
        int i2 = c8986xR2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                d2 = c8986xR2.V;
                str6 = c8986xR2.U;
                String str15 = c8986xR2.T;
                str5 = c8986xR2.S;
                nd2 = c8986xR2.R;
                Gg3.i(obj2);
                obj = obj2;
                str4 = str15;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d2 = c8986xR2.V;
                str8 = c8986xR2.U;
                str7 = c8986xR2.T;
                str9 = c8986xR2.S;
                nd3 = c8986xR2.R;
                Gg3.i(obj2);
            }
            c0029Ag2 = (C0029Ag2) obj2;
            switch (AbstractC5868ln2.s0(str9).toString().toLowerCase(Locale.ROOT)) {
                case "neeche":
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                    break;
                case "up":
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                    break;
                case "down":
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                    break;
                case "over":
                case "upar":
                case "above":
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                    break;
                case "below":
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                    break;
                case "cross":
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                    break;
                case "under":
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                    break;
                default:
                    bool = null;
                    break;
            }
            VV0 vv0 = (VV0) nd3.e;
            if (c0029Ag2 != null || (str14 = c0029Ag2.b) == null) {
                str10 = str8;
            } else {
                str10 = str14;
            }
            if (c0029Ag2 != null) {
                d3 = new Double(c0029Ag2.d);
            } else {
                d3 = null;
            }
            zk1A = VV0.a(vv0, str8, str10, d2, bool, d3, AbstractC5868ln2.s0(str7).toString(), 64);
            if (zk1A == null) {
                return AbstractC0094Ax.r("success", "message", "Alert set nahi hua — ya price galat hai, ya 30 alerts already armed hain.", false);
            }
            ((InterfaceC0035Ai0) nd3.b).a();
            str11 = "?";
            if (c0029Ag2 != null) {
                d4 = c0029Ag2.d;
                if (!Double.isNaN(d4) || Double.isInfinite(d4)) {
                    str13 = "?";
                } else {
                    str13 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d4)}, 1));
                }
                strE = AbstractC6079mb1.e(" Abhi ", str13, " pe hai.");
                if (strE == null) {
                    strE = "";
                }
            } else {
                strE = "";
            }
            String str16 = C3911eV0.f(str8) ? "" : " Market band hai, isliye khulne ke baad se watch karungi.";
            if (zk1A.d) {
                str12 = "≥";
            } else {
                str12 = "≤";
            }
            if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                str11 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Alert lag gaya: ", str8, " ", str12, " "), str11, ".", strE, str16), true);
        }
        Gg3.i(obj2);
        if (AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Kis stock pe alert lagana hai?", false);
        }
        if (Double.isNaN(d) || d <= 0.0d) {
            return AbstractC0094Ax.r("success", "message", "Kis price pe batana hai, wo bolo.", false);
        }
        c8986xR2.R = this;
        c8986xR2.S = str;
        str4 = str2;
        c8986xR2.T = str4;
        c8986xR2.U = str3;
        c8986xR2.V = d;
        c8986xR2.Y = 1;
        Object objH = ((C3644dV0) this.c).h(str, c8986xR2);
        if (objH == xu) {
            return xu;
        }
        nd2 = this;
        str5 = str;
        d2 = d;
        str6 = str3;
        obj = objH;
        String str17 = (String) obj;
        if (str17 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str5, "' ka symbol nahi mila."), false);
        }
        C3644dV0 c3644dV0 = (C3644dV0) nd2.c;
        c8986xR2.R = nd2;
        c8986xR2.S = str4;
        c8986xR2.T = str6;
        c8986xR2.U = str17;
        c8986xR2.V = d2;
        c8986xR2.Y = 2;
        Object objG = c3644dV0.g(str17, c8986xR2);
        if (objG == xu) {
            return xu;
        }
        str7 = str6;
        str8 = str17;
        str9 = str4;
        obj2 = objG;
        nd3 = nd2;
        c0029Ag2 = (C0029Ag2) obj2;
        switch (AbstractC5868ln2.s0(str9).toString().toLowerCase(Locale.ROOT)) {
            case -1049377710:
                if (r7.equals("neeche")) {
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                }
                break;
            case 3739:
                if (r7.equals("up")) {
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                }
                break;
            case 3089570:
                if (r7.equals("down")) {
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                }
                break;
            case 3423444:
                if (r7.equals("over")) {
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                }
                break;
            case 3596300:
                if (r7.equals("upar")) {
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                }
                break;
            case 92611485:
                if (r7.equals("above")) {
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                }
                break;
            case 93621297:
                if (r7.equals("below")) {
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                }
                break;
            case 94935104:
                if (r7.equals("cross")) {
                    bool2 = Boolean.TRUE;
                    bool = bool2;
                }
                break;
            case 111428312:
                if (r7.equals("under")) {
                    bool2 = Boolean.FALSE;
                    bool = bool2;
                }
                break;
            default:
                bool = null;
                break;
        }
        VV0 vv1 = (VV0) nd3.e;
        if (c0029Ag2 != null) {
            str10 = str8;
        } else {
            str10 = str8;
        }
        if (c0029Ag2 != null) {
            d3 = new Double(c0029Ag2.d);
        } else {
            d3 = null;
        }
        zk1A = VV0.a(vv1, str8, str10, d2, bool, d3, AbstractC5868ln2.s0(str7).toString(), 64);
        if (zk1A == null) {
            return AbstractC0094Ax.r("success", "message", "Alert set nahi hua — ya price galat hai, ya 30 alerts already armed hain.", false);
        }
        ((InterfaceC0035Ai0) nd3.b).a();
        str11 = "?";
        if (c0029Ag2 != null) {
            d4 = c0029Ag2.d;
            if (Double.isNaN(d4)) {
                str13 = "?";
            } else {
                str13 = "?";
            }
            strE = AbstractC6079mb1.e(" Abhi ", str13, " pe hai.");
            if (strE == null) {
                strE = "";
            }
        } else {
            strE = "";
        }
        if (C3911eV0.f(str8)) {
        }
        if (zk1A.d) {
            str12 = "≥";
        } else {
            str12 = "≤";
        }
        if (!Double.isNaN(d2)) {
            str11 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Alert lag gaya: ", str8, " ", str12, " "), str11, ".", strE, str16), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object B(InterfaceC4174fU interfaceC4174fU) {
        C9254yR2 c9254yR2;
        List list;
        ND2 nd2;
        C0029Ag2 c0029Ag2;
        String strD;
        C5911ly1 c5911ly1;
        if (interfaceC4174fU instanceof C9254yR2) {
            c9254yR2 = (C9254yR2) interfaceC4174fU;
            int i = c9254yR2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9254yR2.V = i - Integer.MIN_VALUE;
            } else {
                c9254yR2 = new C9254yR2(this, interfaceC4174fU);
            }
        } else {
            c9254yR2 = new C9254yR2(this, interfaceC4174fU);
        }
        Object obj = c9254yR2.T;
        XU xu = XU.O;
        int i2 = c9254yR2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            VV0 vv0 = (VV0) this.e;
            vv0.e();
            List list2 = (List) vv0.c.getValue();
            if (list2.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", "Watchlist khali hai. Koi stock add karne ko bolo — 'Reliance ko watchlist me daal do'.", true);
            }
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5771lR2) it.next()).a);
            }
            c9254yR2.R = this;
            c9254yR2.S = list2;
            c9254yR2.V = 1;
            Object objB = ((C3644dV0) this.c).b(arrayList, c9254yR2);
            if (objB == xu) {
                return xu;
            }
            list = list2;
            obj = objB;
            nd2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = c9254yR2.S;
            nd2 = c9254yR2.R;
            Gg3.i(obj);
        }
        Map map = (Map) obj;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C5771lR2 c5771lR2 = (C5771lR2) it2.next();
            C0029Ag2 c0029Ag3 = (C0029Ag2) map.get(c5771lR2.a);
            String str = c5771lR2.a;
            if (c0029Ag3 == null) {
                c5911ly1 = new C5911ly1(AbstractC3708dj.j(str, ": price nahi mila"), new Double(0.0d));
            } else {
                Double dA = c0029Ag3.a();
                double dDoubleValue = dA != null ? dA.doubleValue() : 0.0d;
                StringBuilder sbI = AbstractC6079mb1.i(str, " (");
                sbI.append(c0029Ag3.b);
                sbI.append("): ");
                double d = c0029Ag3.d;
                String str2 = "?";
                sbI.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                sbI.append(" ");
                sbI.append(dDoubleValue >= 0.0d ? "+" : "");
                if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                    str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                }
                sbI.append(str2);
                sbI.append('%');
                String str3 = c5771lR2.d;
                if (!AbstractC8011tn2.o(str3)) {
                    sbI.append(" — ");
                    sbI.append(str3);
                }
                c5911ly1 = new C5911ly1(sbI.toString(), new Double(Math.abs(dDoubleValue)));
            }
            arrayList2.add(c5911ly1);
        }
        List listK0 = AbstractC6552oM.k0(arrayList2, new O92(25));
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it3 = listK0.iterator();
        while (it3.hasNext()) {
            arrayList3.add((String) ((C5911ly1) it3.next()).O);
        }
        int size = ((VV0) nd2.e).d().size();
        Iterator it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                c0029Ag2 = null;
                break;
            }
            c0029Ag2 = (C0029Ag2) map.get(((C5771lR2) it4.next()).a);
        } while (c0029Ag2 == null);
        int size2 = list.size();
        if (c0029Ag2 == null) {
            ZoneId zoneId = C3911eV0.a;
            String str4 = ((C5771lR2) AbstractC6552oM.I(list)).a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iE = C3911eV0.e(str4);
            if (iE == 3) {
                strD = "crypto — trades 24/7";
            } else {
                strD = AbstractC7055qD2.e(iE).concat(C3911eV0.c(jCurrentTimeMillis, str4) ? " open" : " closed");
            }
        } else {
            ZoneId zoneId2 = C3911eV0.a;
            strD = C3911eV0.d(c0029Ag2.a, c0029Ag2.i);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(AbstractC6552oM.Q(arrayList3, "\n", null, null, null, 62), size > 0 ? AbstractC1329Mu.g("\n", size, " price alert armed hain.") : "", "\n(Sirf information — investment advice nahi; market me risk hota hai.)", AbstractC0094Ax.k("Watchlist (", size2, ") — ", strD, ":\n")), true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object D(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C3535d50 c3535d50;
        String strI;
        int i;
        String strC;
        String strC2;
        Object objL;
        ND2 nd2;
        String str;
        R40 r40;
        if (interfaceC4174fU instanceof C3535d50) {
            c3535d50 = (C3535d50) interfaceC4174fU;
            int i2 = c3535d50.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3535d50.X = i2 - Integer.MIN_VALUE;
            } else {
                c3535d50 = new C3535d50(this, interfaceC4174fU);
            }
        } else {
            c3535d50 = new C3535d50(this, interfaceC4174fU);
        }
        Object obj = c3535d50.V;
        XU xu = XU.O;
        int i3 = c3535d50.X;
        if (i3 == 0) {
            strI = AbstractC7896tN0.i(obj, jSONObject, "to");
            String strJ = AbstractC0094Ax.j("about", jSONObject);
            if (strJ.length() == 0) {
                return AbstractC0094Ax.r("success", "message", "Email kis baare me likhni hai — wo bata do.", false);
            }
            R40 r40A = ((T40) this.b).a();
            String strOptString = jSONObject.optString("tone");
            String strOptString2 = jSONObject.optString("length");
            String strA = r40A.a();
            String strOptString3 = jSONObject.optString("language");
            c3535d50.R = this;
            c3535d50.S = strI;
            c3535d50.T = strJ;
            c3535d50.U = r40A;
            c3535d50.X = 1;
            LS1 ls1 = (LS1) this.c;
            ls1.getClass();
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strM = LS1.m(strOptString);
            if (strM == null) {
                objL = null;
            } else {
                C5911ly1 c5911ly1 = new C5911ly1("tone", strM);
                String lowerCase = AbstractC5868ln2.s0(strOptString2).toString().toLowerCase(Locale.ROOT);
                if (lowerCase.equals("long")) {
                    i = 0;
                    strC = C3302cC2.c("draftLengthLong", new C5911ly1[0]);
                } else {
                    i = 0;
                    strC = lowerCase.equals("medium") ? C3302cC2.c("draftLengthMedium", new C5911ly1[0]) : C3302cC2.c("draftLengthShort", new C5911ly1[0]);
                }
                if (strC == null) {
                    objL = null;
                } else {
                    C5911ly1 c5911ly2 = new C5911ly1("length", strC);
                    if (AbstractC8011tn2.o(strA) && (strA = C3302cC2.c("draftSenderUnknown", new C5911ly1[i])) == null) {
                        objL = null;
                    } else {
                        C5911ly1 c5911ly3 = new C5911ly1("sender", strA);
                        String strJ2 = LS1.j(strOptString3);
                        if (strJ2 == null) {
                            objL = null;
                        } else {
                            C5911ly1 c5911ly4 = new C5911ly1("language", strJ2);
                            String str2 = r40A.f;
                            String strC3 = AbstractC8011tn2.o(str2) ? C3302cC2.c("draftSignOff", new C5911ly1[0]) : C3302cC2.c("draftSignature", new C5911ly1("signature", str2));
                            if (strC3 == null || (strC2 = C3302cC2.c("draftEmailSystem", c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1("signOff", strC3))) == null) {
                                objL = null;
                            } else {
                                objL = ls1.l("email", AbstractC6136mn2.g(strC2), "Recipient: " + ((Object) (AbstractC8011tn2.o(strI) ? "unknown" : strI)) + "\nWhat the email must say: " + strJ, c3535d50);
                            }
                        }
                    }
                }
            }
            if (objL == xu) {
                return xu;
            }
            nd2 = this;
            str = strJ;
            r40 = r40A;
            obj = objL;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r40 = c3535d50.U;
            str = c3535d50.T;
            strI = c3535d50.S;
            nd2 = c3535d50.R;
            Gg3.i(obj);
        }
        C5764lQ c5764lQ = (C5764lQ) obj;
        if (c5764lQ == null) {
            return AbstractC0094Ax.r("success", "message", "Helper model se draft nahi aaya (rate-limit ya koi key nahi). Koi baat nahi — tum khud email likh do aur `send_email` me subject + body bhej do.", false);
        }
        String strP0 = c5764lQ.a;
        if (AbstractC8011tn2.o(strP0)) {
            strP0 = AbstractC5868ln2.p0(60, str);
        }
        nd2.getClass();
        String strC4 = C(c5764lQ.b, r40);
        DateTimeFormatter dateTimeFormatter = C8515vg1.a;
        List listA = C8515vg1.a(strI);
        if (!listA.isEmpty()) {
            K42.o(K42.a, AbstractC4882i63.d(listA, Q50.O), NK.g(strP0, "\n", strC4), true, 4);
        }
        if (strI.length() == 0) {
            strI = "(address abhi nahi hai)";
        }
        return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("DRAFT_READY (bheji NAHI hai) — ", strI, " ke liye:\nSubject: ", strP0, "\n\n"), strC4, "\n\nUser ko subject aur matlab chhote me batao (poora mail shabd-ba-shabd mat padho). 'haan/bhej do' ke baad `send_email` call karo isi subject aur body ke saath, confirmed=true. Badlav chahiye to `write_email` dobara."), true).put("_reason", "staged");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return this.d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v29 */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        String str2;
        int i;
        String str3;
        String str4;
        String string;
        C4105fC2 c4105fC2;
        C4105fC2 c4105fC3;
        ?? arrayList;
        ZC zc;
        String strG;
        String str5 = ":";
        Object obj = this.b;
        List listL0 = Q50.O;
        String str6 = "";
        Object obj2 = this.e;
        switch (this.a) {
            case 0:
                int iHashCode = str.hashCode();
                if (iHashCode != -524858040) {
                    if (iHashCode != -520230642) {
                        if (iHashCode == 1127595861 && str.equals("get_touch_guard_status")) {
                            FD2 fd2R = FD2.c.r((Context) obj2);
                            SharedPreferences sharedPreferences = fd2R.b;
                            if (!sharedPreferences.getBoolean("master", false)) {
                                return AbstractC0094Ax.r("success", "message", "Touch Guard matlab: tum phone rakh ke jao, aur koi usko haath lagaye to main uski front camera se photo loon, tumhe awaaz de kar bataun, usko warning doon aur siren bajaun. Abhi ye Settings me on nahi hai: Settings / Advanced / Touch Guard me \"Touch Guard chalu karo\" switch on karo, phir \"touch guard on karo\" bolna kaafi hai. God Mode Touch Guard ka sabse sakht level hai, mujhe \"sab control\" dene wali koi cheez nahi: isme phone ka password jaanne wala bhi guard band nahi kar sakta, sirf tumhari awaaz se band hota hai.", true);
                            }
                            if (!fd2R.c()) {
                                return AbstractC0094Ax.r("success", "message", "Touch guard abhi OFF hai — phone pe koi nazar nahi hai. Shuru karna ho to bolo \"touch guard on karo\".".concat(fd2R.a() ? " God Mode ki setting on hai, to agla arm God Mode me hoga." : fd2R.b() ? " God Mode ki setting on hai par tumhari awaaz save nahi hai, isliye agla arm normal hoga." : ""), true);
                            }
                            long jC = AbstractC9316yf3.c((System.currentTimeMillis() - sharedPreferences.getLong("armed_at", 0L)) / 60000, 0L);
                            boolean zA = fd2R.a();
                            String strConcat = (zA ? "GOD MODE on hai. " : "").concat(n(fd2R));
                            String strG2 = zA ? " Har touch pe turant photo, warning aur 7 second siren." : fd2R.i() ? " Stealth mode on hai — siren nahi bajega." : AbstractC1329Mu.g(" Siren ", fd2R.h(), " second ka hai.");
                            StringBuilder sbL = AbstractC0094Ax.l("Touch guard ON hai, ", jC, " minute se. ", strConcat);
                            sbL.append(strG2);
                            return AbstractC0094Ax.r("success", "message", sbL.toString(), true);
                        }
                    } else if (str.equals("touch_guard_report")) {
                        return w(AbstractC0094Ax.j("period", jSONObject).toLowerCase(Locale.ROOT), interfaceC4174fU);
                    }
                } else if (str.equals("set_touch_guard")) {
                    return z(jSONObject.optBoolean("on", true), jSONObject.has("god_mode") ? Boolean.valueOf(jSONObject.optBoolean("god_mode")) : null, interfaceC4174fU);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1:
                if (!AbstractC2894ag3.b(str, "find_tool")) {
                    if (!AbstractC2894ag3.b(str, "run_tool")) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                    }
                    List list = C6783pC2.n;
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7956tb3.w(jSONObject), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "needs_input");
                    return jSONObjectR;
                }
                String strOptString = jSONObject.optString("query");
                String strOptString2 = jSONObject.optString("user_words");
                if (AbstractC8011tn2.o(strOptString) && AbstractC8011tn2.o(strOptString2)) {
                    return AbstractC0094Ax.r("success", "message", "query khaali hai — English me batao kya karna hai.", false);
                }
                List listI = AbstractC6820pM.i(strOptString, strOptString2);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listI) {
                    if (!AbstractC8011tn2.o((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj;
                C4373gC2 c4373gC2B = C5443kC2.b((C5443kC2) interfaceC0035Ai0.a(), strQ);
                C5443kC2 c5443kC2 = (C5443kC2) interfaceC0035Ai0.a();
                c5443kC2.getClass();
                YJ1 yj1C = AbstractC4774hi.c(strQ);
                if (!((Set) yj1C.P).isEmpty()) {
                    List listF = c5443kC2.f(strQ, 8, true);
                    List listF2 = c5443kC2.f(strQ, 8, false);
                    if (listF2.isEmpty()) {
                        str2 = "";
                        i = 0;
                    } else {
                        Iterator it = listF2.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            C4641hC2 c4641hC2 = (C4641hC2) it.next();
                            Set set = AbstractC4774hi.a;
                            String str7 = str6;
                            if (AbstractC4774hi.d(c4641hC2.a.a, yj1C) == 4 && (i2 = i2 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                            it = it2;
                            str6 = str7;
                        }
                        str2 = str6;
                        i = i2;
                    }
                    String strQ2 = AbstractC6552oM.Q((Set) yj1C.P, ",", null, null, null, 62);
                    String strQ3 = AbstractC6552oM.Q((Set) yj1C.Q, ",", null, null, null, 62);
                    if (strQ3.length() == 0) {
                        strQ3 = "-";
                    }
                    C4641hC2 c4641hC3 = (C4641hC2) AbstractC6552oM.K(listF);
                    if (c4641hC3 == null || (c4105fC3 = c4641hC3.a) == null || (str3 = c4105fC3.a) == null) {
                        str3 = "-";
                    }
                    C4641hC2 c4641hC4 = (C4641hC2) AbstractC6552oM.K(listF2);
                    if (c4641hC4 == null || (c4105fC2 = c4641hC4.a) == null || (str4 = c4105fC2.a) == null) {
                        str4 = "-";
                    }
                    String str8 = c5443kC2.b ? "on" : "shadow";
                    StringBuilder sb = new StringBuilder("app=");
                    sb.append(strQ2);
                    sb.append(" boost=");
                    sb.append((Object) strQ3);
                    sb.append(" top=");
                    AbstractC0707Gu0.p(sb, str3, " was=", str4, " dropped=");
                    sb.append(i);
                    sb.append(" rule=");
                    sb.append(str8);
                    string = sb.toString();
                } else {
                    str5 = ":";
                    str2 = "";
                    string = null;
                }
                if (string != null) {
                    File file = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TOOLS find_tool ", string, " q=", AbstractC5868ln2.p0(60, strQ));
                }
                AtomicInteger atomicInteger = AbstractC5733lI0.a;
                List list2 = c4373gC2B.a;
                int size = list2.size();
                AbstractC5733lI0.f.incrementAndGet();
                AbstractC5733lI0.c("find_tool", "hits=" + size + " q=" + AbstractC5868ln2.p0(60, strQ));
                boolean z = c4373gC2B.b;
                if (z && (!list2.isEmpty())) {
                    AbstractC5733lI0.c("find_tool_fuzzy", "q=".concat(AbstractC5868ln2.p0(60, strQ)));
                }
                boolean zIsEmpty = list2.isEmpty();
                String str9 = "run_tool(tool=\"run_agent_task\", args_json='{\"task\": \"<user ka poora kaam>\"}')";
                String str10 = "run_agent_task(task=\"<user ka poora kaam>\")";
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) obj2;
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) this.c;
                if (zIsEmpty) {
                    C5443kC2 c5443kC3 = (C5443kC2) interfaceC0035Ai0.a();
                    Map map = C5443kC2.d;
                    c5443kC3.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj4 : c5443kC3.a) {
                        Set set2 = AbstractC5711lC2.a;
                        String strA = AbstractC5711lC2.a(((C4105fC2) obj4).a);
                        Object arrayList3 = linkedHashMap.get(strA);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            linkedHashMap.put(strA, arrayList3);
                        }
                        ((List) arrayList3).add(obj4);
                    }
                    TreeMap treeMap = new TreeMap(linkedHashMap);
                    ArrayList arrayList4 = new ArrayList(treeMap.size());
                    for (Iterator it3 = treeMap.entrySet().iterator(); it3.hasNext(); it3 = it3) {
                        Map.Entry entry = (Map.Entry) it3.next();
                        String str11 = (String) entry.getKey();
                        List list3 = (List) entry.getValue();
                        arrayList4.add(AbstractC1258Mc0.i(str11, list3.size(), " (", "): ", AbstractC6552oM.Q(AbstractC6552oM.l0(list3, 3), ", ", null, null, C2288Vz2.Z, 30)));
                    }
                    String strQ4 = AbstractC6552oM.Q(arrayList4, "\n", null, null, null, 62);
                    boolean zContains = ((Set) interfaceC0035Ai2.a()).contains("run_agent_task");
                    boolean zBooleanValue = ((Boolean) interfaceC0035Ai1.a()).booleanValue();
                    if (zBooleanValue) {
                        str9 = "KHUD karo, isi baat-cheet me, screen ke tools se ek ke baad ek (open_app, read_screen_elements -> tap_element, ya screen dekh ke tap_coordinates, type_text, wait) - background agent sirf tab jab user khud bole";
                    } else if (zContains) {
                        str9 = "run_agent_task(task=\"<user ka poora kaam>\")";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str9, zBooleanValue ? str2 : " - ye screen pe khud kar deta hai (user ne ye kaam maanga hai, isliye ye allowed hai)", "; (2) jaankari chahiye (train status, rate, score) to search_web; (3) upar ki koi family saaf fit ho to usi ke shabd se find_tool ek baar aur; (4) kaam sach me phone ke bahar ka hai (bank se paise, police complaint) to sach bolo aur jo kar sakti ho wo batao. User ko 'tool' shabd ya \"mere paas iske liye tool nahi hai\" KABHI mat bolo.", AbstractC0094Ax.n("'", strQ, "' se koi tool match nahi hua - sirf shabd alag hain, kaam ho sakta hai. Maya ke tool families:\n", strQ4, "\n\nAb: (1) kaam phone pe hota hai (koi setting, kisi app me dabana/likhna, install, upload) to ABHI ")), false);
                }
                Set set3 = (Set) interfaceC0035Ai2.a();
                C5443kC2 c5443kC4 = (C5443kC2) interfaceC0035Ai0.a();
                c5443kC4.getClass();
                YJ1 yj1C2 = c5443kC4.b ? AbstractC4774hi.c(strQ) : C5443kC2.e;
                Map map2 = C5443kC2.d;
                C7131qW2 c7131qW2P = UF0.p(C5443kC2.g(UF0.u(strQ), yj1C2, false), UF0.k(strQ));
                if (((Set) c7131qW2P.P).isEmpty() && ((Set) c7131qW2P.Q).isEmpty()) {
                    arrayList = listL0;
                } else {
                    ArrayList arrayListC = c5443kC4.c(c5443kC4.a.size(), yj1C2, false, new C5175jC2(c5443kC4, c7131qW2P, 0));
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj5 : arrayListC) {
                        if (((C4641hC2) obj5).c) {
                            arrayList5.add(obj5);
                        }
                    }
                    List<C4641hC2> listL1 = AbstractC6552oM.l0(arrayList5, 6);
                    arrayList = new ArrayList(AbstractC7088qM.r(listL1, 10));
                    for (C4641hC2 c4641hC5 : listL1) {
                        arrayList.add(new C5911ly1(c4641hC5.a, Integer.valueOf(c4641hC5.b)));
                    }
                }
                C4105fC2 c4105fC4 = (C4105fC2) AbstractC6552oM.I(list2);
                C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.K(arrayList);
                if (z || !set3.contains(c4105fC4.a) || c5911ly1 == null || !AbstractC2894ag3.b(((C4105fC2) c5911ly1.O).a, c4105fC4.a)) {
                    zc = new ZC(list2, false);
                } else {
                    List listD = AbstractC6552oM.D(arrayList, 1);
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj6 : listD) {
                        if (((Number) ((C5911ly1) obj6).P).intValue() * 100 >= ((Number) c5911ly1.P).intValue() * 75) {
                            arrayList6.add(obj6);
                        }
                    }
                    List listL2 = AbstractC6552oM.l0(arrayList6, 2);
                    ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(listL2, 10));
                    Iterator it4 = listL2.iterator();
                    while (it4.hasNext()) {
                        arrayList7.add((C4105fC2) ((C5911ly1) it4.next()).O);
                    }
                    zc = new ZC(AbstractC6552oM.c0(arrayList7, Collections.singletonList(c4105fC4)), true);
                }
                C2288Vz2 c2288Vz2 = C2288Vz2.c0;
                List list4 = zc.b;
                ArrayList arrayList8 = new ArrayList(AbstractC7088qM.r(list4, 10));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(((C4105fC2) it5.next()).a);
                }
                ArrayList arrayList9 = new ArrayList();
                for (Object obj7 : arrayList8) {
                    if (!set3.contains((String) obj7)) {
                        arrayList9.add(obj7);
                    }
                }
                c2288Vz2.k(arrayList9);
                boolean zContains2 = set3.contains("run_agent_task");
                boolean zBooleanValue2 = ((Boolean) interfaceC0035Ai1.a()).booleanValue();
                I i3 = new I(this, 14);
                C4105fC2 c4105fC5 = (C4105fC2) AbstractC6552oM.I(list4);
                String str12 = c4105fC5.a;
                boolean z2 = !z && set3.contains(str12);
                if (zBooleanValue2) {
                    str10 = "KHUD karo, isi baat-cheet me, screen ke tools se ek ke baad ek (open_app, read_screen_elements -> tap_element, ya screen dekh ke tap_coordinates, type_text, wait) - background agent sirf tab jab user khud bole";
                } else if (!zContains2) {
                    str10 = "run_tool(tool=\"run_agent_task\", args_json='{\"task\": \"<user ka poora kaam>\"}')";
                }
                String strJ = z ? AbstractC1258Mc0.j("Pakka match nahi, ye MILTE-JULTE hain. Jo user ke kaam se mile use ABHI run_tool se chala do (PEHLE SE HAI wale seedha). Koi fit na ho: phone pe hone wala kaam -> ", str10, zBooleanValue2 ? str2 : " (user ne ye kaam maanga hai, isliye ye allowed hai)", "; jaankari -> search_web. User ko 'tool nahi hai' KABHI mat bolo:") : z2 ? AbstractC7055qD2.k(str12, " tumhare paas PEHLE SE hai: run_tool ya find_tool ki zaroorat nahi. ABHI SEEDHA ", str12, " call karo (parameters neeche hain) aur user ka kaam kar do. Pehle 'kar sakti hu' mat bolo, aur 'nahi kar sakti' ya 'iska tool nahi hai' KABHI nahi:") : NK.h(AbstractC0094Ax.n("Mil gaya. Sabse sahi ", str12, " hai: user ka kaam ABHI kar do - ", AbstractC6079mb1.e("run_tool(tool=\"", str12, "\", args_json=...) se chalao (seedha naam se nahi)"), ". Pehle 'kar sakti hu' mat bolo, aur 'iska tool nahi, par X khol sakti hu' KABHI nahi. Neeche wale bhi run_tool se, PEHLE SE HAI wale seedha. Koi bhi fit na ho to "), str10, str5);
                if (zc.a) {
                    List listD2 = AbstractC6552oM.D(list4, 1);
                    strG = listD2.isEmpty() ? strJ + "\n" + i3.k(c4105fC5) : strJ + "\n" + i3.k(c4105fC5) + "\nAgar ye user ka kaam nahi karta, tab inme se (PEHLE SE HAI wale seedha, baaki run_tool se):\n" + AbstractC6552oM.Q(listD2, "\n", null, null, new C2768aD(i3, set3, 0), 30);
                } else {
                    strG = NK.g(strJ, "\n", AbstractC6552oM.Q(zc.b, "\n", null, null, new C2768aD(i3, set3, 1), 30));
                }
                return AbstractC0094Ax.r("success", "message", strG, true);
            case 2:
                switch (str.hashCode()) {
                    case 228096501:
                        if (str.equals("email_status")) {
                            R40 r40A = ((T40) obj).a();
                            boolean zB = r40A.b();
                            String str13 = r40A.a;
                            if (zB) {
                                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC0094Ax.n("Haan — main khud email bhej sakti hoon, ", str13, " se (", r40A.c(), ":"), r40A.d(), ")."), true);
                            }
                            Q40 q40D = AbstractC4346g63.d(str13);
                            String str14 = q40D != null ? q40D.c : null;
                            str6 = str14 != null ? str14 : "";
                            if (AbstractC8011tn2.o(str6)) {
                                str6 = "Gmail me 2-Step Verification on karke App password banao.";
                            }
                            return AbstractC0094Ax.r("success", "message", "Abhi main khud email nahi bhej sakti — Settings → Email me address aur app password add karna hoga. " + ((Object) str6) + " Tab tak main mail app khol ke poora likha hua de dungi, send tum dabaoge.", true);
                        }
                        break;
                    case 295633483:
                        if (str.equals("find_email_address")) {
                            String strJ2 = AbstractC0094Ax.j("name", jSONObject);
                            if (strJ2.length() == 0) {
                                return AbstractC0094Ax.r("success", "message", "Kiska email address dhoondhna hai?", false);
                            }
                            Context context = (Context) obj2;
                            if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") != 0) {
                                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Contacts ki permission band hai (Maya app ki Settings → Advanced → Permissions → 'Contacts' → Allow karo), phir naam se email address dhoondh lungi.", false);
                                if (AbstractC8011tn2.o("needs_permission")) {
                                    return jSONObjectR2;
                                }
                                jSONObjectR2.put("_reason", "needs_permission");
                                return jSONObjectR2;
                            }
                            String string2 = AbstractC5868ln2.s0(strJ2).toString();
                            if (string2.length() != 0 && AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0) {
                                ArrayList arrayList10 = new ArrayList();
                                try {
                                    Cursor cursorQuery = context.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, new String[]{"data4", "data1", "data2"}, null, null, null);
                                    if (cursorQuery != null) {
                                        while (cursorQuery.moveToNext()) {
                                            try {
                                                String string3 = cursorQuery.getString(0);
                                                String string4 = string3 != null ? AbstractC5868ln2.s0(string3).toString() : null;
                                                if (string4 == null) {
                                                    string4 = "";
                                                }
                                                String string5 = cursorQuery.getString(1);
                                                String string6 = string5 != null ? AbstractC5868ln2.s0(string5).toString() : null;
                                                if (string6 == null) {
                                                    string6 = "";
                                                }
                                                if (string6.length() != 0) {
                                                    DateTimeFormatter dateTimeFormatter = C8515vg1.a;
                                                    if (C8515vg1.d(string6)) {
                                                        int i4 = cursorQuery.getInt(2);
                                                        arrayList10.add(new C7915tS(string4, string6, i4 != 1 ? i4 != 2 ? "" : "work" : "home"));
                                                    }
                                                }
                                                break;
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    AbstractC8254uh3.a(cursorQuery, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        AbstractC8254uh3.a(cursorQuery, null);
                                    }
                                    String string7 = AbstractC5868ln2.s0(string2).toString();
                                    ArrayList arrayListB = AbstractC6116mi3.b(string7, arrayList10);
                                    boolean zIsEmpty2 = arrayListB.isEmpty();
                                    List list5 = arrayListB;
                                    if (zIsEmpty2) {
                                        String strC = AbstractC8535vk2.c(string7);
                                        ArrayList arrayListB2 = strC != null ? AbstractC6116mi3.b(strC, arrayList10) : null;
                                        if (arrayListB2 != null) {
                                            listL0 = arrayListB2;
                                        }
                                        list5 = listL0;
                                    }
                                    List listK0 = AbstractC6552oM.k0(list5, new C8751wa(25));
                                    ArrayList arrayList11 = new ArrayList(AbstractC7088qM.r(listK0, 10));
                                    Iterator it6 = listK0.iterator();
                                    while (it6.hasNext()) {
                                        arrayList11.add((C7647sS) ((C5911ly1) it6.next()).O);
                                    }
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList12 = new ArrayList();
                                    for (Object obj8 : arrayList11) {
                                        if (hashSet.add(((C7647sS) obj8).b.toLowerCase(Locale.ROOT))) {
                                            arrayList12.add(obj8);
                                        }
                                    }
                                    listL0 = AbstractC6552oM.l0(arrayList12, 5);
                                } catch (Exception e) {
                                    e.getMessage();
                                }
                            }
                            List list6 = listL0;
                            if (list6.isEmpty()) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Contacts me '", strJ2, "' ka koi email address nahi mila. User se address poochh lo."), false);
                            }
                            if (list6.size() == 1) {
                                return AbstractC0094Ax.r("success", "message", NK.g(((C7647sS) list6.get(0)).a, ": ", ((C7647sS) list6.get(0)).b), true);
                            }
                            int size2 = list6.size();
                            String strQ5 = AbstractC6552oM.Q(list6, "\n", null, null, C5120j10.Y, 30);
                            StringBuilder sbL2 = AbstractC1329Mu.l("'", size2, strJ2, "' ke ", " address mile — user se poochho kaunsa:\n");
                            sbL2.append(strQ5);
                            return AbstractC0094Ax.r("success", "message", sbL2.toString(), true);
                        }
                        break;
                    case 814528549:
                        if (str.equals("send_email")) {
                            return y(jSONObject, interfaceC4174fU);
                        }
                        break;
                    case 1741775676:
                        if (str.equals("write_email")) {
                            return D(jSONObject, interfaceC4174fU);
                        }
                        break;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 3:
                return AbstractC2894ag3.b(str, "look_at_file") ? AbstractC5030if3.h(AbstractC5651l00.b, new C6555oM2(this, jSONObject, null), interfaceC4174fU) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            case 4:
                switch (str.hashCode()) {
                    case -1883904731:
                        if (str.equals("add_holding")) {
                            return h(jSONObject.optString("symbol"), jSONObject.optDouble("quantity", Double.NaN), jSONObject.optDouble("buy_price", Double.NaN), interfaceC4174fU);
                        }
                        break;
                    case -675784525:
                        if (str.equals("remove_from_watchlist")) {
                            return v(jSONObject.optString("symbol"), interfaceC4174fU);
                        }
                        break;
                    case -675259767:
                        if (str.equals("set_price_alert")) {
                            return A(jSONObject.optString("symbol"), jSONObject.optDouble("price", Double.NaN), jSONObject.optString("direction"), jSONObject.optString("note"), interfaceC4174fU);
                        }
                        break;
                    case -243884025:
                        if (str.equals("add_to_watchlist")) {
                            return i(jSONObject.optString("symbol"), jSONObject.optString("note"), interfaceC4174fU);
                        }
                        break;
                    case 234900548:
                        if (str.equals("get_watchlist")) {
                            return B(interfaceC4174fU);
                        }
                        break;
                    case 1111606350:
                        if (str.equals("list_price_alerts")) {
                            VV0 vv0 = (VV0) obj2;
                            ArrayList arrayListD = vv0.d();
                            vv0.e();
                            Iterable iterable = (Iterable) vv0.g.getValue();
                            ArrayList arrayList13 = new ArrayList();
                            for (Object obj9 : iterable) {
                                if (!((ZK1) obj9).b()) {
                                    arrayList13.add(obj9);
                                }
                            }
                            ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList13, arrayListD);
                            if (arrayListC0.isEmpty()) {
                                return AbstractC0094Ax.r("success", "message", "Koi price alert set nahi hai.", true);
                            }
                            ArrayList<ZK1> arrayList14 = new ArrayList();
                            for (Object obj10 : arrayListC0) {
                                if (((ZK1) obj10).b()) {
                                    arrayList14.add(obj10);
                                }
                            }
                            ArrayList arrayList15 = new ArrayList();
                            for (Object obj11 : arrayListC0) {
                                if (!((ZK1) obj11).b()) {
                                    arrayList15.add(obj11);
                                }
                            }
                            StringBuilder sb2 = new StringBuilder();
                            if (!arrayList14.isEmpty()) {
                                sb2.append("Armed alerts:\n");
                                for (ZK1 zk1 : arrayList14) {
                                    sb2.append("- ");
                                    sb2.append(zk1.a());
                                    sb2.append('\n');
                                }
                            }
                            if (!arrayList15.isEmpty()) {
                                sb2.append("Pehle fire ho chuke:\n");
                                for (ZK1 zk2 : AbstractC6552oM.l0(arrayList15, 5)) {
                                    sb2.append("- ");
                                    sb2.append(zk2.a());
                                    sb2.append('\n');
                                }
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC6494o8.l(sb2), true);
                        }
                        break;
                    case 1197893793:
                        if (str.equals("cancel_price_alert")) {
                            return j(jSONObject.optString("symbol"), interfaceC4174fU);
                        }
                        break;
                    case 1636621215:
                        if (str.equals("get_portfolio")) {
                            return t(interfaceC4174fU);
                        }
                        break;
                    case 1790890504:
                        if (str.equals("remove_holding")) {
                            return u(jSONObject.optString("symbol"), interfaceC4174fU);
                        }
                        break;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC5030if3.h(AbstractC5651l00.b, new IX2(this, str, jSONObject, null), interfaceC4174fU);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return AbstractC6820pM.i(C7854tC2.a("set_touch_guard"), C7854tC2.a("get_touch_guard_status"), C7854tC2.a("touch_guard_report"));
            case 1:
                return AbstractC6820pM.i(C7854tC2.a("find_tool"), C7854tC2.a("run_tool"));
            case 2:
                return AbstractC6820pM.i(C7854tC2.a("write_email"), C7854tC2.a("send_email"), C7854tC2.a("find_email_address"), C7854tC2.a("email_status"));
            case 3:
                return Collections.singletonList(C7854tC2.a("look_at_file"));
            case 4:
                return AbstractC6820pM.i(C7854tC2.a("add_to_watchlist"), C7854tC2.a("remove_from_watchlist"), C7854tC2.a("get_watchlist"), C7854tC2.a("set_price_alert"), C7854tC2.a("list_price_alerts"), C7854tC2.a("cancel_price_alert"), C7854tC2.a("add_holding"), C7854tC2.a("remove_holding"), C7854tC2.a("get_portfolio"));
            default:
                return AbstractC6820pM.i(C7854tC2.a("youtube_channel_stats"), C7854tC2.a("youtube_recent_videos"), C7854tC2.a("youtube_video_stats"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public Object h(String str, double d, double d2, InterfaceC4174fU interfaceC4174fU) {
        C7378rR2 c7378rR2;
        ND2 nd2;
        double d3;
        double d4;
        String str2;
        ND2 nd3;
        C0029Ag2 c0029Ag2;
        String str3;
        C2354Wq0 c2354Wq0B;
        double d5;
        double d6;
        Double d7;
        StringBuilder sbB;
        double dDoubleValue;
        String str4;
        String str5;
        String str6 = str;
        double d8 = d;
        double d9 = d2;
        if (interfaceC4174fU instanceof C7378rR2) {
            c7378rR2 = (C7378rR2) interfaceC4174fU;
            int i = c7378rR2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7378rR2.X = i - Integer.MIN_VALUE;
            } else {
                c7378rR2 = new C7378rR2(this, interfaceC4174fU);
            }
        } else {
            c7378rR2 = new C7378rR2(this, interfaceC4174fU);
        }
        Object objH = c7378rR2.V;
        XU xu = XU.O;
        int i2 = c7378rR2.X;
        if (i2 != 0) {
            if (i2 == 1) {
                double d10 = c7378rR2.U;
                double d11 = c7378rR2.T;
                String str7 = c7378rR2.S;
                nd2 = c7378rR2.R;
                Gg3.i(objH);
                str6 = str7;
                d8 = d11;
                d9 = d10;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                double d12 = c7378rR2.U;
                double d13 = c7378rR2.T;
                str2 = c7378rR2.S;
                nd3 = c7378rR2.R;
                Gg3.i(objH);
                d4 = d12;
                d3 = d13;
            }
            c0029Ag2 = (C0029Ag2) objH;
            VV0 vv0 = (VV0) nd3.e;
            if (c0029Ag2 != null || (str5 = c0029Ag2.b) == null) {
                str3 = str2;
            } else {
                str3 = str5;
            }
            c2354Wq0B = vv0.b(str2, str3, d3, d4);
            if (c2354Wq0B == null) {
                return AbstractC0094Ax.r("success", "message", "Holding save nahi hui — quantity aur price check karo.", false);
            }
            d5 = c2354Wq0B.c;
            double d14 = c2354Wq0B.d;
            d6 = d5 * d14;
            if (c0029Ag2 != null) {
                d7 = new Double(c0029Ag2.d * d5);
            } else {
                d7 = null;
            }
            sbB = AbstractC2868ab2.b("Note kar liya: ", str2, " — ");
            sbB.append(AbstractC6369nf3.e(d5));
            sbB.append(" @ avg ");
            sbB.append(AbstractC6369nf3.e(d14));
            sbB.append('.');
            if (d7 != null) {
                dDoubleValue = d7.doubleValue() - d6;
                sbB.append(" Abhi value ");
                sbB.append(AbstractC6369nf3.e(d7.doubleValue()));
                sbB.append(", P&L ");
                if (dDoubleValue >= 0.0d) {
                    str4 = "+";
                } else {
                    str4 = "";
                }
                sbB.append(str4);
                sbB.append(AbstractC6369nf3.e(dDoubleValue));
                sbB.append('.');
            }
            sbB.append(" (Ye sirf record hai — kuch kharida nahi gaya.)");
            return AbstractC0094Ax.r("success", "message", sbB.toString(), true);
        }
        Gg3.i(objH);
        if (AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Kis stock ki holding add karni hai?", false);
        }
        if (Double.isNaN(d) || d8 <= 0.0d) {
            return AbstractC0094Ax.r("success", "message", "Kitne share hain, wo batao.", false);
        }
        if (Double.isNaN(d2) || d9 <= 0.0d) {
            return AbstractC0094Ax.r("success", "message", "Kis price pe liye the, wo batao.", false);
        }
        c7378rR2.R = this;
        c7378rR2.S = str6;
        c7378rR2.T = d8;
        c7378rR2.U = d9;
        c7378rR2.X = 1;
        objH = ((C3644dV0) this.c).h(str6, c7378rR2);
        if (objH == xu) {
            return xu;
        }
        nd2 = this;
        String str8 = (String) objH;
        if (str8 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str6, "' ka symbol nahi mila."), false);
        }
        C3644dV0 c3644dV0 = (C3644dV0) nd2.c;
        c7378rR2.R = nd2;
        c7378rR2.S = str8;
        c7378rR2.T = d8;
        c7378rR2.U = d9;
        c7378rR2.X = 2;
        Object objG = c3644dV0.g(str8, c7378rR2);
        if (objG == xu) {
            return xu;
        }
        d3 = d8;
        d4 = d9;
        str2 = str8;
        nd3 = nd2;
        objH = objG;
        c0029Ag2 = (C0029Ag2) objH;
        VV0 vv1 = (VV0) nd3.e;
        if (c0029Ag2 != null) {
            str3 = str2;
        } else {
            str3 = str2;
        }
        c2354Wq0B = vv1.b(str2, str3, d3, d4);
        if (c2354Wq0B == null) {
            return AbstractC0094Ax.r("success", "message", "Holding save nahi hui — quantity aur price check karo.", false);
        }
        d5 = c2354Wq0B.c;
        double d15 = c2354Wq0B.d;
        d6 = d5 * d15;
        if (c0029Ag2 != null) {
            d7 = new Double(c0029Ag2.d * d5);
        } else {
            d7 = null;
        }
        sbB = AbstractC2868ab2.b("Note kar liya: ", str2, " — ");
        sbB.append(AbstractC6369nf3.e(d5));
        sbB.append(" @ avg ");
        sbB.append(AbstractC6369nf3.e(d15));
        sbB.append('.');
        if (d7 != null) {
            dDoubleValue = d7.doubleValue() - d6;
            sbB.append(" Abhi value ");
            sbB.append(AbstractC6369nf3.e(d7.doubleValue()));
            sbB.append(", P&L ");
            if (dDoubleValue >= 0.0d) {
                str4 = "+";
            } else {
                str4 = "";
            }
            sbB.append(str4);
            sbB.append(AbstractC6369nf3.e(dDoubleValue));
            sbB.append('.');
        }
        sbB.append(" (Ye sirf record hai — kuch kharida nahi gaya.)");
        return AbstractC0094Ax.r("success", "message", sbB.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C7646sR2 c7646sR2;
        ND2 nd2;
        ND2 nd3;
        String str3;
        C0029Ag2 c0029Ag2;
        String str4;
        String str5;
        String strE;
        double d;
        String str6;
        if (interfaceC4174fU instanceof C7646sR2) {
            c7646sR2 = (C7646sR2) interfaceC4174fU;
            int i = c7646sR2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7646sR2.W = i - Integer.MIN_VALUE;
            } else {
                c7646sR2 = new C7646sR2(this, interfaceC4174fU);
            }
        } else {
            c7646sR2 = new C7646sR2(this, interfaceC4174fU);
        }
        Object objH = c7646sR2.U;
        XU xu = XU.O;
        int i2 = c7646sR2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = c7646sR2.T;
                str = c7646sR2.S;
                nd2 = c7646sR2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = c7646sR2.T;
                str2 = c7646sR2.S;
                nd3 = c7646sR2.R;
                Gg3.i(objH);
            }
            c0029Ag2 = (C0029Ag2) objH;
            if (((VV0) nd3.e).f(str3)) {
                return AbstractC0094Ax.r("success", "message", str3.concat(" pehle se watchlist me hai."), true);
            }
            if (c0029Ag2 != null || (str4 = c0029Ag2.b) == null) {
                str4 = str3;
            }
            if (!((VV0) nd3.e).c(str3, str4, AbstractC5868ln2.s0(str2).toString())) {
                return AbstractC0094Ax.r("success", "message", "Watchlist full hai (max 40) — pehle kuch hatao.", false);
            }
            if (c0029Ag2 != null || (str5 = c0029Ag2.b) == null) {
                str5 = str3;
            }
            if (c0029Ag2 != null) {
                d = c0029Ag2.d;
                if (!Double.isNaN(d) || Double.isInfinite(d)) {
                    str6 = "?";
                } else {
                    str6 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                }
                strE = AbstractC6079mb1.e(" Abhi ", str6, " pe hai.");
                if (strE == null) {
                    strE = "";
                }
            } else {
                strE = "";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(str3, " (", str5, ") watchlist me add ho gaya.", strE), true);
        }
        Gg3.i(objH);
        if (AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Kis stock ko watchlist me daalna hai?", false);
        }
        c7646sR2.R = this;
        c7646sR2.S = str;
        c7646sR2.T = str2;
        c7646sR2.W = 1;
        objH = ((C3644dV0) this.c).h(str, c7646sR2);
        if (objH == xu) {
            return xu;
        }
        nd2 = this;
        String str7 = (String) objH;
        if (str7 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ka symbol nahi mila — naam thoda alag try karo."), false);
        }
        C3644dV0 c3644dV0 = (C3644dV0) nd2.c;
        c7646sR2.R = nd2;
        c7646sR2.S = str2;
        c7646sR2.T = str7;
        c7646sR2.W = 2;
        Object objG = c3644dV0.g(str7, c7646sR2);
        if (objG == xu) {
            return xu;
        }
        nd3 = nd2;
        objH = objG;
        str3 = str7;
        c0029Ag2 = (C0029Ag2) objH;
        if (((VV0) nd3.e).f(str3)) {
            return AbstractC0094Ax.r("success", "message", str3.concat(" pehle se watchlist me hai."), true);
        }
        if (c0029Ag2 != null) {
            str4 = str3;
        } else {
            str4 = str3;
        }
        if (!((VV0) nd3.e).c(str3, str4, AbstractC5868ln2.s0(str2).toString())) {
            return AbstractC0094Ax.r("success", "message", "Watchlist full hai (max 40) — pehle kuch hatao.", false);
        }
        if (c0029Ag2 != null) {
            str5 = str3;
        } else {
            str5 = str3;
        }
        if (c0029Ag2 != null) {
            d = c0029Ag2.d;
            if (Double.isNaN(d)) {
                str6 = "?";
            } else {
                str6 = "?";
            }
            strE = AbstractC6079mb1.e(" Abhi ", str6, " pe hai.");
            if (strE == null) {
                strE = "";
            }
        } else {
            strE = "";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(str3, " (", str5, ") watchlist me add ho gaya.", strE), true);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object j(String str, InterfaceC4174fU interfaceC4174fU) {
        C7914tR2 c7914tR2;
        int iJ;
        ND2 nd2;
        String str2;
        int i;
        if (interfaceC4174fU instanceof C7914tR2) {
            c7914tR2 = (C7914tR2) interfaceC4174fU;
            int i2 = c7914tR2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7914tR2.W = i2 - Integer.MIN_VALUE;
            } else {
                c7914tR2 = new C7914tR2(this, interfaceC4174fU);
            }
        } else {
            c7914tR2 = new C7914tR2(this, interfaceC4174fU);
        }
        Object obj = c7914tR2.U;
        XU xu = XU.O;
        int i3 = c7914tR2.W;
        if (i3 == 0) {
            Gg3.i(obj);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis symbol ke alert hatane hain?", false);
            }
            iJ = ((VV0) this.e).j(AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT));
            if (iJ == 0) {
                c7914tR2.R = this;
                c7914tR2.S = str;
                c7914tR2.T = iJ;
                c7914tR2.W = 1;
                Object objH = ((C3644dV0) this.c).h(str, c7914tR2);
                if (objH == xu) {
                    return xu;
                }
                str2 = str;
                i = iJ;
                obj = objH;
                nd2 = this;
            } else {
                nd2 = this;
            }
            ((InterfaceC0035Ai0) nd2.b).a();
            return iJ > 0 ? AbstractC0094Ax.r("success", "message", AbstractC0094Ax.e(iJ, " alert hata diye."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe koi alert nahi tha."), false);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = c7914tR2.T;
        str2 = c7914tR2.S;
        nd2 = c7914tR2.R;
        Gg3.i(obj);
        String str3 = (String) obj;
        iJ = str3 != null ? ((VV0) nd2.e).j(str3) : i;
        str = str2;
        ((InterfaceC0035Ai0) nd2.b).a();
        if (iJ > 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object k(FD2 fd2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        GD2 gd2;
        Object nu1;
        Object nu2;
        C7322rD2 c7322rD2;
        boolean z3;
        String str;
        C7854tC2 c7854tC2;
        boolean z4;
        String str2;
        String str3;
        int i;
        C6787pD2 c6787pD2;
        if (interfaceC4174fU instanceof GD2) {
            gd2 = (GD2) interfaceC4174fU;
            int i2 = gd2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gd2.X = i2 - Integer.MIN_VALUE;
            } else {
                gd2 = new GD2(this, interfaceC4174fU);
            }
        } else {
            gd2 = new GD2(this, interfaceC4174fU);
        }
        Object obj = gd2.V;
        XU xu = XU.O;
        int i3 = gd2.X;
        if (i3 == 0) {
            Gg3.i(obj);
            if (!fd2.c()) {
                C6787pD2 c6787pD3 = (C6787pD2) ((InterfaceC0035Ai0) this.c).a();
                if (c6787pD3 != null) {
                    c6787pD3.j();
                }
                if (z && z2) {
                    fd2.g(false);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", "Touch guard abhi chal hi nahi raha tha. God Mode ki setting band kar di (tumhari awaaz pehchan ke).");
                    return jSONObject;
                }
                if (!z) {
                    return AbstractC0094Ax.r("success", "message", "Touch guard already off hai. Dobara on karna ho to bolo \"touch guard on karo\".", true);
                }
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Touch guard abhi chal hi nahi raha. God Mode ki setting on hai aur wo bolne se band nahi hoti - Settings / Advanced / Touch Guard me God Mode ka switch off karo.", false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            C8930xD2 c8930xD2 = C8930xD2.a;
            boolean zL = AbstractC4510gi3.l((Context) this.e);
            boolean zN = AbstractC4510gi3.n((Context) this.e);
            boolean z5 = fd2.b.getBoolean("voice_check", true);
            boolean zJ = FD2.j();
            try {
                C9238yN2 c9238yN2 = C9238yN2.a;
                nu1 = Boolean.valueOf(AbstractC2894ag3.b(C9238yN2.t, "boss") && C9238yN2.l().d);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            boolean zBooleanValue = ((Boolean) nu1).booleanValue();
            try {
                C9238yN2 c9238yN3 = C9238yN2.a;
                nu2 = Boolean.valueOf(C9238yN2.l().d);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj3 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj3;
            }
            boolean zBooleanValue2 = ((Boolean) nu2).booleanValue();
            boolean z6 = fd2.b.getBoolean("open_disarm", false);
            if (fd2.a()) {
                if (!zJ) {
                    c7322rD2 = new C7322rD2(8, "God mode on hai par meri awaaz-pehchan ab available nahi hai. Settings me jaake Touch Guard ka god mode band karo — wahin se hi khulega.", false, false);
                } else if (zBooleanValue) {
                    c7322rD2 = new C7322rD2(2, "Awaaz pehchan li — god mode wala touch guard band kar diya.", true, false);
                } else {
                    c7322rD2 = zBooleanValue2 ? new C7322rD2(8, "God mode on hai. Ye boss ki awaaz nahi hai, aur god mode me password se bhi kuch nahi hota. Phone waapas rakh do.", false, true) : new C7322rD2(8, "God mode on hai — sirf boss ki awaaz se hi band hoga. Awaaz saaf nahi aayi, thoda paas aakar dobara bolo.", false, false);
                }
            } else if (!zL && zN) {
                c7322rD2 = new C7322rD2(1, "Touch guard band kar diya. Phone khula hai, to main samajh gayi ki tum hi ho.", true, false);
            } else if (!z5 || !zJ) {
                c7322rD2 = z6 ? new C7322rD2(4, "Touch guard band kar diya.", true, false) : new C7322rD2(7, "Phone lock hai aur meri awaaz-pehchan setup nahi hai, isliye sirf bol dene se main band nahi kar sakti. Phone unlock karke bolo — ek second ka kaam hai.", false, false);
            } else if (zBooleanValue) {
                c7322rD2 = new C7322rD2(2, "Awaaz pehchan li — touch guard band kar diya.", true, false);
            } else {
                c7322rD2 = zBooleanValue2 ? new C7322rD2(5, "Ye boss ki awaaz nahi hai. Touch guard band nahi hoga. Phone waapas rakh do.", false, true) : new C7322rD2(6, "Awaaz saaf sunayi nahi di. Thoda paas aakar dobara bolo — ya phone unlock karke bol do, main turant band kar dungi.", false, false);
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TOUCHGUARD disarm ".concat(AbstractC7055qD2.s(c7322rD2.b)));
            if (!c7322rD2.a) {
                if (c7322rD2.d && (c6787pD2 = (C6787pD2) ((InterfaceC0035Ai0) this.c).a()) != null) {
                    c6787pD2.d(EnumC8662wD2.WRONG_VOICE);
                }
                String str4 = c7322rD2.c;
                String str5 = c7322rD2.d ? "blocked_by_policy" : "needs_input";
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", str4, false);
                if (!AbstractC8011tn2.o(str5)) {
                    jSONObjectR2.put("_reason", str5);
                }
                return jSONObjectR2;
            }
            fd2.f(false);
            C6787pD2 c6787pD4 = (C6787pD2) ((InterfaceC0035Ai0) this.c).a();
            if (c6787pD4 != null) {
                c6787pD4.j();
            }
            ((InterfaceC0035Ai0) this.b).a();
            Db3.e((Context) this.e);
            if (z && z2) {
                z3 = false;
                fd2.g(false);
                str = " God Mode ki setting bhi band kar di (tumhari awaaz pehchan ke).";
            } else {
                z3 = false;
                str = z ? " God Mode ki setting agli baar ke liye on hi rahegi; use hatana ho to Settings / Advanced / Touch Guard me God Mode ka switch off karo." : "";
            }
            c7854tC2 = C7854tC2.a;
            String str6 = c7322rD2.c;
            gd2.R = str;
            gd2.S = c7854tC2;
            gd2.T = str6;
            z4 = true;
            gd2.U = 1;
            gd2.X = 1;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new LD2(fd2, null), gd2);
            if (objH == xu) {
                return xu;
            }
            str2 = str6;
            obj = objH;
            str3 = str;
            i = 1;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = gd2.U;
            str2 = gd2.T;
            C7854tC2 c7854tC3 = gd2.S;
            str3 = gd2.R;
            Gg3.i(obj);
            z4 = true;
            c7854tC2 = c7854tC3;
            z3 = false;
        }
        return C7854tC2.c(c7854tC2, i != 0 ? z4 : z3, str2 + " " + obj + str3);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x016e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0174  */
    /* JADX WARN: Code duplicated, block: B:115:0x017d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0192  */
    /* JADX WARN: Code duplicated, block: B:119:0x0199  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d9 A[Catch: all -> 0x01dd, TRY_LEAVE, TryCatch #1 {, blocks: (B:129:0x01d5, B:131:0x01d9), top: B:157:0x01d5 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0206  */
    /* JADX WARN: Code duplicated, block: B:143:0x0209  */
    /* JADX WARN: Code duplicated, block: B:146:0x021c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:147:0x021d A[PHI: r0
  0x021d: PHI (r0v56 java.lang.Object) = (r0v28 java.lang.Object), (r0v1 java.lang.Object) binds: [B:145:0x021a, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:150:0x0220  */
    /* JADX WARN: Code duplicated, block: B:153:0x023f  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:84:0x012b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0131  */
    /* JADX WARN: Code duplicated, block: B:90:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x013b  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0141  */
    /* JADX WARN: Code duplicated, block: B:95:0x0144  */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    /* JADX WARN: Code duplicated, block: B:97:0x014a  */
    public Object l(FD2 fd2, Boolean bool, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        HD2 hd2;
        C7590sD2 c7590sD2;
        FD2 fd3;
        Boolean bool2;
        ND2 nd2;
        Boolean bool3;
        long jCurrentTimeMillis;
        String strC;
        boolean z;
        long j;
        boolean z2;
        int i;
        long j2;
        String str;
        JSONObject jSONObjectR;
        boolean z3;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        Object nu1;
        if (interfaceC4174fU instanceof HD2) {
            hd2 = (HD2) interfaceC4174fU;
            int i2 = hd2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hd2.X = i2 - Integer.MIN_VALUE;
            } else {
                hd2 = new HD2(this, interfaceC4174fU);
            }
        } else {
            hd2 = new HD2(this, interfaceC4174fU);
        }
        Object objZ = hd2.V;
        XU xu = XU.O;
        int i3 = hd2.X;
        if (i3 != 0) {
            if (i3 == 1) {
                c7590sD2 = hd2.U;
                bool3 = hd2.T;
                fd3 = hd2.S;
                nd2 = hd2.R;
                Gg3.i(objZ);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objZ);
            }
            return objZ;
        }
        Gg3.i(objZ);
        c7590sD2 = f;
        if (c7590sD2 != null) {
            long j3 = c7590sD2.a;
            hd2.R = this;
            hd2.S = fd2;
            hd2.T = bool;
            hd2.U = c7590sD2;
            hd2.X = 1;
            if (Rg3.y(j3, hd2, "set_touch_guard") == xu) {
                return xu;
            }
            fd3 = fd2;
            bool3 = bool;
            nd2 = this;
        } else {
            fd3 = fd2;
            bool2 = bool;
            nd2 = this;
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        if (c7590sD2 == null) {
            strC = null;
        } else {
            List list = AbstractC7741sn0.a;
            UH0 uh0 = UH0.a;
            strC = AbstractC7741sn0.c(UH0.c, UH0.f, UH0.c(90000L, jCurrentTimeMillis), UH0.f(90000L, jCurrentTimeMillis));
        }
        if (strC == null && C1200Ln1.f(strC, null).a == 3) {
            try {
                C6405no c6405no = C1799Rh1.a0;
                nu1 = Boolean.valueOf(c6405no != null && c6405no.a());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        j = C4133fJ2.b.get();
        if (c7590sD2 != null || C0675Gm0.W <= c7590sD2.b || C0675Gm0.V == null) {
            z2 = false;
        } else {
            C4133fJ2 c4133fJ2 = C4133fJ2.a;
            if (C4133fJ2.b(C0675Gm0.X)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        C8930xD2 c8930xD2 = C8930xD2.a;
        if (AbstractC2894ag3.b(bool2, Boolean.FALSE)) {
            i = 7;
        } else if (c7590sD2 != null) {
            j2 = c7590sD2.b;
            if (jCurrentTimeMillis - j2 <= 120000 || jCurrentTimeMillis < j2) {
                i = 1;
            } else if (j <= c7590sD2.a || !z2) {
                i = 3;
            } else if (strC == null || AbstractC8011tn2.o(strC)) {
                i = 5;
            } else if (z) {
                i = 6;
            } else if (AbstractC6535oH2.a(strC)) {
                i = 4;
            } else if (BX2.a(strC)) {
                i = 2;
            } else {
                i = 5;
            }
        } else {
            i = 1;
        }
        File file = AbstractC3806e6.a;
        switch (i) {
            case 1:
                str = "ask";
                break;
            case 2:
                str = "confirmed";
                break;
            case 3:
                str = "not_answered";
                break;
            case 4:
                str = "said_no";
                break;
            case 5:
                str = "not_a_yes";
                break;
            case 6:
                str = "noise";
                break;
            case 7:
                str = "god_off";
                break;
            default:
                throw null;
        }
        AbstractC3806e6.c("TOUCHGUARD first_arm ".concat(str));
        if (i != 3 && i != 5 && i != 6 && i != 1 && i != 2) {
            f = null;
        }
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                f = new C7590sD2(j, jCurrentTimeMillis, bool2);
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Touch Guard abhi on NAHI hua: ye is phone pe pehli baar chalu hoga (Settings me abhi band hai). User se ek hi sawaal poochho, EXACTLY: \"Touch Guard pehli baar on karun? Koi phone chhuega to photo aur siren.\" Unke 'haan' ke baad set_touch_guard on=true dobara chalao; jawab main khud padh lungi. Settings jaane ko mat kehna.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            case 1:
                z3 = false;
                synchronized (g) {
                    if (f == c7590sD2) {
                        f = null;
                        z3 = true;
                    }
                }
                if (!z3) {
                    return AbstractC0094Ax.r("success", "message", "Ye jawab le liya gaya hai, Touch Guard ka kaam ho chuka. Dobara kuch mat karo.", true);
                }
                AbstractC6494o8.p(fd3.b, "master", true);
                ((InterfaceC0035Ai0) nd2.b).a();
                AbstractC3806e6.c("TOUCHGUARD master on by=voice");
                if (bool2 == null) {
                    if (c7590sD2 != null) {
                        bool2 = c7590sD2.c;
                    } else {
                        bool2 = null;
                    }
                }
                hd2.R = null;
                hd2.S = null;
                hd2.T = null;
                hd2.U = null;
                hd2.X = 2;
                objZ = nd2.z(true, bool2, hd2);
                if (objZ == xu) {
                    return xu;
                }
                return objZ;
            case 2:
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kuch nahi badla: user ne abhi sawaal ka jawab nahi diya. Pehle poochho: \"Touch Guard pehli baar on karun? Koi phone chhuega to photo aur siren.\" aur jawab aane do, phir set_touch_guard on=true dobara chalao.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            case 3:
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Theek hai, Touch Guard on nahi kiya - kuch nahi badla. Dobara poochhna mat.", true);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "nothing_to_do");
                return jSONObjectR3;
            case 4:
            case 5:
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Touch Guard on NAHI kiya: jawab saaf 'haan' nahi mila. Ek baar poochho: \"Touch Guard on karun? Haan ya nahi?\" Unke 'haan' ke baad hi set_touch_guard on=true dobara chalao.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            case 6:
                nd2.getClass();
                return o();
            default:
                throw new C6288nN();
        }
        bool2 = bool3;
        jCurrentTimeMillis = System.currentTimeMillis();
        if (c7590sD2 == null) {
            strC = null;
        } else {
            List list2 = AbstractC7741sn0.a;
            UH0 uh1 = UH0.a;
            strC = AbstractC7741sn0.c(UH0.c, UH0.f, UH0.c(90000L, jCurrentTimeMillis), UH0.f(90000L, jCurrentTimeMillis));
        }
        if (strC == null) {
            z = false;
        } else {
            z = false;
        }
        j = C4133fJ2.b.get();
        if (c7590sD2 != null) {
            z2 = false;
        } else {
            z2 = false;
        }
        C8930xD2 c8930xD3 = C8930xD2.a;
        if (AbstractC2894ag3.b(bool2, Boolean.FALSE)) {
            i = 7;
        } else if (c7590sD2 != null) {
            j2 = c7590sD2.b;
            if (jCurrentTimeMillis - j2 <= 120000) {
                i = 1;
            } else {
                i = 1;
            }
        } else {
            i = 1;
        }
        File file2 = AbstractC3806e6.a;
        switch (i) {
            case 1:
                str = "ask";
                break;
            case 2:
                str = "confirmed";
                break;
            case 3:
                str = "not_answered";
                break;
            case 4:
                str = "said_no";
                break;
            case 5:
                str = "not_a_yes";
                break;
            case 6:
                str = "noise";
                break;
            case 7:
                str = "god_off";
                break;
            default:
                throw null;
        }
        AbstractC3806e6.c("TOUCHGUARD first_arm ".concat(str));
        if (i != 3) {
            f = null;
        }
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                f = new C7590sD2(j, jCurrentTimeMillis, bool2);
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Touch Guard abhi on NAHI hua: ye is phone pe pehli baar chalu hoga (Settings me abhi band hai). User se ek hi sawaal poochho, EXACTLY: \"Touch Guard pehli baar on karun? Koi phone chhuega to photo aur siren.\" Unke 'haan' ke baad set_touch_guard on=true dobara chalao; jawab main khud padh lungi. Settings jaane ko mat kehna.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            case 1:
                z3 = false;
                synchronized (g) {
                    if (f == c7590sD2) {
                        f = null;
                        z3 = true;
                    }
                    if (!z3) {
                        return AbstractC0094Ax.r("success", "message", "Ye jawab le liya gaya hai, Touch Guard ka kaam ho chuka. Dobara kuch mat karo.", true);
                    }
                    AbstractC6494o8.p(fd3.b, "master", true);
                    ((InterfaceC0035Ai0) nd2.b).a();
                    AbstractC3806e6.c("TOUCHGUARD master on by=voice");
                    if (bool2 == null) {
                        if (c7590sD2 != null) {
                            bool2 = c7590sD2.c;
                        } else {
                            bool2 = null;
                        }
                    }
                    hd2.R = null;
                    hd2.S = null;
                    hd2.T = null;
                    hd2.U = null;
                    hd2.X = 2;
                    objZ = nd2.z(true, bool2, hd2);
                    if (objZ == xu) {
                        return xu;
                    }
                    return objZ;
                }
            case 2:
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kuch nahi badla: user ne abhi sawaal ka jawab nahi diya. Pehle poochho: \"Touch Guard pehli baar on karun? Koi phone chhuega to photo aur siren.\" aur jawab aane do, phir set_touch_guard on=true dobara chalao.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            case 3:
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Theek hai, Touch Guard on nahi kiya - kuch nahi badla. Dobara poochhna mat.", true);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "nothing_to_do");
                return jSONObjectR3;
            case 4:
            case 5:
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Touch Guard on NAHI kiya: jawab saaf 'haan' nahi mila. Ek baar poochho: \"Touch Guard on karun? Haan ya nahi?\" Unke 'haan' ke baad hi set_touch_guard on=true dobara chalao.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            case 6:
                nd2.getClass();
                return o();
            default:
                throw new C6288nN();
        }
    }

    public JSONObject m(String str, String str2) {
        StringBuilder sbN = AbstractC0094Ax.n("https://www.googleapis.com/youtube/v3/", str, "?", str2, "&key=");
        sbN.append((String) this.e);
        String string = sbN.toString();
        KT1 kt1 = new KT1();
        kt1.f(string);
        kt1.b();
        GU1 gu1F = ((C4273fq1) this.c).b(kt1.a()).f();
        try {
            C6026mO1 c6026mO1 = gu1F.U;
            String strY = c6026mO1 != null ? c6026mO1.y() : null;
            if (strY == null) {
                strY = "";
            }
            JSONObject jSONObject = AbstractC8011tn2.o(strY) ^ true ? new JSONObject(strY) : new JSONObject();
            if (gu1F.c()) {
                AbstractC8254uh3.a(gu1F, null);
                return jSONObject;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            String str3 = strOptString != null ? strOptString : "";
            int i = gu1F.R;
            if (i == 403) {
                throw new HX2("YouTube API key kaam nahi kar rahi — YouTube Data API v3 enable hai ya key sahi hai check karo. (" + str3 + ")");
            }
            throw new HX2("YouTube API error " + i + ". " + str3);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(gu1F, th);
                throw th2;
            }
        }
    }

    public JSONObject p(String str) {
        return (AbstractC8011tn2.o(str) && AbstractC8011tn2.o((String) this.b)) ? AbstractC0094Ax.r("success", "message", "Kaunsa channel? Settings > Advanced me apna channel save kar do, ya naam batao.", false) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' jaisa koi channel nahi mila."), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(InterfaceC4174fU interfaceC4174fU) {
        ID2 id2;
        Object nu1;
        if (interfaceC4174fU instanceof ID2) {
            id2 = (ID2) interfaceC4174fU;
            int i = id2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                id2.T = i - Integer.MIN_VALUE;
            } else {
                id2 = new ID2(this, interfaceC4174fU);
            }
        } else {
            id2 = new ID2(this, interfaceC4174fU);
        }
        Object objValueOf = id2.R;
        Object obj = XU.O;
        int i2 = id2.T;
        boolean z = false;
        if (i2 == 0) {
            Gg3.i(objValueOf);
            id2.getClass();
            id2.T = 1;
            objValueOf = Boolean.valueOf(id2.P.N(EO0.P) != null);
            if (objValueOf == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objValueOf);
        }
        if (((Boolean) objValueOf).booleanValue()) {
            try {
                C9238yN2 c9238yN2 = C9238yN2.a;
                nu1 = Boolean.valueOf(C9238yN2.X());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (((Boolean) nu1).booleanValue()) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public Object s(C6956pr2 c6956pr2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6823pM2 c6823pM2;
        Bitmap bitmapJ;
        Bitmap bitmap;
        Throwable th;
        ND2 nd2;
        C6956pr2 c6956pr3;
        byte[] bArr;
        Object nu1;
        JSONObject jSONObject;
        if (interfaceC4174fU instanceof C6823pM2) {
            c6823pM2 = (C6823pM2) interfaceC4174fU;
            int i = c6823pM2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6823pM2.X = i - Integer.MIN_VALUE;
            } else {
                c6823pM2 = new C6823pM2(this, interfaceC4174fU);
            }
        } else {
            c6823pM2 = new C6823pM2(this, interfaceC4174fU);
        }
        Object obj = c6823pM2.V;
        XU xu = XU.O;
        int i2 = c6823pM2.X;
        if (i2 == 0) {
            Gg3.i(obj);
            Uri uriFromFile = (Uri) c6956pr2.Q;
            if (uriFromFile == null) {
                File file = (File) c6956pr2.R;
                uriFromFile = file != null ? Uri.fromFile(file) : null;
            }
            String str = (String) c6956pr2.P;
            if (uriFromFile == null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' khul nahi paayi."), false);
            }
            bitmapJ = C1799Rh1.j((Context) this.e, uriFromFile, 1280);
            if (bitmapJ == null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ek photo hai par khul nahi paayi — format support nahi, ya file adhuri hai."), false);
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapJ.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    C6734p21 c6734p21 = (C6734p21) this.b;
                    c6823pM2.R = this;
                    c6823pM2.S = c6956pr2;
                    c6823pM2.T = bitmapJ;
                    c6823pM2.U = byteArray;
                    c6823pM2.X = 1;
                    Object objA = c6734p21.a(bitmapJ, c6823pM2);
                    if (objA == xu) {
                        return xu;
                    }
                    bitmap = bitmapJ;
                    obj = objA;
                    nd2 = this;
                    c6956pr3 = c6956pr2;
                    bArr = byteArray;
                } catch (Throwable th2) {
                    bitmap = bitmapJ;
                    th = th2;
                    nd2 = this;
                    c6956pr3 = c6956pr2;
                    bArr = byteArray;
                    nu1 = new NU1(th);
                }
            } catch (Throwable th3) {
                th = th3;
                bitmapJ.recycle();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = c6823pM2.U;
            bitmap = c6823pM2.T;
            c6956pr3 = c6823pM2.S;
            nd2 = c6823pM2.R;
            try {
                Gg3.i(obj);
            } catch (Throwable th4) {
                th = th4;
                try {
                    nu1 = new NU1(th);
                } catch (Throwable th5) {
                    th = th5;
                    bitmapJ = bitmap;
                    bitmapJ.recycle();
                    throw th;
                }
            }
        }
        nu1 = (String) obj;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        boolean zC = ((C6734p21) nd2.b).c(String.format("[FILE] Ye '%s' hai — look_at_file se kholi gayi photo, abhi tumhe dikh rahi hai. Ise dekh kar user ke sawaal ka jawab do.", Arrays.copyOf(new Object[]{(String) c6956pr3.P}, 1)), bArr);
        String str3 = bitmap.getWidth() + "x" + bitmap.getHeight();
        String strConcat = str2 != null ? " ".concat(str2) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        String str4 = (String) c6956pr3.P;
        if (zC) {
            jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", "Photo '" + str4 + "' (" + str3 + ") khol di — wo is result ke saath tumhe DIKH rahi hai. Use dekh kar user ko batao." + strConcat);
        } else if (str2 != null) {
            jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", "Photo '" + str4 + "' (" + str3 + ") mil gayi, par tumhara abhi ka model tasveer DEKH nahi sakta — isliye sirf chehre pehchane gaye hain." + strConcat + " Photo me aur kya hai, ye andaza mat lagao; user ko seedha batao ki dekhne ke liye image wala model chahiye.");
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", "Photo '" + str4 + "' (" + str3 + ") mil gayi, par tumhara abhi ka model tasveer DEKH nahi sakta. Usme kya hai ye andaza mat lagao; user ko seedha batao ki dekhne ke liye image wala model chahiye (Settings → Voice engine).");
        }
        bitmap.recycle();
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object t(InterfaceC4174fU interfaceC4174fU) {
        C8182uR2 c8182uR2;
        List<C2354Wq0> list;
        List list2;
        String string;
        ArrayList arrayList;
        if (interfaceC4174fU instanceof C8182uR2) {
            c8182uR2 = (C8182uR2) interfaceC4174fU;
            int i = c8182uR2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8182uR2.U = i - Integer.MIN_VALUE;
            } else {
                c8182uR2 = new C8182uR2(this, interfaceC4174fU);
            }
        } else {
            c8182uR2 = new C8182uR2(this, interfaceC4174fU);
        }
        Object obj = c8182uR2.S;
        XU xu = XU.O;
        int i2 = c8182uR2.U;
        String str = "message";
        String str2 = "success";
        if (i2 == 0) {
            Gg3.i(obj);
            VV0 vv0 = (VV0) this.e;
            vv0.e();
            List list3 = (List) vv0.e.getValue();
            if (list3.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", "Koi holding record nahi hai. Bolo — 'Reliance 10 share 1400 pe liye the', main note kar lungi.", true);
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2354Wq0) it.next()).a);
            }
            c8182uR2.R = list3;
            c8182uR2.U = 1;
            Object objB = ((C3644dV0) this.c).b(arrayList2, c8182uR2);
            if (objB == xu) {
                return xu;
            }
            list = list3;
            obj = objB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = c8182uR2.R;
            Gg3.i(obj);
        }
        Map map = (Map) obj;
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C2354Wq0 c2354Wq0 : list) {
            String str3 = c2354Wq0.a;
            C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(str3);
            arrayList3.add(new MJ1(str3, c2354Wq0.c, c2354Wq0.d, c0029Ag2 != null ? new Double(c0029Ag2.d) : null));
        }
        NJ1 nj1H = Cc3.h(arrayList3);
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C2354Wq0 c2354Wq1 = (C2354Wq0) it2.next();
            double d = c2354Wq1.c;
            double d2 = c2354Wq1.d;
            double d3 = d * d2;
            String str4 = c2354Wq1.a;
            Map map2 = map;
            C0029Ag2 c0029Ag3 = (C0029Ag2) map.get(str4);
            Iterator it3 = it2;
            String str5 = str;
            String str6 = str2;
            double d4 = c2354Wq1.c;
            if (c0029Ag3 == null) {
                String str7 = "?";
                String str8 = (Double.isNaN(d4) || Double.isInfinite(d4)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d4)}, 1));
                if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                    str7 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
                }
                StringBuilder sbC = AbstractC2868ab2.c(str4, ": ", str8, " @ ", str7);
                sbC.append(" — live price nahi mila, isliye total me nahi joda");
                string = sbC.toString();
                list2 = list;
                arrayList = arrayList4;
            } else {
                double d5 = c0029Ag3.d;
                ArrayList arrayList5 = arrayList4;
                list2 = list;
                double d6 = d4 * d5;
                double d7 = d6 - d3;
                Double dC = AbstractC6369nf3.c(d3, d6);
                StringBuilder sbI = AbstractC6079mb1.i(str4, ": ");
                sbI.append(AbstractC6369nf3.e(d4));
                sbI.append(" @ avg ");
                sbI.append(AbstractC6369nf3.e(d2));
                sbI.append(" → LTP ");
                sbI.append(AbstractC6369nf3.e(d5));
                sbI.append(", P&L ");
                sbI.append(d7 >= 0.0d ? "+" : "");
                sbI.append(AbstractC6369nf3.e(d7));
                if (dC != null) {
                    double dDoubleValue = dC.doubleValue();
                    String str9 = dDoubleValue >= 0.0d ? "+" : "";
                    sbI.append(" (" + str9 + AbstractC6369nf3.e(dDoubleValue) + "%)");
                }
                string = sbI.toString();
                arrayList = arrayList5;
            }
            arrayList.add(string);
            arrayList4 = arrayList;
            it2 = it3;
            str = str5;
            str2 = str6;
            list = list2;
            map = map2;
        }
        String str10 = str;
        String str11 = str2;
        double d8 = nj1H.b;
        double d9 = nj1H.a;
        double d10 = d8 - d9;
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC1329Mu.e(list.size(), nj1H.d.size(), "Portfolio (", " positions, ", " ka live price aaya):\n"));
        sb.append(AbstractC6552oM.Q(arrayList4, "\n", null, null, null, 62));
        sb.append("\nJinke price aaye unka: invested ");
        sb.append(AbstractC6369nf3.e(d9));
        sb.append(", ab value ");
        sb.append(AbstractC6369nf3.e(d8));
        sb.append(", P&L ");
        sb.append(d10 >= 0.0d ? "+" : "");
        sb.append(AbstractC6369nf3.e(d10));
        Double d11 = nj1H.c;
        if (d11 != null) {
            double dDoubleValue2 = d11.doubleValue();
            String str12 = dDoubleValue2 >= 0.0d ? "+" : "";
            sb.append(" (" + str12 + AbstractC6369nf3.e(dDoubleValue2) + "%)");
        }
        List list4 = nj1H.e;
        if (!list4.isEmpty()) {
            sb.append(AbstractC0094Ax.h("\n", list4.size(), " positions ka price nahi mila (", AbstractC6552oM.Q(AbstractC6552oM.l0(list4, 6), ", ", null, null, null, 62), ") - "));
            sb.append("unka invested ");
            sb.append(AbstractC6369nf3.e(nj1H.f));
            sb.append(" hai, par value aur P&L me unhe joda hi nahi - wo 'flat' nahi hain, unka bhav pata nahi chala.");
        }
        sb.append("\n(Sirf information — investment advice nahi; market me risk hota hai.)");
        return AbstractC0094Ax.r(str11, str10, sb.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(String str, InterfaceC4174fU interfaceC4174fU) {
        C8450vR2 c8450vR2;
        ND2 nd2;
        if (interfaceC4174fU instanceof C8450vR2) {
            c8450vR2 = (C8450vR2) interfaceC4174fU;
            int i = c8450vR2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8450vR2.V = i - Integer.MIN_VALUE;
            } else {
                c8450vR2 = new C8450vR2(this, interfaceC4174fU);
            }
        } else {
            c8450vR2 = new C8450vR2(this, interfaceC4174fU);
        }
        Object objH = c8450vR2.T;
        XU xu = XU.O;
        int i2 = c8450vR2.V;
        if (i2 == 0) {
            Gg3.i(objH);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis holding ko hatana hai?", false);
            }
            String string = AbstractC5868ln2.s0(str).toString();
            Locale locale = Locale.ROOT;
            if (((VV0) this.e).k(string.toUpperCase(locale))) {
                return AbstractC0094Ax.r("success", "message", AbstractC5868ln2.s0(str).toString().toUpperCase(locale).concat(" ki holding hata di."), true);
            }
            c8450vR2.R = this;
            c8450vR2.S = str;
            c8450vR2.V = 1;
            objH = ((C3644dV0) this.c).h(str, c8450vR2);
            if (objH == xu) {
                return xu;
            }
            nd2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c8450vR2.S;
            nd2 = c8450vR2.R;
            Gg3.i(objH);
        }
        String str2 = (String) objH;
        return (str2 == null || !((VV0) nd2.e).k(str2)) ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ki koi holding record nahi thi."), false) : AbstractC0094Ax.r("success", "message", str2.concat(" ki holding hata di."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(String str, InterfaceC4174fU interfaceC4174fU) {
        C8718wR2 c8718wR2;
        ND2 nd2;
        if (interfaceC4174fU instanceof C8718wR2) {
            c8718wR2 = (C8718wR2) interfaceC4174fU;
            int i = c8718wR2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8718wR2.V = i - Integer.MIN_VALUE;
            } else {
                c8718wR2 = new C8718wR2(this, interfaceC4174fU);
            }
        } else {
            c8718wR2 = new C8718wR2(this, interfaceC4174fU);
        }
        Object objH = c8718wR2.T;
        XU xu = XU.O;
        int i2 = c8718wR2.V;
        if (i2 == 0) {
            Gg3.i(objH);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis symbol ko hatana hai?", false);
            }
            String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
            if (((VV0) this.e).l(upperCase)) {
                return AbstractC0094Ax.r("success", "message", upperCase.concat(" watchlist se hata diya."), true);
            }
            c8718wR2.R = this;
            c8718wR2.S = str;
            c8718wR2.V = 1;
            objH = ((C3644dV0) this.c).h(str, c8718wR2);
            if (objH == xu) {
                return xu;
            }
            nd2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c8718wR2.S;
            nd2 = c8718wR2.R;
            Gg3.i(objH);
        }
        String str2 = (String) objH;
        return (str2 == null || !((VV0) nd2.e).l(str2)) ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' watchlist me nahi mila."), false) : AbstractC0094Ax.r("success", "message", str2.concat(" watchlist se hata diya."), true);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object w(String str, InterfaceC4174fU interfaceC4174fU) {
        JD2 jd2;
        Long l;
        int i;
        C7854tC2 c7854tC2;
        String str2;
        int i2;
        C7854tC2 c7854tC3;
        if (interfaceC4174fU instanceof JD2) {
            jd2 = (JD2) interfaceC4174fU;
            int i3 = jd2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jd2.V = i3 - Integer.MIN_VALUE;
            } else {
                jd2 = new JD2(this, interfaceC4174fU);
            }
        } else {
            jd2 = new JD2(this, interfaceC4174fU);
        }
        JD2 jd3 = jd2;
        Object objH = jd3.T;
        XU xu = XU.O;
        int i4 = jd3.V;
        if (i4 != 0) {
            if (i4 == 1) {
                i = jd3.S;
                c7854tC2 = jd3.R;
                Gg3.i(objH);
                return C7854tC2.c(c7854tC2, i != 0, (String) objH);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = jd3.S;
            c7854tC3 = jd3.R;
            Gg3.i(objH);
            return C7854tC2.c(c7854tC3, i2 != 0, (String) objH);
        }
        Gg3.i(objH);
        FD2 fd2R = FD2.c.r((Context) this.e);
        C8930xD2 c8930xD2 = C8930xD2.a;
        String string = AbstractC5868ln2.s0(str).toString();
        Locale locale = Locale.ROOT;
        switch (string.toLowerCase(locale)) {
            case "all":
                l = Long.MAX_VALUE;
                break;
            case "week":
                l = 604800000L;
                break;
            case "month":
                l = 2592000000L;
                break;
            case "today":
                l = 86400000L;
                break;
            default:
                l = null;
                break;
        }
        C7854tC2 c7854tC4 = C7854tC2.a;
        if (l == null) {
            jd3.R = c7854tC4;
            jd3.S = 1;
            jd3.V = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new LD2(fd2R, null), jd3);
            if (objH == xu) {
                return xu;
            }
            i = 1;
            c7854tC2 = c7854tC4;
            return C7854tC2.c(c7854tC2, i != 0, (String) objH);
        }
        long jLongValue = l.longValue();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(locale);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3645428) {
            if (iHashCode != 104080000) {
                if (iHashCode == 110534465 && lowerCase.equals("today")) {
                    str2 = "Aaj";
                } else {
                    str2 = "Ab tak";
                }
            } else if (lowerCase.equals("month")) {
                str2 = "Pichhle 30 din me";
            } else {
                str2 = "Ab tak";
            }
        } else if (lowerCase.equals("week")) {
            str2 = "Pichhle 7 din me";
        } else {
            str2 = "Ab tak";
        }
        String str3 = str2;
        jd3.R = c7854tC4;
        jd3.S = 1;
        jd3.V = 2;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new MD2(jLongValue, fd2R, this, str3, null), jd3);
        if (objH == xu) {
            return xu;
        }
        i2 = 1;
        c7854tC3 = c7854tC4;
        return C7854tC2.c(c7854tC3, i2 != 0, (String) objH);
    }

    public String x(String str) {
        Object obj;
        String str2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString2;
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.o(string)) {
            return null;
        }
        if (AbstractC8011tn2.u(string, "UC", false) && string.length() == 24) {
            return string;
        }
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("youtube\\.com/channel/(UC[\\w-]+)").matcher(string), 0, string);
        if (c6869pY0A != null) {
            return (String) ((C6333nY0) c6869pY0A.a()).get(1);
        }
        C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(Pattern.compile("youtube\\.com/@([\\w.-]+)").matcher(string), 0, string);
        if (c6869pY0A2 != null) {
            obj = "@" + ((C6333nY0) c6869pY0A2.a()).get(1);
        } else {
            obj = string;
        }
        C6869pY0 c6869pY0A3 = AbstractC3697dg3.a(Pattern.compile("youtube\\.com/(?:c|user)/([\\w.-]+)").matcher(string), 0, string);
        if (c6869pY0A3 != null) {
            obj = ((C6333nY0) c6869pY0A3.a()).get(1);
        }
        String str3 = (String) obj;
        if (AbstractC8011tn2.u(str3, "@", false)) {
            str2 = str3;
        } else {
            str2 = "@" + obj;
        }
        JSONArray jSONArrayOptJSONArray = m("channels", "part=id&forHandle=".concat(URLEncoder.encode(str2, "UTF-8"))).optJSONArray("items");
        if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) != null && (strOptString2 = jSONObjectOptJSONObject3.optString("id")) != null) {
            if (!(!AbstractC8011tn2.o(strOptString2))) {
                strOptString2 = null;
            }
            if (strOptString2 != null) {
                return strOptString2;
            }
        }
        JSONArray jSONArrayOptJSONArray2 = m("search", "part=snippet&type=channel&maxResults=1&q=".concat(URLEncoder.encode(str3, "UTF-8"))).optJSONArray("items");
        if (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("id")) == null || (strOptString = jSONObjectOptJSONObject2.optString("channelId")) == null || !(!AbstractC8011tn2.o(strOptString))) {
            return null;
        }
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0360  */
    /* JADX WARN: Code duplicated, block: B:103:0x0368  */
    /* JADX WARN: Code duplicated, block: B:106:0x0376  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x021d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0232  */
    /* JADX WARN: Code duplicated, block: B:65:0x023a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0244  */
    /* JADX WARN: Code duplicated, block: B:69:0x0247  */
    /* JADX WARN: Code duplicated, block: B:73:0x027b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0281  */
    /* JADX WARN: Code duplicated, block: B:77:0x029a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x029b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0315  */
    /* JADX WARN: Code duplicated, block: B:92:0x0328  */
    /* JADX WARN: Code duplicated, block: B:95:0x0330  */
    /* JADX WARN: Code duplicated, block: B:97:0x034d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0352  */
    public Object y(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3267c50 c3267c50;
        String strJ;
        List listA;
        R40 r40A;
        String strC;
        String str;
        String strG;
        String strD;
        List list;
        F42 f42;
        List list2;
        String str2;
        String str3;
        String str4;
        List list3;
        String str5;
        String strE;
        String str6;
        JSONObject jSONObjectR;
        String str7;
        String str8;
        List list4;
        List list5;
        AbstractC1580Pe2 abstractC1580Pe2;
        boolean z;
        String str9;
        String strE2;
        String strE3;
        if (interfaceC4174fU instanceof C3267c50) {
            c3267c50 = (C3267c50) interfaceC4174fU;
            int i = c3267c50.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3267c50.a0 = i - Integer.MIN_VALUE;
            } else {
                c3267c50 = new C3267c50(this, interfaceC4174fU);
            }
        } else {
            c3267c50 = new C3267c50(this, interfaceC4174fU);
        }
        Object objC = c3267c50.Y;
        Object obj = XU.O;
        int i2 = c3267c50.a0;
        String str10 = ", subject: \"";
        if (i2 != 0) {
            if (i2 == 1) {
                String str11 = c3267c50.X;
                str3 = c3267c50.W;
                strC = c3267c50.V;
                r40A = (R40) c3267c50.U;
                List list6 = c3267c50.T;
                List list7 = c3267c50.S;
                str2 = c3267c50.R;
                Gg3.i(objC);
                list2 = list6;
                listA = list7;
                str = "";
                strD = str11;
            } else if (i2 == 2) {
                String str12 = c3267c50.X;
                String str13 = c3267c50.W;
                String str14 = c3267c50.V;
                r40A = (R40) c3267c50.U;
                list3 = c3267c50.T;
                List list8 = c3267c50.S;
                String str15 = c3267c50.R;
                Gg3.i(objC);
                strG = str13;
                str4 = str14;
                str = "";
                listA = list8;
                strJ = str15;
                str5 = str12;
                if (!((Boolean) objC).booleanValue()) {
                    K42 k42 = K42.a;
                    K42.n(str5, strG, false);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", false);
                    jSONObject2.put("message", "User ke kehne pe rok diya — email bheji NAHI gayi.");
                    return jSONObject2;
                }
                C2659Zo1 c2659Zo1 = new C2659Zo1(r40A, 5);
                c3267c50.R = strJ;
                c3267c50.S = listA;
                c3267c50.T = list3;
                c3267c50.U = strG;
                c3267c50.V = str5;
                c3267c50.W = null;
                c3267c50.X = null;
                c3267c50.a0 = 3;
                objC = AbstractC5030if3.h(AbstractC5651l00.b, new C1684Qe2(listA, c2659Zo1, list3, strJ, str4, null), c3267c50);
                if (objC == obj) {
                    return obj;
                }
                str7 = strG;
                str8 = strJ;
                list4 = list3;
                list5 = listA;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = c3267c50.V;
                str7 = (String) c3267c50.U;
                List list9 = c3267c50.T;
                List list10 = c3267c50.S;
                str8 = c3267c50.R;
                Gg3.i(objC);
                list4 = list9;
                str10 = ", subject: \"";
                list5 = list10;
                str = "";
            }
            abstractC1580Pe2 = (AbstractC1580Pe2) objC;
            if (!(abstractC1580Pe2 instanceof C1476Oe2)) {
                if (!(abstractC1580Pe2 instanceof C1372Ne2)) {
                    throw new C6288nN();
                }
                K42.o(K42.a, str5, str7, true, 4);
                C1372Ne2 c1372Ne2 = (C1372Ne2) abstractC1580Pe2;
                z = c1372Ne2.b;
                str9 = c1372Ne2.a;
                if (z) {
                    strE2 = AbstractC1329Mu.h("Email nahi gayi: ", str9);
                } else {
                    strE2 = AbstractC6079mb1.e("Email nahi gayi (", str9, "). Dobara try karun, ya mail app me khol dun taaki tum khud send kar do?");
                }
                return AbstractC0094Ax.r("success", "message", strE2, false);
            }
            K42 k43 = K42.a;
            K42.n(str5, str7, true);
            String strQ = AbstractC6552oM.Q(list5, ", ", null, null, null, 62);
            if (!list4.isEmpty()) {
                strE3 = AbstractC6079mb1.e(" (cc: ", AbstractC6552oM.Q(list4, ", ", null, null, null, 62), ")");
            } else {
                strE3 = str;
            }
            if (AbstractC8011tn2.o(str8)) {
                str8 = "—";
            }
            StringBuilder sbN = AbstractC0094Ax.n("Email bhej di ✅ ", strQ, " ko", strE3, str10);
            sbN.append((Object) str8);
            sbN.append("\".");
            return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
        }
        String strI = AbstractC7896tN0.i(objC, jSONObject, "to");
        strJ = AbstractC0094Ax.j("subject", jSONObject);
        String strOptString = jSONObject.optString("body");
        if (strI.length() == 0) {
            return AbstractC0094Ax.r("success", "message", "Kisko email bhejni hai — address ya naam batao (naam ho to `find_email_address` chalao).", false);
        }
        if (AbstractC8011tn2.o(strOptString)) {
            return AbstractC0094Ax.r("success", "message", "Email ka body khaali hai — kya likhna hai?", false);
        }
        DateTimeFormatter dateTimeFormatter = C8515vg1.a;
        listA = C8515vg1.a(strI);
        if (listA.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strI, "' theek email address nahi lag raha. Naam diya hai to `find_email_address` se address nikal lo, warna user se poochho."), false);
        }
        List listA2 = C8515vg1.a(jSONObject.optString("cc"));
        r40A = ((T40) this.b).a();
        strC = C(strOptString, r40A);
        if (!r40A.b()) {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:".concat(AbstractC6552oM.Q(listA, ",", null, null, null, 62))));
            intent.putExtra("android.intent.extra.EMAIL", (String[]) listA.toArray(new String[0]));
            if (!listA2.isEmpty()) {
                intent.putExtra("android.intent.extra.CC", (String[]) listA2.toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.SUBJECT", strJ);
            intent.putExtra("android.intent.extra.TEXT", strC);
            intent.addFlags(268435456);
            try {
                ((Context) this.e).startActivity(intent);
                String str16 = "MAIL_APP_OPENED — maine email KHUD NAHI bheji. Mail app khol diya hai poora bhara hua (" + AbstractC6552oM.Q(listA, ", ", null, null, null, 62) + ", subject: \"" + strJ + "\") — user ko saaf bolo ki bas send dabana hai. Agar wo chahte hain ki main khud bheju, to Settings → Email me apna address aur app password add karna padega (ek baar ka kaam).";
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("success", true);
                jSONObject3.put("message", str16);
                return jSONObject3;
            } catch (Exception unused) {
                return AbstractC0094Ax.r("success", "message", "Is phone me koi email app nahi mila, aur Settings → Email me account bhi nahi juda — isliye email nahi bhej payi.", false);
            }
        }
        str = "";
        boolean zOptBoolean = jSONObject.optBoolean("confirmed", false);
        strG = NK.g(strJ, "\n", strC);
        strD = AbstractC4882i63.d(listA, listA2);
        if (zOptBoolean) {
            K42 k44 = K42.a;
            c3267c50.R = strJ;
            c3267c50.S = listA;
            c3267c50.T = listA2;
            c3267c50.U = r40A;
            c3267c50.V = strC;
            c3267c50.W = strG;
            c3267c50.X = strD;
            c3267c50.a0 = 1;
            list2 = listA2;
            objC = K42.a.c(strD, strG, "send_email", 1500L, (24 & 16) != 0, c3267c50);
            if (objC == obj) {
                return obj;
            }
            str2 = strJ;
            str3 = strG;
        } else {
            list = listA2;
            f42 = null;
        }
        if (f42 != F42.O) {
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strD, strG), true);
            }
            if (f42 != F42.Q) {
                K42.o(K42.a, strD, strG, true, 4);
            }
            String strQ2 = AbstractC6552oM.Q(listA, ", ", null, null, null, 62);
            if (!list.isEmpty()) {
                strE = AbstractC6079mb1.e(" (cc: ", AbstractC6552oM.Q(list, ", ", null, null, null, 62), ")");
            } else {
                strE = str;
            }
            if (AbstractC8011tn2.o(strJ)) {
                strJ = "(koi subject nahi)";
            }
            if (!list.isEmpty()) {
                str6 = " (cc bhi batao)";
            } else {
                str6 = str;
            }
            K42 k45 = K42.a;
            String strL = K42.l(f42);
            StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — email abhi bheji NAHI hai. ", strQ2, " ko", strE, " ye jayega:\nSubject: ");
            sbN2.append((Object) strJ);
            sbN2.append("\n\n");
            sbN2.append(strC);
            sbN2.append("\n\nUser ko subject aur matlab batao");
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str6, " aur poochho \"bhej dun?\". Saaf 'haan' ke baad `send_email` dobara — same subject aur body, confirmed=true.", strL, sbN2), true);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        P42 p42 = P42.a;
        c3267c50.R = strJ;
        c3267c50.S = listA;
        c3267c50.T = list;
        c3267c50.U = r40A;
        c3267c50.V = strC;
        c3267c50.W = strG;
        c3267c50.X = strD;
        c3267c50.a0 = 2;
        objC = P42.f(System.currentTimeMillis(), c3267c50);
        if (objC == obj) {
            return obj;
        }
        str4 = strC;
        list3 = list;
        str5 = strD;
        if (!((Boolean) objC).booleanValue()) {
            K42 k46 = K42.a;
            K42.n(str5, strG, false);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("success", false);
            jSONObject4.put("message", "User ke kehne pe rok diya — email bheji NAHI gayi.");
            return jSONObject4;
        }
        C2659Zo1 c2659Zo2 = new C2659Zo1(r40A, 5);
        c3267c50.R = strJ;
        c3267c50.S = listA;
        c3267c50.T = list3;
        c3267c50.U = strG;
        c3267c50.V = str5;
        c3267c50.W = null;
        c3267c50.X = null;
        c3267c50.a0 = 3;
        objC = AbstractC5030if3.h(AbstractC5651l00.b, new C1684Qe2(listA, c2659Zo2, list3, strJ, str4, null), c3267c50);
        if (objC == obj) {
            return obj;
        }
        str7 = strG;
        str8 = strJ;
        list4 = list3;
        list5 = listA;
        abstractC1580Pe2 = (AbstractC1580Pe2) objC;
        if (!(abstractC1580Pe2 instanceof C1476Oe2)) {
            if (!(abstractC1580Pe2 instanceof C1372Ne2)) {
                throw new C6288nN();
            }
            K42.o(K42.a, str5, str7, true, 4);
            C1372Ne2 c1372Ne3 = (C1372Ne2) abstractC1580Pe2;
            z = c1372Ne3.b;
            str9 = c1372Ne3.a;
            if (z) {
                strE2 = AbstractC1329Mu.h("Email nahi gayi: ", str9);
            } else {
                strE2 = AbstractC6079mb1.e("Email nahi gayi (", str9, "). Dobara try karun, ya mail app me khol dun taaki tum khud send kar do?");
            }
            return AbstractC0094Ax.r("success", "message", strE2, false);
        }
        K42 k47 = K42.a;
        K42.n(str5, str7, true);
        String strQ3 = AbstractC6552oM.Q(list5, ", ", null, null, null, 62);
        if (!list4.isEmpty()) {
            strE3 = AbstractC6079mb1.e(" (cc: ", AbstractC6552oM.Q(list4, ", ", null, null, null, 62), ")");
        } else {
            strE3 = str;
        }
        if (AbstractC8011tn2.o(str8)) {
            str8 = "—";
        }
        StringBuilder sbN3 = AbstractC0094Ax.n("Email bhej di ✅ ", strQ3, " ko", strE3, str10);
        sbN3.append((Object) str8);
        sbN3.append("\".");
        return AbstractC0094Ax.r("success", "message", sbN3.toString(), true);
        f42 = (F42) objC;
        strG = str3;
        strJ = str2;
        list = list2;
        if (f42 != F42.O) {
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strD, strG), true);
            }
            if (f42 != F42.Q) {
                K42.o(K42.a, strD, strG, true, 4);
            }
            String strQ4 = AbstractC6552oM.Q(listA, ", ", null, null, null, 62);
            if (!list.isEmpty()) {
                strE = AbstractC6079mb1.e(" (cc: ", AbstractC6552oM.Q(list, ", ", null, null, null, 62), ")");
            } else {
                strE = str;
            }
            if (AbstractC8011tn2.o(strJ)) {
                strJ = "(koi subject nahi)";
            }
            if (!list.isEmpty()) {
                str6 = " (cc bhi batao)";
            } else {
                str6 = str;
            }
            K42 k48 = K42.a;
            String strL2 = K42.l(f42);
            StringBuilder sbN4 = AbstractC0094Ax.n("CONFIRM_REQUIRED — email abhi bheji NAHI hai. ", strQ4, " ko", strE, " ye jayega:\nSubject: ");
            sbN4.append((Object) strJ);
            sbN4.append("\n\n");
            sbN4.append(strC);
            sbN4.append("\n\nUser ko subject aur matlab batao");
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str6, " aur poochho \"bhej dun?\". Saaf 'haan' ke baad `send_email` dobara — same subject aur body, confirmed=true.", strL2, sbN4), true);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        P42 p43 = P42.a;
        c3267c50.R = strJ;
        c3267c50.S = listA;
        c3267c50.T = list;
        c3267c50.U = r40A;
        c3267c50.V = strC;
        c3267c50.W = strG;
        c3267c50.X = strD;
        c3267c50.a0 = 2;
        objC = P42.f(System.currentTimeMillis(), c3267c50);
        if (objC == obj) {
            return obj;
        }
        str4 = strC;
        list3 = list;
        str5 = strD;
        if (!((Boolean) objC).booleanValue()) {
            K42 k49 = K42.a;
            K42.n(str5, strG, false);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("success", false);
            jSONObject5.put("message", "User ke kehne pe rok diya — email bheji NAHI gayi.");
            return jSONObject5;
        }
        C2659Zo1 c2659Zo3 = new C2659Zo1(r40A, 5);
        c3267c50.R = strJ;
        c3267c50.S = listA;
        c3267c50.T = list3;
        c3267c50.U = strG;
        c3267c50.V = str5;
        c3267c50.W = null;
        c3267c50.X = null;
        c3267c50.a0 = 3;
        objC = AbstractC5030if3.h(AbstractC5651l00.b, new C1684Qe2(listA, c2659Zo3, list3, strJ, str4, null), c3267c50);
        if (objC == obj) {
            return obj;
        }
        str7 = strG;
        str8 = strJ;
        list4 = list3;
        list5 = listA;
        abstractC1580Pe2 = (AbstractC1580Pe2) objC;
        if (!(abstractC1580Pe2 instanceof C1476Oe2)) {
            if (!(abstractC1580Pe2 instanceof C1372Ne2)) {
                throw new C6288nN();
            }
            K42.o(K42.a, str5, str7, true, 4);
            C1372Ne2 c1372Ne4 = (C1372Ne2) abstractC1580Pe2;
            z = c1372Ne4.b;
            str9 = c1372Ne4.a;
            if (z) {
                strE2 = AbstractC1329Mu.h("Email nahi gayi: ", str9);
            } else {
                strE2 = AbstractC6079mb1.e("Email nahi gayi (", str9, "). Dobara try karun, ya mail app me khol dun taaki tum khud send kar do?");
            }
            return AbstractC0094Ax.r("success", "message", strE2, false);
        }
        K42 k410 = K42.a;
        K42.n(str5, str7, true);
        String strQ5 = AbstractC6552oM.Q(list5, ", ", null, null, null, 62);
        if (!list4.isEmpty()) {
            strE3 = AbstractC6079mb1.e(" (cc: ", AbstractC6552oM.Q(list4, ", ", null, null, null, 62), ")");
        } else {
            strE3 = str;
        }
        if (AbstractC8011tn2.o(str8)) {
            str8 = "—";
        }
        StringBuilder sbN5 = AbstractC0094Ax.n("Email bhej di ✅ ", strQ5, " ko", strE3, str10);
        sbN5.append((Object) str8);
        sbN5.append("\".");
        return AbstractC0094Ax.r("success", "message", sbN5.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x0200  */
    /* JADX WARN: Code duplicated, block: B:109:0x020f  */
    /* JADX WARN: Code duplicated, block: B:114:0x022c  */
    /* JADX WARN: Code duplicated, block: B:115:0x022d A[Catch: all -> 0x0243, TryCatch #0 {all -> 0x0243, blocks: (B:112:0x021c, B:123:0x0245, B:115:0x022d, B:116:0x0231, B:118:0x0237), top: B:151:0x021c }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0237 A[Catch: all -> 0x0243, TryCatch #0 {all -> 0x0243, blocks: (B:112:0x021c, B:123:0x0245, B:115:0x022d, B:116:0x0231, B:118:0x0237), top: B:151:0x021c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0256  */
    /* JADX WARN: Code duplicated, block: B:131:0x025f  */
    /* JADX WARN: Code duplicated, block: B:135:0x026f  */
    /* JADX WARN: Code duplicated, block: B:138:0x029b  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:150:0x02c4 A[PHI: r2
  0x02c4: PHI (r2v28 java.lang.Object) = (r2v13 java.lang.Object), (r2v1 java.lang.Object) binds: [B:148:0x02c1, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:151:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:0: B:116:0x0231->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x010f A[PHI: r2
  0x010f: PHI (r2v27 java.lang.Object) = (r2v25 java.lang.Object), (r2v1 java.lang.Object) binds: [B:52:0x010c, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a  */
    /* JADX WARN: Code duplicated, block: B:83:0x017e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    /* JADX WARN: Code duplicated, block: B:87:0x0187  */
    /* JADX WARN: Code duplicated, block: B:88:0x018b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0195  */
    /* JADX WARN: Code duplicated, block: B:93:0x019b  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dd  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0183, please report this as an issue */
    public Object z(boolean z, Boolean bool, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        KD2 kd2;
        FD2 fd2R;
        boolean z2;
        Boolean bool2;
        ND2 nd2;
        C8930xD2 c8930xD2;
        Object obj;
        int i;
        char c;
        Boolean bool3;
        boolean z3;
        String str;
        Context context;
        int iH;
        boolean zA;
        SharedPreferences sharedPreferences;
        String strG;
        C3348cO0 c3348cO0;
        Object nu1;
        Object obj2;
        List listG;
        Iterator it;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String str2;
        Boolean bool4 = bool;
        if (interfaceC4174fU instanceof KD2) {
            kd2 = (KD2) interfaceC4174fU;
            int i2 = kd2.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kd2.a0 = i2 - Integer.MIN_VALUE;
            } else {
                kd2 = new KD2(this, interfaceC4174fU);
            }
        } else {
            kd2 = new KD2(this, interfaceC4174fU);
        }
        Object objK = kd2.Y;
        XU xu = XU.O;
        int i3 = kd2.a0;
        boolean z4 = false;
        if (i3 == 0) {
            Gg3.i(objK);
            fd2R = FD2.c.r((Context) this.e);
            if (AbstractC2894ag3.b(bool4, Boolean.FALSE) && fd2R.b()) {
                c8930xD2 = C8930xD2.a;
                kd2.R = this;
                kd2.S = bool4;
                kd2.T = fd2R;
                kd2.U = c8930xD2;
                kd2.V = bool4;
                z2 = z;
                kd2.W = z2;
                kd2.X = 1;
                kd2.a0 = 1;
                Object objR = r(kd2);
                if (objR == xu) {
                    return xu;
                }
                bool2 = bool4;
                nd2 = this;
                obj = objR;
                i = 1;
            } else {
                z2 = z;
                bool2 = bool4;
                nd2 = this;
            }
            c = 1;
            if (c != 1) {
                File file = AbstractC3806e6.a;
                if (c != 1) {
                    str2 = "NONE";
                } else if (c != 2) {
                    str2 = "OFF";
                } else {
                    if (c == 3) {
                        throw null;
                    }
                    str2 = "REFUSED";
                }
                AbstractC3806e6.c("TOUCHGUARD god_off " + str2.toLowerCase(Locale.ROOT) + " on=" + z2);
            }
            if (!fd2R.b.getBoolean("master", false)) {
                if (z2) {
                    if (c == 2) {
                        nd2.getClass();
                        return o();
                    }
                    fd2R.g(false);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("message", "God Mode ki setting band kar di (tumhari awaaz pehchan ke). Touch guard abhi chal hi nahi raha.");
                    return jSONObject;
                }
                kd2.R = null;
                kd2.S = null;
                kd2.T = null;
                kd2.U = null;
                kd2.V = null;
                kd2.a0 = 2;
                objK = nd2.l(fd2R, bool2, kd2);
                if (objK == xu) {
                    return xu;
                }
                return objK;
            }
            bool3 = Boolean.FALSE;
            if (AbstractC2894ag3.b(bool2, bool3) && fd2R.b() && z2) {
                if (c != 2) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "God Mode bolne se band nahi hota - ye jaan-boojh ke aisa hai, taaki koi aur tumhari awaaz ki nakal karke guard kamzor na kar sake. Off karna ho to Settings / Advanced / Touch Guard me God Mode ka switch off karo. Sirf guard band karna ho to bolo \"touch guard band karo\".", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                fd2R.g(false);
            }
            if (AbstractC2894ag3.b(bool2, Boolean.TRUE) && !fd2R.b()) {
                C8930xD2 c8930xD3 = C8930xD2.a;
                if (!FD2.j()) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "God Mode Touch Guard ka sabse sakht level hai, mujhe \"sab control\" dene wali koi cheez nahi: isme phone ka password jaanne wala bhi guard band nahi kar sakta, sirf tumhari awaaz se band hota hai. Isliye pehle tumhari awaaz save honi chahiye: bolo \"meri awaaz save karlo\" (ya Settings / Advanced / Voice Guardian me save karo), phir \"god mode on karo\" bolna.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                fd2R.g(true);
            }
            if (z2) {
                if (AbstractC2894ag3.b(bool2, bool3) || !fd2R.b()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                boolean z5 = c == 2;
                kd2.R = null;
                kd2.S = null;
                kd2.T = null;
                kd2.U = null;
                kd2.V = null;
                kd2.a0 = 3;
                objK = nd2.k(fd2R, z3, z5, kd2);
                if (objK == xu) {
                    return xu;
                }
                return objK;
            }
            if (c == 2) {
                str = " God Mode ki setting band kar di (tumhari awaaz pehchan ke), isliye ye normal Touch Guard hai.";
            } else {
                str = "";
            }
            nd2.getClass();
            if (fd2R.c()) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Touch guard pehle se on hai — main phone pe nazar rakhe hoon.", fd2R.a() ? " God mode bhi on hai." : "", str), true);
            }
            fd2R.f(true);
            ((InterfaceC0035Ai0) nd2.b).a();
            context = (Context) nd2.e;
            Db3.e(context);
            iH = fd2R.h();
            zA = fd2R.a();
            sharedPreferences = fd2R.b;
            if (zA) {
                C8930xD2 c8930xD4 = C8930xD2.a;
                strG = AbstractC1329Mu.g("GOD MODE on hai — koi bhi chhuega to turant uski ", AbstractC9316yf3.i(sharedPreferences.getInt("photos", 3), 0, 6), " photo lungi, warning dungi, aur 7 second siren bajega. Phone ka password kisi ko pata bhi ho to bhi band nahi hoga — sirf tumhari awaaz se hoga.");
            } else if (fd2R.i()) {
                strG = "Stealth mode on hai, to siren nahi bajega — chupke se photo lekar record kar lungi aur wapas aane pe bata dungi.";
            } else if (iH <= 0) {
                strG = "Siren band hai, to sirf warning bolungi aur photo le lungi.";
            } else {
                strG = AbstractC1329Mu.g("Koi chhuega to pehle uski photo lungi, phir tumhe awaaz de kar bataungi, usko warning dungi, aur phir ", iH, " second siren bajega.");
            }
            c3348cO0 = new C3348cO0();
            if (AbstractC4986iW.d(context, "android.permission.CAMERA") != 0) {
                c3348cO0.add("camera permission nahi hai, to chor ki photo nahi le paungi — Permissions me 'Camera' allow kar do.");
            }
            C3775e c3775e = C3775e.a;
            if (C3775e.l(context) != EnumC6721p.O) {
                c3348cO0.add("accessibility off hai, to trip ke baad phone dobara lock nahi kar paungi.");
            }
            if (sharedPreferences.getBoolean("alert_contacts", false)) {
                try {
                    listG = C6887pc0.e.F(context).g();
                    if (listG.isEmpty()) {
                        it = listG.iterator();
                        while (it.hasNext()) {
                            if (((C5013ic0) it.next()).f) {
                                z4 = true;
                                break;
                            }
                        }
                    }
                    nu1 = Boolean.valueOf(z4);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                if (!((Boolean) nu1).booleanValue()) {
                    c3348cO0.add("SOS contact me kisi ka number nahi hai, to alert message kisi ko nahi jayega.");
                }
            }
            C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
            StringBuilder sbN = AbstractC0094Ax.n("Touch guard ON. 12 second ka time hai — phone rakh do, uske baad main watch shuru kar dungi. ", strG, c3348cO0C.isEmpty() ? "" : " Dhyan do: ".concat(AbstractC6552oM.Q(c3348cO0C, " ", null, null, null, 62)), " ", n(fd2R));
            sbN.append(str);
            return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
        }
        if (i3 != 1) {
            if (i3 == 2) {
                Gg3.i(objK);
                return objK;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objK);
            return objK;
        }
        int i4 = kd2.X;
        boolean z6 = kd2.W;
        Boolean bool5 = kd2.V;
        c8930xD2 = kd2.U;
        fd2R = kd2.T;
        bool2 = kd2.S;
        nd2 = kd2.R;
        Gg3.i(objK);
        i = i4;
        bool4 = bool5;
        obj = objK;
        z2 = z6;
        boolean z7 = i != 0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c8930xD2.getClass();
        if (AbstractC2894ag3.b(bool4, Boolean.FALSE) && z7) {
            c = zBooleanValue ? (char) 2 : (char) 3;
        } else {
            c = 1;
        }
        if (c != 1) {
            File file2 = AbstractC3806e6.a;
            if (c != 1) {
                str2 = "NONE";
            } else if (c != 2) {
                str2 = "OFF";
            } else {
                if (c == 3) {
                    throw null;
                }
                str2 = "REFUSED";
            }
            AbstractC3806e6.c("TOUCHGUARD god_off " + str2.toLowerCase(Locale.ROOT) + " on=" + z2);
        }
        if (!fd2R.b.getBoolean("master", false)) {
            if (z2) {
                if (c == 2) {
                    nd2.getClass();
                    return o();
                }
                fd2R.g(false);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", "God Mode ki setting band kar di (tumhari awaaz pehchan ke). Touch guard abhi chal hi nahi raha.");
                return jSONObject2;
            }
            kd2.R = null;
            kd2.S = null;
            kd2.T = null;
            kd2.U = null;
            kd2.V = null;
            kd2.a0 = 2;
            objK = nd2.l(fd2R, bool2, kd2);
            if (objK == xu) {
                return xu;
            }
            return objK;
        }
        bool3 = Boolean.FALSE;
        if (AbstractC2894ag3.b(bool2, bool3)) {
            if (c != 2) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "God Mode bolne se band nahi hota - ye jaan-boojh ke aisa hai, taaki koi aur tumhari awaaz ki nakal karke guard kamzor na kar sake. Off karna ho to Settings / Advanced / Touch Guard me God Mode ka switch off karo. Sirf guard band karna ho to bolo \"touch guard band karo\".", false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR2.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR2;
            }
            fd2R.g(false);
        }
        if (AbstractC2894ag3.b(bool2, Boolean.TRUE)) {
            C8930xD2 c8930xD5 = C8930xD2.a;
            if (!FD2.j()) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "God Mode Touch Guard ka sabse sakht level hai, mujhe \"sab control\" dene wali koi cheez nahi: isme phone ka password jaanne wala bhi guard band nahi kar sakta, sirf tumhari awaaz se band hota hai. Isliye pehle tumhari awaaz save honi chahiye: bolo \"meri awaaz save karlo\" (ya Settings / Advanced / Voice Guardian me save karo), phir \"god mode on karo\" bolna.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            fd2R.g(true);
        }
        if (z2) {
            if (AbstractC2894ag3.b(bool2, bool3)) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (c == 2) {
            }
            kd2.R = null;
            kd2.S = null;
            kd2.T = null;
            kd2.U = null;
            kd2.V = null;
            kd2.a0 = 3;
            objK = nd2.k(fd2R, z3, z5, kd2);
            if (objK == xu) {
                return xu;
            }
            return objK;
        }
        if (c == 2) {
            str = " God Mode ki setting band kar di (tumhari awaaz pehchan ke), isliye ye normal Touch Guard hai.";
        } else {
            str = "";
        }
        nd2.getClass();
        if (fd2R.c()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Touch guard pehle se on hai — main phone pe nazar rakhe hoon.", fd2R.a() ? " God mode bhi on hai." : "", str), true);
        }
        fd2R.f(true);
        ((InterfaceC0035Ai0) nd2.b).a();
        context = (Context) nd2.e;
        Db3.e(context);
        iH = fd2R.h();
        zA = fd2R.a();
        sharedPreferences = fd2R.b;
        if (zA) {
            C8930xD2 c8930xD6 = C8930xD2.a;
            strG = AbstractC1329Mu.g("GOD MODE on hai — koi bhi chhuega to turant uski ", AbstractC9316yf3.i(sharedPreferences.getInt("photos", 3), 0, 6), " photo lungi, warning dungi, aur 7 second siren bajega. Phone ka password kisi ko pata bhi ho to bhi band nahi hoga — sirf tumhari awaaz se hoga.");
        } else if (fd2R.i()) {
            strG = "Stealth mode on hai, to siren nahi bajega — chupke se photo lekar record kar lungi aur wapas aane pe bata dungi.";
        } else if (iH <= 0) {
            strG = "Siren band hai, to sirf warning bolungi aur photo le lungi.";
        } else {
            strG = AbstractC1329Mu.g("Koi chhuega to pehle uski photo lungi, phir tumhe awaaz de kar bataungi, usko warning dungi, aur phir ", iH, " second siren bajega.");
        }
        c3348cO0 = new C3348cO0();
        if (AbstractC4986iW.d(context, "android.permission.CAMERA") != 0) {
            c3348cO0.add("camera permission nahi hai, to chor ki photo nahi le paungi — Permissions me 'Camera' allow kar do.");
        }
        C3775e c3775e2 = C3775e.a;
        if (C3775e.l(context) != EnumC6721p.O) {
            c3348cO0.add("accessibility off hai, to trip ke baad phone dobara lock nahi kar paungi.");
        }
        if (sharedPreferences.getBoolean("alert_contacts", false)) {
            listG = C6887pc0.e.F(context).g();
            if (listG.isEmpty()) {
                it = listG.iterator();
                while (it.hasNext()) {
                    if (((C5013ic0) it.next()).f) {
                        z4 = true;
                        break;
                    }
                }
            }
            nu1 = Boolean.valueOf(z4);
            obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (!((Boolean) nu1).booleanValue()) {
                c3348cO0.add("SOS contact me kisi ka number nahi hai, to alert message kisi ko nahi jayega.");
            }
        }
        C3348cO0 c3348cO0C2 = AbstractC6820pM.c(c3348cO0);
        StringBuilder sbN2 = AbstractC0094Ax.n("Touch guard ON. 12 second ka time hai — phone rakh do, uske baad main watch shuru kar dungi. ", strG, c3348cO0C2.isEmpty() ? "" : " Dhyan do: ".concat(AbstractC6552oM.Q(c3348cO0C2, " ", null, null, null, 62)), " ", n(fd2R));
        sbN2.append(str);
        return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
    }

    public ND2(String str, String str2) {
        this.a = 5;
        this.e = str;
        this.b = str2;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.c = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
        this.d = AbstractC6820pM.i("youtube_channel_stats", "youtube_recent_videos", "youtube_video_stats");
    }

    public ND2(Context context, C2986b21 c2986b21) {
        this.a = 4;
        this.b = c2986b21;
        this.e = VV0.k.g(context);
        this.c = new C3644dV0();
        this.d = AbstractC6820pM.i("add_to_watchlist", "remove_from_watchlist", "get_watchlist", "set_price_alert", "list_price_alerts", "cancel_price_alert", "add_holding", "remove_holding", "get_portfolio");
    }

    public ND2(C6734p21 c6734p21, Context context) {
        this.a = 3;
        this.e = context;
        this.b = c6734p21;
        this.c = new C9304yd1(context);
        this.d = Collections.singletonList("look_at_file");
    }

    public ND2(Context context, C8103u81 c8103u81, C8103u81 c8103u82) {
        this.a = 0;
        this.e = context;
        this.b = c8103u81;
        this.c = c8103u82;
        this.d = AbstractC6820pM.i("set_touch_guard", "get_touch_guard_status", "touch_guard_report");
    }

    public ND2(Context context, C2240Vn2 c2240Vn2) {
        this.a = 2;
        this.e = context;
        this.b = T40.b.I(context);
        this.c = new LS1(c2240Vn2);
        this.d = AbstractC6820pM.i("write_email", "send_email", "find_email_address", "email_status");
    }
}
