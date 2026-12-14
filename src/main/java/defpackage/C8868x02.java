package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: x02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8868x02 {
    public static final C8868x02 a = new C8868x02();
    public static volatile Uri b;
    public static volatile long c;

    public static Uri b() {
        Uri uri = b;
        if (uri == null || System.currentTimeMillis() - c >= 60000) {
            return null;
        }
        return uri;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[LOOP:0: B:105:0x01dd->B:132:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: Exception -> 0x0188, TRY_ENTER, TryCatch #1 {Exception -> 0x0188, blocks: (B:46:0x00e6, B:49:0x00f6, B:52:0x011d, B:55:0x012a, B:67:0x013b, B:62:0x0133, B:63:0x0136, B:68:0x0151, B:71:0x0169, B:74:0x0176, B:81:0x017f, B:82:0x0182, B:59:0x0130, B:73:0x0173, B:78:0x017c, B:54:0x0127), top: B:119:0x00e6, inners: #0, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d A[Catch: Exception -> 0x0188, TRY_LEAVE, TryCatch #1 {Exception -> 0x0188, blocks: (B:46:0x00e6, B:49:0x00f6, B:52:0x011d, B:55:0x012a, B:67:0x013b, B:62:0x0133, B:63:0x0136, B:68:0x0151, B:71:0x0169, B:74:0x0176, B:81:0x017f, B:82:0x0182, B:59:0x0130, B:73:0x0173, B:78:0x017c, B:54:0x0127), top: B:119:0x00e6, inners: #0, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0137  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b A[Catch: Exception -> 0x0188, TryCatch #1 {Exception -> 0x0188, blocks: (B:46:0x00e6, B:49:0x00f6, B:52:0x011d, B:55:0x012a, B:67:0x013b, B:62:0x0133, B:63:0x0136, B:68:0x0151, B:71:0x0169, B:74:0x0176, B:81:0x017f, B:82:0x0182, B:59:0x0130, B:73:0x0173, B:78:0x017c, B:54:0x0127), top: B:119:0x00e6, inners: #0, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 A[Catch: Exception -> 0x0188, TryCatch #1 {Exception -> 0x0188, blocks: (B:46:0x00e6, B:49:0x00f6, B:52:0x011d, B:55:0x012a, B:67:0x013b, B:62:0x0133, B:63:0x0136, B:68:0x0151, B:71:0x0169, B:74:0x0176, B:81:0x017f, B:82:0x0182, B:59:0x0130, B:73:0x0173, B:78:0x017c, B:54:0x0127), top: B:119:0x00e6, inners: #0, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x0169 A[Catch: Exception -> 0x0188, TRY_LEAVE, TryCatch #1 {Exception -> 0x0188, blocks: (B:46:0x00e6, B:49:0x00f6, B:52:0x011d, B:55:0x012a, B:67:0x013b, B:62:0x0133, B:63:0x0136, B:68:0x0151, B:71:0x0169, B:74:0x0176, B:81:0x017f, B:82:0x0182, B:59:0x0130, B:73:0x0173, B:78:0x017c, B:54:0x0127), top: B:119:0x00e6, inners: #0, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x0187  */
    /* JADX WARN: Code duplicated, block: B:88:0x018a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0195  */
    public final Object a(Context context, InterfaceC4174fU interfaceC4174fU) {
        C8600w02 c8600w02;
        Context context2;
        Object objA;
        C8868x02 c8868x02;
        long jCurrentTimeMillis;
        C9304yd1 c9304yd1;
        long j;
        C8868x02 c8868x03;
        C9304yd1 c9304yd2;
        byte[] bArr;
        String strF;
        int i;
        UG2 ug2;
        Context context3;
        Uri uriInsert;
        OutputStream outputStreamOpenOutputStream;
        Uri uriInsert2;
        OutputStream outputStreamOpenOutputStream2;
        C9036xd1 c9036xd1H;
        if (interfaceC4174fU instanceof C8600w02) {
            c8600w02 = (C8600w02) interfaceC4174fU;
            int i2 = c8600w02.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8600w02.X = i2 - Integer.MIN_VALUE;
            } else {
                c8600w02 = new C8600w02(this, interfaceC4174fU);
            }
        } else {
            c8600w02 = new C8600w02(this, interfaceC4174fU);
        }
        Object objU = c8600w02.V;
        XU xu = XU.O;
        int i3 = c8600w02.X;
        Uri uri = null;
        if (i3 == 0) {
            Gg3.i(objU);
            C3775e c3775e = C3775e.a;
            c8600w02.R = this;
            context2 = context;
            c8600w02.S = context2;
            c8600w02.X = 1;
            objA = C3775e.a.a(2500L, c8600w02);
            if (objA == xu) {
                return xu;
            }
            c8868x02 = this;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = c8600w02.U;
                    j = c8600w02.T;
                    c9304yd1 = (C9304yd1) c8600w02.R;
                    Gg3.i(objU);
                    jCurrentTimeMillis = j2;
                    while (System.currentTimeMillis() < jCurrentTimeMillis) {
                        c9036xd1H = c9304yd1.h(j);
                        if (c9036xd1H != null) {
                            Uri uri2 = c9036xd1H.b;
                            b = uri2;
                            c = System.currentTimeMillis();
                            return new C8064u02(uri2);
                        }
                        c8600w02.R = c9304yd1;
                        c8600w02.S = null;
                        c8600w02.T = j;
                        c8600w02.U = jCurrentTimeMillis;
                        c8600w02.X = 3;
                        if (R03.b(150L, c8600w02) == xu) {
                            return xu;
                        }
                    }
                    return new C7796t02(5);
                }
                c9304yd2 = (C9304yd1) c8600w02.S;
                c8868x03 = (C8868x02) c8600w02.R;
                Gg3.i(objU);
                bArr = (byte[]) objU;
                if (bArr == null) {
                    AbstractC3806e6.c("SCREENSHOT takeScreenshot API returned null");
                    return new C7796t02(5);
                }
                c9304yd2.getClass();
                strF = AbstractC2951au1.f(System.currentTimeMillis(), "Maya_", ".png");
                try {
                    i = Build.VERSION.SDK_INT;
                    ug2 = UG2.a;
                    context3 = c9304yd2.a;
                    if (i >= 29) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("_display_name", strF);
                        contentValues.put("mime_type", "image/png");
                        contentValues.put("relative_path", "Pictures/Screenshots");
                        contentValues.put("is_pending", (Integer) 1);
                        uriInsert2 = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriInsert2 != null) {
                            outputStreamOpenOutputStream2 = context3.getContentResolver().openOutputStream(uriInsert2);
                            if (outputStreamOpenOutputStream2 != null) {
                                try {
                                    outputStreamOpenOutputStream2.write(bArr);
                                    AbstractC8254uh3.a(outputStreamOpenOutputStream2, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        AbstractC8254uh3.a(outputStreamOpenOutputStream2, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                ug2 = null;
                            }
                            if (ug2 == null) {
                                ContentResolver contentResolver = context3.getContentResolver();
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                contentResolver.update(uriInsert2, contentValues2, null, null);
                                uri = uriInsert2;
                            }
                        }
                    } else {
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("_display_name", strF);
                        contentValues3.put("mime_type", "image/png");
                        uriInsert = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues3);
                        if (uriInsert != null) {
                            outputStreamOpenOutputStream = context3.getContentResolver().openOutputStream(uriInsert);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    outputStreamOpenOutputStream.write(bArr);
                                    AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        AbstractC8254uh3.a(outputStreamOpenOutputStream, th3);
                                        throw th4;
                                    }
                                }
                            } else {
                                ug2 = null;
                            }
                            if (ug2 != null) {
                                uri = uriInsert;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (uri == null) {
                    AbstractC3806e6.c("SCREENSHOT captured but gallery save failed");
                    return new C7796t02(4);
                }
                c8868x03.getClass();
                b = uri;
                c = System.currentTimeMillis();
                return new C8064u02(uri);
            }
            Context context4 = (Context) c8600w02.S;
            c8868x02 = (C8868x02) c8600w02.R;
            Gg3.i(objU);
            objA = objU;
            context2 = context4;
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            return new C7796t02(1);
        }
        C9304yd1 c9304yd3 = new C9304yd1(context2);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            if (i4 < 28) {
                return new C7796t02(2);
            }
            if (!c9304yd3.d()) {
                return new C7796t02(4);
            }
            long jCurrentTimeMillis2 = (System.currentTimeMillis() / ((long) 1000)) - ((long) 2);
            if (!mayaAccessibilityService.performGlobalAction(9)) {
                return new C7796t02(3);
            }
            jCurrentTimeMillis = System.currentTimeMillis() + 2500;
            c9304yd1 = c9304yd3;
            j = jCurrentTimeMillis2;
            while (System.currentTimeMillis() < jCurrentTimeMillis) {
                c9036xd1H = c9304yd1.h(j);
                if (c9036xd1H != null) {
                    Uri uri3 = c9036xd1H.b;
                    b = uri3;
                    c = System.currentTimeMillis();
                    return new C8064u02(uri3);
                }
                c8600w02.R = c9304yd1;
                c8600w02.S = null;
                c8600w02.T = j;
                c8600w02.U = jCurrentTimeMillis;
                c8600w02.X = 3;
                if (R03.b(150L, c8600w02) == xu) {
                    return xu;
                }
            }
            return new C7796t02(5);
        }
        c8600w02.R = c8868x02;
        c8600w02.S = c9304yd3;
        c8600w02.X = 2;
        if (i4 < 30) {
            objU = null;
        } else {
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(c8600w02));
            c2181Uz.w();
            try {
                mayaAccessibilityService.takeScreenshot(0, (ExecutorService) mayaAccessibilityService.O.getValue(), new EY0(c2181Uz));
            } catch (Exception unused2) {
                if (c2181Uz.c()) {
                    c2181Uz.l(null);
                }
            }
            objU = c2181Uz.u();
        }
        if (objU == xu) {
            return xu;
        }
        c8868x03 = c8868x02;
        c9304yd2 = c9304yd3;
        bArr = (byte[]) objU;
        if (bArr == null) {
            AbstractC3806e6.c("SCREENSHOT takeScreenshot API returned null");
            return new C7796t02(5);
        }
        c9304yd2.getClass();
        strF = AbstractC2951au1.f(System.currentTimeMillis(), "Maya_", ".png");
        i = Build.VERSION.SDK_INT;
        ug2 = UG2.a;
        context3 = c9304yd2.a;
        if (i >= 29) {
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("_display_name", strF);
            contentValues4.put("mime_type", "image/png");
            contentValues4.put("relative_path", "Pictures/Screenshots");
            contentValues4.put("is_pending", (Integer) 1);
            uriInsert2 = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues4);
            if (uriInsert2 != null) {
                outputStreamOpenOutputStream2 = context3.getContentResolver().openOutputStream(uriInsert2);
                if (outputStreamOpenOutputStream2 != null) {
                    outputStreamOpenOutputStream2.write(bArr);
                    AbstractC8254uh3.a(outputStreamOpenOutputStream2, null);
                } else {
                    ug2 = null;
                }
                if (ug2 == null) {
                    ContentResolver contentResolver2 = context3.getContentResolver();
                    ContentValues contentValues5 = new ContentValues();
                    contentValues5.put("is_pending", (Integer) 0);
                    contentResolver2.update(uriInsert2, contentValues5, null, null);
                    uri = uriInsert2;
                }
            }
        } else {
            ContentValues contentValues6 = new ContentValues();
            contentValues6.put("_display_name", strF);
            contentValues6.put("mime_type", "image/png");
            uriInsert = context3.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues6);
            if (uriInsert != null) {
                outputStreamOpenOutputStream = context3.getContentResolver().openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.write(bArr);
                    AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                } else {
                    ug2 = null;
                }
                if (ug2 != null) {
                    uri = uriInsert;
                }
            }
        }
        if (uri == null) {
            AbstractC3806e6.c("SCREENSHOT captured but gallery save failed");
            return new C7796t02(4);
        }
        c8868x03.getClass();
        b = uri;
        c = System.currentTimeMillis();
        return new C8064u02(uri);
    }
}
