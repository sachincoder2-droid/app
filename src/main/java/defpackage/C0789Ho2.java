package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: renamed from: Ho2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0789Ho2 {
    public static final C0789Ho2 a = new C0789Ho2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final UM1 c = new UM1(1);
    public static final HashMap d = new HashMap();

    /* JADX WARN: Code duplicated, block: B:102:0x017e  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f A[Catch: all -> 0x01cb, TRY_ENTER, TryCatch #4 {, blocks: (B:86:0x013a, B:89:0x014f, B:93:0x0155, B:94:0x0161, B:96:0x0167, B:103:0x017f, B:105:0x0189, B:106:0x018d, B:108:0x0197, B:113:0x019f, B:114:0x01b1, B:116:0x01bb), top: B:134:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01bb A[Catch: all -> 0x01cb, LOOP:1: B:114:0x01b1->B:116:0x01bb, LOOP_END, TRY_LEAVE, TryCatch #4 {, blocks: (B:86:0x013a, B:89:0x014f, B:93:0x0155, B:94:0x0161, B:96:0x0167, B:103:0x017f, B:105:0x0189, B:106:0x018d, B:108:0x0197, B:113:0x019f, B:114:0x01b1, B:116:0x01bb), top: B:134:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:134:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x012f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167 A[Catch: all -> 0x01cb, TryCatch #4 {, blocks: (B:86:0x013a, B:89:0x014f, B:93:0x0155, B:94:0x0161, B:96:0x0167, B:103:0x017f, B:105:0x0189, B:106:0x018d, B:108:0x0197, B:113:0x019f, B:114:0x01b1, B:116:0x01bb), top: B:134:0x013a }] */
    public static final void a(Context context, String str, String str2, C2231Vl1 c2231Vl1, long j) {
        Object c0373Do2;
        UM1 um1;
        byte[] bArr;
        long jCurrentTimeMillis;
        String lowerCase;
        Iterator it;
        C0165Bo2 c0165Bo2;
        long j2;
        boolean z;
        String str3;
        Object c0373Do3;
        byte[] byteArray;
        C2017Tk c2017TkO = C2017Tk.b.o(context);
        if (c2017TkO.o() && !AbstractC0666Gk.f(str, str2)) {
            if (!c2017TkO.a.getBoolean("support_unsaved_only", true) || AbstractC0666Gk.c(str)) {
                Uri uri = (Uri) c2231Vl1.P;
                Bitmap bitmap = null;
                if (uri != null) {
                    try {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            c0373Do2 = new C0373Do2("none");
                        } else {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(262144);
                                byte[] bArr2 = new byte[16384];
                                while (true) {
                                    int i = inputStreamOpenInputStream.read(bArr2);
                                    if (i < 0) {
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i);
                                    if (byteArrayOutputStream.size() > 12582912) {
                                        byteArray = null;
                                        break;
                                    }
                                }
                                AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                                if (byteArray == null) {
                                    c0373Do2 = new C0373Do2("too_big");
                                } else {
                                    try {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                        if (options.outWidth <= 0 || options.outHeight <= 0) {
                                            c0373Do2 = new C0373Do2("decode");
                                        } else {
                                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                                            int i2 = 1;
                                            while (true) {
                                                int i3 = i2 * 2;
                                                if (Math.max(options.outWidth, options.outHeight) / i3 < 1280) {
                                                    break;
                                                } else {
                                                    i2 = i3;
                                                }
                                            }
                                            options2.inSampleSize = i2;
                                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options2);
                                            c0373Do2 = bitmapDecodeByteArray == null ? new C0373Do2("decode") : c(bitmapDecodeByteArray, true);
                                        }
                                    } catch (Throwable unused) {
                                        c0373Do2 = new C0373Do2("decode");
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (FileNotFoundException unused2) {
                        c0373Do2 = new C0373Do2("none");
                    } catch (SecurityException unused3) {
                        c0373Do2 = new C0373Do2("security");
                    } catch (Throwable unused4) {
                        c0373Do2 = new C0373Do2("decode");
                    }
                    str3 = c0373Do2 instanceof C0373Do2 ? ((C0373Do2) c0373Do2).b : "none";
                    if (c0373Do2 instanceof C0269Co2) {
                        if (c0373Do2 instanceof C0373Do2) {
                            File file = AbstractC3806e6.a;
                            PU1.f("SUPPORT image unreadable why=", ((C0373Do2) c0373Do2).b);
                            return;
                        }
                        return;
                    }
                    um1 = c;
                    C0269Co2 c0269Co2 = (C0269Co2) c0373Do2;
                    bArr = c0269Co2.b;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (um1) {
                        lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
                        if (lowerCase.length() != 0 && bArr.length != 0) {
                            it = um1.c.values().iterator();
                            while (it.hasNext()) {
                                j2 = ((C0165Bo2) it.next()).b;
                                if (jCurrentTimeMillis - j2 <= um1.b || j2 > jCurrentTimeMillis) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (Boolean.valueOf(z).booleanValue()) {
                                    it.remove();
                                }
                            }
                            c0165Bo2 = (C0165Bo2) um1.c.get(lowerCase);
                            if (c0165Bo2 != null || c0165Bo2.c <= j) {
                                um1.c.remove(lowerCase);
                                um1.c.put(lowerCase, new C0165Bo2(bArr, jCurrentTimeMillis, j));
                                while (um1.c.size() > um1.a) {
                                    LinkedHashMap linkedHashMap = um1.c;
                                    linkedHashMap.remove(AbstractC6552oM.H(linkedHashMap.keySet()));
                                }
                            }
                        }
                    }
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("SUPPORT image kept kb=" + (c0269Co2.b.length / 1024));
                }
                Bitmap bitmap2 = (Bitmap) c2231Vl1.Q;
                if (bitmap2 == null) {
                    Icon icon = (Icon) c2231Vl1.R;
                    if (icon != null) {
                        try {
                            Drawable drawableLoadDrawable = icon.loadDrawable(context);
                            BitmapDrawable bitmapDrawable = drawableLoadDrawable instanceof BitmapDrawable ? (BitmapDrawable) drawableLoadDrawable : null;
                            if (bitmapDrawable != null) {
                                bitmap = bitmapDrawable.getBitmap();
                            }
                        } catch (Throwable unused5) {
                        }
                    }
                } else {
                    bitmap = bitmap2;
                }
                if (bitmap != null) {
                    c0373Do3 = c(bitmap, false);
                    if (c0373Do3 instanceof C0373Do2) {
                        if (AbstractC2894ag3.b(str3, "none")) {
                            str3 = ((C0373Do2) c0373Do3).b;
                        }
                        c0373Do3 = new C0373Do2(str3);
                    }
                } else {
                    c0373Do3 = new C0373Do2(str3);
                }
                c0373Do2 = c0373Do3;
                if (c0373Do2 instanceof C0269Co2) {
                    if (c0373Do2 instanceof C0373Do2) {
                        File file3 = AbstractC3806e6.a;
                        PU1.f("SUPPORT image unreadable why=", ((C0373Do2) c0373Do2).b);
                        return;
                    }
                    return;
                }
                um1 = c;
                C0269Co2 c0269Co3 = (C0269Co2) c0373Do2;
                bArr = c0269Co3.b;
                jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (um1) {
                    lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        it = um1.c.values().iterator();
                        while (it.hasNext()) {
                            j2 = ((C0165Bo2) it.next()).b;
                            if (jCurrentTimeMillis - j2 <= um1.b) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (Boolean.valueOf(z).booleanValue()) {
                                it.remove();
                            }
                        }
                        c0165Bo2 = (C0165Bo2) um1.c.get(lowerCase);
                        if (c0165Bo2 != null) {
                            um1.c.remove(lowerCase);
                            um1.c.put(lowerCase, new C0165Bo2(bArr, jCurrentTimeMillis, j));
                            while (um1.c.size() > um1.a) {
                                LinkedHashMap linkedHashMap2 = um1.c;
                                linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
                            }
                        } else {
                            um1.c.remove(lowerCase);
                            um1.c.put(lowerCase, new C0165Bo2(bArr, jCurrentTimeMillis, j));
                            while (um1.c.size() > um1.a) {
                                LinkedHashMap linkedHashMap3 = um1.c;
                                linkedHashMap3.remove(AbstractC6552oM.H(linkedHashMap3.keySet()));
                            }
                        }
                        File file4 = AbstractC3806e6.a;
                        AbstractC3806e6.c("SUPPORT image kept kb=" + (c0269Co3.b.length / 1024));
                    }
                    File file5 = AbstractC3806e6.a;
                    AbstractC3806e6.c("SUPPORT image kept kb=" + (c0269Co3.b.length / 1024));
                }
            }
        }
    }

    public static void b(Context context, String str, String str2, C2231Vl1 c2231Vl1) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return;
        }
        C2020Tk2 c2020Tk2F = AbstractC5030if3.f(b, null, 2, new C0477Eo2(context.getApplicationContext(), str, str2, c2231Vl1, System.currentTimeMillis(), null), 1);
        HashMap map = d;
        synchronized (map) {
            map.put(lowerCase, c2020Tk2F);
        }
        c2020Tk2F.U(new C5891lt1(25, lowerCase, c2020Tk2F));
        c2020Tk2F.d();
    }

    public static I63 c(Bitmap bitmap, boolean z) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmapCreateScaledBitmap;
        C5911ly1 c5911ly1;
        Bitmap bitmap4 = null;
        try {
            if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                    bitmapCreateScaledBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmapCreateScaledBitmap == null) {
                        C0373Do2 c0373Do2 = new C0373Do2("decode");
                        if (z) {
                            try {
                                bitmap.recycle();
                            } catch (Throwable unused) {
                            }
                        }
                        return c0373Do2;
                    }
                    bitmap2 = bitmapCreateScaledBitmap;
                } else {
                    bitmapCreateScaledBitmap = bitmap;
                    bitmap2 = null;
                }
                try {
                    int width = bitmapCreateScaledBitmap.getWidth();
                    int height = bitmapCreateScaledBitmap.getHeight();
                    int iMax = Math.max(width, height);
                    if (iMax <= 1280) {
                        c5911ly1 = new C5911ly1(Integer.valueOf(width), Integer.valueOf(height));
                    } else {
                        long j = 1280;
                        long j2 = iMax;
                        int i = (int) ((((long) width) * j) / j2);
                        if (i < 1) {
                            i = 1;
                        }
                        int i2 = (int) ((((long) height) * j) / j2);
                        if (i2 < 1) {
                            i2 = 1;
                        }
                        c5911ly1 = new C5911ly1(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    int iIntValue = ((Number) c5911ly1.O).intValue();
                    int iIntValue2 = ((Number) c5911ly1.P).intValue();
                    if (iIntValue == bitmapCreateScaledBitmap.getWidth() && iIntValue2 == bitmapCreateScaledBitmap.getHeight()) {
                        bitmap3 = null;
                    } else {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, iIntValue, iIntValue2, true);
                        bitmap3 = bitmapCreateScaledBitmap;
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(98304);
                        if (!bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)) {
                            C0373Do2 c0373Do3 = new C0373Do2("decode");
                            if (bitmap3 != null) {
                                bitmap4 = bitmap3 != bitmap ? bitmap3 : null;
                                if (bitmap4 != null) {
                                    try {
                                        bitmap4.recycle();
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            if (bitmap2 != null) {
                                try {
                                    bitmap2.recycle();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (z) {
                                try {
                                    bitmap.recycle();
                                } catch (Throwable unused4) {
                                }
                            }
                            return c0373Do3;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        I63 c0373Do4 = byteArray.length > 2097152 ? new C0373Do2("too_big") : new C0269Co2(byteArray);
                        if (bitmap3 != null) {
                            bitmap4 = bitmap3 != bitmap ? bitmap3 : null;
                            if (bitmap4 != null) {
                                try {
                                    bitmap4.recycle();
                                } catch (Throwable unused5) {
                                }
                            }
                        }
                        if (bitmap2 != null) {
                            try {
                                bitmap2.recycle();
                            } catch (Throwable unused6) {
                            }
                        }
                        if (z) {
                            try {
                                bitmap.recycle();
                            } catch (Throwable unused7) {
                            }
                        }
                        return c0373Do4;
                    } catch (Throwable unused8) {
                        try {
                            return new C0373Do2("decode");
                        } finally {
                            if (bitmap3 != null) {
                                bitmap4 = bitmap3 != bitmap ? bitmap3 : null;
                                if (bitmap4 != null) {
                                    try {
                                        bitmap4.recycle();
                                    } catch (Throwable unused9) {
                                    }
                                }
                            }
                            if (bitmap2 != null) {
                                try {
                                    bitmap2.recycle();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (z) {
                                try {
                                    bitmap.recycle();
                                } catch (Throwable unused11) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused12) {
                    bitmap3 = null;
                }
            }
            C0373Do2 c0373Do5 = new C0373Do2("decode");
            if (z) {
                try {
                    bitmap.recycle();
                } catch (Throwable unused13) {
                }
            }
            return c0373Do5;
        } catch (Throwable unused14) {
            bitmap2 = null;
            bitmap3 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final Serializable d(String str, InterfaceC4174fU interfaceC4174fU) {
        C0581Fo2 c0581Fo2;
        SD0 sd0;
        ?? r4;
        if (interfaceC4174fU instanceof C0581Fo2) {
            c0581Fo2 = (C0581Fo2) interfaceC4174fU;
            int i = c0581Fo2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0581Fo2.U = i - Integer.MIN_VALUE;
            } else {
                c0581Fo2 = new C0581Fo2(this, interfaceC4174fU);
            }
        } else {
            c0581Fo2 = new C0581Fo2(this, interfaceC4174fU);
        }
        Object obj = c0581Fo2.S;
        XU xu = XU.O;
        int i2 = c0581Fo2.U;
        if (i2 == 0) {
            Gg3.i(obj);
            HashMap map = d;
            synchronized (map) {
                sd0 = (SD0) map.get(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
            }
            if (sd0 != null) {
                C0685Go2 c0685Go2 = new C0685Go2(sd0, null);
                c0581Fo2.R = str;
                c0581Fo2.U = 1;
                if (AbstractC6885pb3.q(4000L, c0685Go2, c0581Fo2) == xu) {
                    return xu;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c0581Fo2.R;
            Gg3.i(obj);
        }
        UM1 um1 = c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (um1) {
            Iterator it = um1.c.values().iterator();
            while (it.hasNext()) {
                long j = ((C0165Bo2) it.next()).b;
                if (Boolean.valueOf(jCurrentTimeMillis - j > um1.b || j > jCurrentTimeMillis).booleanValue()) {
                    it.remove();
                }
            }
            C0165Bo2 c0165Bo2 = (C0165Bo2) um1.c.remove(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT));
            r4 = c0165Bo2 != null ? c0165Bo2.a : 0;
        }
        return r4;
    }
}
