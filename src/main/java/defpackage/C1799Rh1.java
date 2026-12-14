package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* JADX INFO: renamed from: Rh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1799Rh1 implements InterfaceC1002Jq, EN, OU, InterfaceC9046xf1, InterfaceC1641Pu, KM1 {
    public static volatile String V = "";
    public static volatile long W;
    public static volatile C6405no a0;
    public static int b0;
    public final /* synthetic */ int O;
    public static final C1799Rh1 P = new C1799Rh1(1);
    public static final C1799Rh1 Q = new C1799Rh1(2);
    public static final C1799Rh1 R = new C1799Rh1(4);
    public static final C1799Rh1 S = new C1799Rh1(6);
    public static final C1799Rh1 T = new C1799Rh1(7);
    public static final C1799Rh1 U = new C1799Rh1(8);
    public static final long[] X = {400, 1200};
    public static final /* synthetic */ C1799Rh1 Y = new C1799Rh1(9);
    public static final C1799Rh1 Z = new C1799Rh1(10);
    public static final /* synthetic */ C1799Rh1 c0 = new C1799Rh1(11);
    public static final C1799Rh1 d0 = new C1799Rh1(15);
    public static final /* synthetic */ C1799Rh1 e0 = new C1799Rh1(17);

    public /* synthetic */ C1799Rh1(int i) {
        this.O = i;
    }

    public static boolean A(Context context) {
        return w(System.currentTimeMillis(), context) >= 6;
    }

    public static C2175Ux1 B() {
        float f = AbstractC2184Uz2.b;
        return new C2175Ux1(f, AbstractC2184Uz2.d, f, 0);
    }

    public static void C(String str) {
        C8951xJ c8951xJ = C8951xJ.a;
        synchronized (c8951xJ) {
            c8951xJ.a(EnumC8415vJ.P, str, DG.a0);
            C8951xJ.b();
        }
    }

    public static void D(String str) {
        C8951xJ c8951xJ = C8951xJ.a;
        synchronized (c8951xJ) {
            c8951xJ.a(EnumC8415vJ.O, str, DG.b0);
            C8951xJ.b();
        }
    }

    public static int E(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_restart_guard", 0);
            if (sharedPreferences.getLong("day", -1L) == jCurrentTimeMillis / 86400000) {
                return sharedPreferences.getInt("day_count", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String F(WL0 wl0) {
        if (wl0 instanceof ML0) {
            ML0 ml0 = (ML0) wl0;
            StringBuilder sbA = AbstractC2868ab2.a(ml0.a, "ok granted=", " left=");
            sbA.append(ml0.b);
            sbA.append(" renew=");
            sbA.append(ml0.c);
            return sbA.toString();
        }
        if (wl0 instanceof TL0) {
            return AbstractC6079mb1.d(((TL0) wl0).a, "unlimited recheck=");
        }
        if (wl0 instanceof NL0) {
            return "banned";
        }
        if (wl0 instanceof SL0) {
            return "trial_off";
        }
        if (wl0 instanceof PL0) {
            return "quota_exhausted";
        }
        if (wl0 instanceof UL0) {
            return "unreachable";
        }
        if (wl0 instanceof OL0) {
            return "rate_limited";
        }
        if (wl0 instanceof RL0) {
            return "server_fault";
        }
        if (wl0 instanceof QL0) {
            return "need_proof";
        }
        if (wl0 instanceof VL0) {
            return "untrusted";
        }
        throw new C6288nN();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(Object obj, C5230jQ1 c5230jQ1, InterfaceC4414gN interfaceC4414gN, Object obj2) {
        synchronized (obj) {
            c5230jQ1.O--;
            if (!((C5181jE0) interfaceC4414gN).h0()) {
                if (obj2 != null) {
                    ((C4682hN) interfaceC4414gN).j0(obj2);
                } else if (c5230jQ1.O == 0) {
                    ((C4682hN) interfaceC4414gN).j0(null);
                }
            }
        }
    }

    public static final float[] b() {
        float[] fArr = C5844li.s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[91];
        C5844li.s = fArr2;
        return fArr2;
    }

    public static A03 e(C4499gg2 c4499gg2, int i, Integer num) {
        int i2;
        boolean z;
        Integer num2;
        int i3;
        int i4;
        LinkedHashSet linkedHashSet;
        int i5;
        Integer num3;
        ArrayList arrayList;
        int i6;
        int i7;
        LinkedHashSet linkedHashSet2;
        int i8;
        if (c4499gg2.b()) {
            return new C3428cg2(1);
        }
        if (1 > i || i >= 7) {
            return new C3428cg2(2);
        }
        if (num != null && num.intValue() != c4499gg2.c) {
            return new C3428cg2(3);
        }
        List list = c4499gg2.b;
        int i9 = c4499gg2.c;
        int iIntValue = ((Number) list.get(i9)).intValue();
        int iD = c4499gg2.d(i9);
        int i10 = c4499gg2.d;
        if (i == 6 && i10 == 2) {
            return new C3161bg2(new C7739sm2(i9, i, iIntValue, iIntValue, iIntValue, 1, 3, false, false, C4499gg2.a(c4499gg2, null, iD, 0, null, null, 115)));
        }
        int i11 = iIntValue + i;
        if (i11 > 100) {
            z = i == 6;
            if (z) {
                i6 = i10 + 1;
                num3 = null;
                linkedHashSet2 = null;
                arrayList = null;
                i7 = 0;
                i8 = 119;
            } else {
                num3 = null;
                arrayList = null;
                i6 = 0;
                i7 = iD;
                linkedHashSet2 = null;
                i8 = 115;
            }
            return new C3161bg2(new C7739sm2(i9, i, iIntValue, iIntValue, iIntValue, 1, 2, z, false, C4499gg2.a(c4499gg2, arrayList, i7, i6, num3, linkedHashSet2, i8)));
        }
        C1892Se2 c1892Se2 = c4499gg2.f;
        boolean zContainsKey = c1892Se2.a.containsKey(Integer.valueOf(i11));
        TreeMap treeMap = c1892Se2.b;
        if (zContainsKey) {
            i2 = 2;
        } else {
            i2 = treeMap.containsKey(Integer.valueOf(i11)) ? 3 : 1;
        }
        Integer num4 = (Integer) c1892Se2.a.get(Integer.valueOf(i11));
        int iIntValue2 = (num4 == null && (num4 = (Integer) treeMap.get(Integer.valueOf(i11))) == null) ? i11 : num4.intValue();
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.set(i9, Integer.valueOf(iIntValue2));
        if (iIntValue2 == 100) {
            return new C3161bg2(new C7739sm2(i9, i, iIntValue, i11, iIntValue2, i2, 1, false, true, C4499gg2.a(c4499gg2, arrayList2, iD, 0, Integer.valueOf(i9), null, 97)));
        }
        z = i == 6;
        if (z) {
            i3 = i10 + 1;
            num2 = null;
            linkedHashSet = null;
            i4 = 0;
            i5 = 117;
        } else {
            num2 = null;
            i3 = 0;
            i4 = iD;
            linkedHashSet = null;
            i5 = 113;
        }
        return new C3161bg2(new C7739sm2(i9, i, iIntValue, i11, iIntValue2, i2, 1, z, false, C4499gg2.a(c4499gg2, arrayList2, i4, i3, num2, linkedHashSet, i5)));
    }

    public static int i(float f, int i, byte[] bArr) {
        if ((i & 2) != 0) {
            f = -45.0f;
        }
        int iMin = Math.min(bArr.length / 320, 150);
        double dPow = Math.pow(10.0d, ((double) f) / 10.0d) * 32768.0d * 32768.0d;
        int i2 = 1;
        if (1 > iMin) {
            return 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int length = bArr.length - (i2 * 320);
            int i5 = length + 320;
            double d = 0.0d;
            while (length < i5) {
                short s = (short) ((bArr[length + 1] << 8) | (bArr[length] & 255));
                d += (double) (s * s);
                length += 2;
            }
            if (d / ((double) 160) < dPow) {
                i3 += 10;
                if (i3 > 250) {
                    break;
                }
            } else {
                i4 = i2 * 10;
                i3 = 0;
            }
            if (i2 == iMin) {
                break;
            }
            i2++;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 A[LOOP:0: B:19:0x003a->B:21:0x0047, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #5 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x001d, B:11:0x002e, B:19:0x003a, B:22:0x0049, B:25:0x005a, B:28:0x0060, B:42:0x0085, B:51:0x0094, B:53:0x00af, B:47:0x008c, B:48:0x008f, B:58:0x00b6, B:59:0x00b9, B:16:0x0035, B:17:0x0038, B:10:0x002b, B:24:0x004f, B:14:0x0033, B:56:0x00b4, B:31:0x0067, B:45:0x008a), top: B:78:0x0001, inners: #0, #1, #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[Catch: all -> 0x001a, TryCatch #5 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x001d, B:11:0x002e, B:19:0x003a, B:22:0x0049, B:25:0x005a, B:28:0x0060, B:42:0x0085, B:51:0x0094, B:53:0x00af, B:47:0x008c, B:48:0x008f, B:58:0x00b6, B:59:0x00b9, B:16:0x0035, B:17:0x0038, B:10:0x002b, B:24:0x004f, B:14:0x0033, B:56:0x00b4, B:31:0x0067, B:45:0x008a), top: B:78:0x0001, inners: #0, #1, #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00af A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #5 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x001d, B:11:0x002e, B:19:0x003a, B:22:0x0049, B:25:0x005a, B:28:0x0060, B:42:0x0085, B:51:0x0094, B:53:0x00af, B:47:0x008c, B:48:0x008f, B:58:0x00b6, B:59:0x00b9, B:16:0x0035, B:17:0x0038, B:10:0x002b, B:24:0x004f, B:14:0x0033, B:56:0x00b4, B:31:0x0067, B:45:0x008a), top: B:78:0x0001, inners: #0, #1, #2, #3, #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0049 A[EDGE_INSN: B:81:0x0049->B:22:0x0049 BREAK  A[LOOP:0: B:19:0x003a->B:21:0x0047], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v12, types: [ia0] */
    public static Bitmap j(Context context, Uri uri, final int i) {
        Object nu1;
        int i2;
        int i3;
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeStream;
        InputStream inputStreamOpenInputStream2;
        int i4;
        int attributeInt;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (Build.VERSION.SDK_INT < 28) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream3 = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream3 == null) {
                    i2 = 1;
                    while (true) {
                        i3 = i2 * 2;
                        if (Math.max(options.outWidth, options.outHeight) / i3 >= i) {
                            break;
                            break;
                        }
                        i2 = i3;
                    }
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i2;
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        if (bitmapDecodeStream == null) {
                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                            i4 = 0;
                            if (inputStreamOpenInputStream2 != null) {
                                attributeInt = new ExifInterface(inputStreamOpenInputStream2).getAttributeInt("Orientation", 1);
                                if (attributeInt != 3) {
                                    i4 = 180;
                                } else if (attributeInt != 6) {
                                    i4 = 90;
                                } else if (attributeInt == 8) {
                                    i4 = 270;
                                }
                                AbstractC8254uh3.a(inputStreamOpenInputStream2, null);
                            }
                            if (i4 == 0) {
                                nu1 = bitmapDecodeStream;
                            } else {
                                int width = bitmapDecodeStream.getWidth();
                                int height = bitmapDecodeStream.getHeight();
                                Matrix matrix = new Matrix();
                                matrix.postRotate(i4);
                                nu1 = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width, height, matrix, true);
                                if (nu1 != bitmapDecodeStream) {
                                    bitmapDecodeStream.recycle();
                                }
                            }
                        }
                    }
                    return null;
                }
                try {
                    BitmapFactory.decodeStream(inputStreamOpenInputStream3, null, options);
                    AbstractC8254uh3.a(inputStreamOpenInputStream3, null);
                    i2 = 1;
                    while (true) {
                        i3 = i2 * 2;
                        if (Math.max(options.outWidth, options.outHeight) / i3 >= i) {
                            break;
                        }
                        i2 = i3;
                    }
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            BitmapFactory.Options options3 = new BitmapFactory.Options();
                            options3.inSampleSize = i2;
                            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options3);
                            AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                            if (bitmapDecodeStream == null) {
                                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                i4 = 0;
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        attributeInt = new ExifInterface(inputStreamOpenInputStream2).getAttributeInt("Orientation", 1);
                                        if (attributeInt != 3) {
                                            i4 = 180;
                                        } else if (attributeInt != 6) {
                                            i4 = 90;
                                        } else if (attributeInt == 8) {
                                            i4 = 270;
                                        }
                                        AbstractC8254uh3.a(inputStreamOpenInputStream2, null);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            AbstractC8254uh3.a(inputStreamOpenInputStream2, th);
                                            throw th2;
                                        }
                                    }
                                }
                                if (i4 == 0) {
                                    nu1 = bitmapDecodeStream;
                                } else {
                                    int width2 = bitmapDecodeStream.getWidth();
                                    int height2 = bitmapDecodeStream.getHeight();
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(i4);
                                    nu1 = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, width2, height2, matrix2, true);
                                    if (nu1 != bitmapDecodeStream) {
                                        bitmapDecodeStream.recycle();
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC8254uh3.a(inputStreamOpenInputStream, th3);
                                throw th4;
                            }
                        }
                    }
                    return null;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream3, th5);
                        throw th6;
                    }
                }
            }
            nu1 = ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver, uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: ia0
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    int i5 = i;
                    imageDecoder.setAllocator(1);
                    int width3 = imageInfo.getSize().getWidth();
                    int height3 = imageInfo.getSize().getHeight();
                    float fMin = Math.min(1.0f, i5 / Math.max(width3, height3));
                    if (fMin < 1.0f) {
                        int i6 = (int) (width3 * fMin);
                        if (i6 < 1) {
                            i6 = 1;
                        }
                        int i7 = (int) (height3 * fMin);
                        imageDecoder.setTargetSize(i6, i7 >= 1 ? i7 : 1);
                    }
                }
            });
        } catch (Throwable th7) {
            nu1 = new NU1(th7);
        }
        return (Bitmap) (nu1 instanceof NU1 ? null : nu1);
    }

    public static short[] k(byte[] bArr) {
        if (bArr.length < 44) {
            return null;
        }
        Charset charset = SD.b;
        if (new String(bArr, 0, 4, charset).equals("RIFF") && new String(bArr, 8, 4, charset).equals("WAVE")) {
            int i = 12;
            int i2 = -1;
            int i3 = 1;
            int i4 = 16;
            int iMin = 0;
            while (true) {
                int i5 = i + 8;
                if (i5 > bArr.length) {
                    break;
                }
                String str = new String(bArr, i, 4, SD.b);
                int i6 = (bArr[i + 4] & 255) | ((bArr[i + 5] & 255) << 8) | ((bArr[i + 6] & 255) << 16) | ((bArr[i + 7] & 255) << 24);
                if (str.equals("fmt ")) {
                    i3 = ((bArr[i + 11] & 255) << 8) | (bArr[i + 10] & 255);
                    i4 = (bArr[i + 22] & 255) | ((bArr[i + 23] & 255) << 8);
                } else if (str.equals("data")) {
                    iMin = Math.min(i6, bArr.length - i5);
                    i2 = i5;
                }
                if (i2 >= 0) {
                    break;
                }
                i = (i6 & 1) + i5 + i6;
            }
            if (i2 >= 0 && i4 == 16) {
                int i7 = iMin / 2;
                short[] sArr = new short[i7];
                for (int i8 = 0; i8 < i7; i8++) {
                    int i9 = (i8 * 2) + i2;
                    sArr[i8] = (short) ((bArr[i9 + 1] << 8) | (bArr[i9] & 255));
                }
                if (i3 <= 1) {
                    return sArr;
                }
                int i10 = i7 / i3;
                short[] sArr2 = new short[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    sArr2[i11] = sArr[i11 * i3];
                }
                return sArr2;
            }
        }
        return null;
    }

    public static C0991Jn0 l(String str, String str2) {
        Object next;
        C0991Jn0 c0991Jn0 = new C0991Jn0(200, 0);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            Iterator it = EnumC0783Hn0.U.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((EnumC0783Hn0) next).O != cCharAt);
            EnumC0783Hn0 enumC0783Hn0 = (EnumC0783Hn0) next;
            if (enumC0783Hn0 != null) {
                C8791wi c8791wi = (C8791wi) c0991Jn0.Q;
                c8791wi.h(enumC0783Hn0);
                while (c8791wi.Q > c0991Jn0.P) {
                    c8791wi.o();
                }
                if (enumC0783Hn0 == EnumC0783Hn0.TIE && (!AbstractC8011tn2.o(""))) {
                    c0991Jn0.R = "";
                }
            }
        }
        c0991Jn0.R = str2;
        return c0991Jn0;
    }

    public static byte[] m(short[] sArr) {
        int length = sArr.length * 2;
        byte[] bArr = new byte[length + 44];
        v(0, "RIFF", bArr);
        u(bArr, 4, length + 36);
        v(8, "WAVE", bArr);
        v(12, "fmt ", bArr);
        u(bArr, 16, 16);
        t(bArr, 20, 1);
        t(bArr, 22, 1);
        u(bArr, 24, 16000);
        u(bArr, 28, 32000);
        t(bArr, 32, 2);
        t(bArr, 34, 16);
        v(36, "data", bArr);
        u(bArr, 40, length);
        int length2 = sArr.length;
        for (int i = 0; i < length2; i++) {
            short s = sArr[i];
            int i2 = i * 2;
            bArr[i2 + 44] = (byte) (s & 255);
            bArr[i2 + 45] = (byte) ((s >> 8) & 255);
        }
        return bArr;
    }

    public static byte[] r(Bitmap bitmap, int i, int i2) {
        Object nu1;
        if ((i2 & 2) != 0) {
            i = 720;
        }
        try {
            float fMin = Math.min(1.0f, i / Math.max(bitmap.getWidth(), bitmap.getHeight()));
            Bitmap bitmapCreateScaledBitmap = fMin < 1.0f ? Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true) : bitmap;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 82, byteArrayOutputStream);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            nu1 = byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (byte[]) nu1;
    }

    public static void t(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) 0;
    }

    public static void u(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
    }

    public static void v(int i, String str, byte[] bArr) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i + i2] = (byte) str.charAt(i2);
        }
    }

    public static int w(long j, Context context) {
        try {
            String string = context.getApplicationContext().getSharedPreferences("maya_restart_guard", 0).getString("creates", null);
            if (string == null) {
                string = "";
            }
            List listD0 = AbstractC5868ln2.d0(string, new char[]{','}, 0, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0((String) it.next()).toString());
                if (lK != null) {
                    arrayList.add(lK);
                }
            }
            if (arrayList.isEmpty()) {
                return 0;
            }
            Iterator it2 = arrayList.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (j - ((Number) it2.next()).longValue() < 3600000 && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            return i;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static C3696dg2 x(int i, List list) {
        C1892Se2 c1892Se2 = C1892Se2.c;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        C4499gg2 c4499gg2 = new C4499gg2(i, arrayList, 0, 0, null, c1892Se2, V50.O);
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A03 a03E = e(c4499gg2, ((Number) it.next()).intValue(), null);
            C3161bg2 c3161bg2 = a03E instanceof C3161bg2 ? (C3161bg2) a03E : null;
            if (c3161bg2 == null) {
                return new C3696dg2(c4499gg2, arrayList2, false);
            }
            C7739sm2 c7739sm2 = c3161bg2.b;
            arrayList2.add(c7739sm2);
            c4499gg2 = c7739sm2.j;
        }
        return new C3696dg2(c4499gg2, arrayList2, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public Object c(InterfaceC4174fU interfaceC4174fU, Context context, String str) throws JSONException {
        IL0 il0;
        C1799Rh1 c1799Rh1;
        long j;
        int i;
        int i2;
        int i3;
        Context context2 = context;
        char c = 3;
        char c2 = 1;
        if (interfaceC4174fU instanceof IL0) {
            il0 = (IL0) interfaceC4174fU;
            int i4 = il0.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                il0.W = i4 - Integer.MIN_VALUE;
            } else {
                il0 = new IL0(this, interfaceC4174fU);
            }
        } else {
            il0 = new IL0(this, interfaceC4174fU);
        }
        Object objD = il0.U;
        XU xu = XU.O;
        int i5 = il0.W;
        if (i5 == 0) {
            Gg3.i(objD);
            long jIncrementAndGet = LL0.c.incrementAndGet();
            il0.R = this;
            il0.S = context2;
            il0.T = jIncrementAndGet;
            il0.W = 1;
            objD = d(il0, context2, str);
            if (objD == xu) {
                return xu;
            }
            c1799Rh1 = this;
            j = jIncrementAndGet;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = il0.T;
            context2 = il0.S;
            c1799Rh1 = il0.R;
            Gg3.i(objD);
        }
        WL0 wl0 = (WL0) objD;
        AtomicLong atomicLong = LL0.c;
        int[] iArr = C4103fC0.a;
        long jA = C4103fC0.a(context2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (LL0.d) {
            try {
                if (wl0 instanceof TL0) {
                    i = 1;
                } else {
                    if (wl0 instanceof ML0 ? true : wl0 instanceof PL0 ? true : wl0 instanceof SL0 ? true : wl0 instanceof NL0 ? true : wl0 instanceof VL0 ? true : wl0 instanceof QL0) {
                        i = 2;
                    } else {
                        if (!(wl0 instanceof UL0 ? true : wl0 instanceof OL0 ? true : wl0 instanceof RL0)) {
                            throw new C6288nN();
                        }
                        i = 3;
                    }
                }
                int iC = AbstractC0094Ax.C(i);
                if (iC == 0 || iC == 1) {
                    if (j >= LL0.e || (wl0 instanceof NL0)) {
                        LL0.e = Math.max(LL0.e, j);
                        LL0.g = 0;
                        if (!(wl0 instanceof TL0) || jA == 0 || jCurrentTimeMillis <= 0) {
                            LL0.a = 0L;
                            c2 = 5;
                            if (wl0 instanceof TL0) {
                                i2 = 2;
                            } else if (wl0 instanceof NL0) {
                                i2 = 5;
                            } else {
                                i2 = wl0 instanceof VL0 ? 6 : 4;
                            }
                            LL0.f = i2;
                            if (!(wl0 instanceof TL0)) {
                                c = 2;
                            }
                        } else {
                            LL0.a = jCurrentTimeMillis ^ jA;
                            LL0.b = ((TL0) wl0).a;
                            LL0.f = 1;
                        }
                        c = c2;
                    } else {
                        c = 4;
                    }
                } else {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    if (j >= LL0.e) {
                        if (wl0 instanceof OL0) {
                            i3 = 8;
                        } else {
                            i3 = wl0 instanceof RL0 ? 9 : 7;
                        }
                        LL0.g = i3;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c == 4) {
            File file = AbstractC3806e6.a;
            c1799Rh1.getClass();
            AbstractC0094Ax.v("LEASE older answer ignored (", F(wl0), ")");
        }
        return wl0;
    }

    @Override // defpackage.InterfaceC1641Pu
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object d(InterfaceC4174fU interfaceC4174fU, Context context, String str) throws JSONException {
        JL0 jl0;
        Object nu1;
        Context context2;
        String str2;
        C1799Rh1 c1799Rh1;
        String str3;
        String str4;
        String str5;
        WL0 wl0;
        if (interfaceC4174fU instanceof JL0) {
            jl0 = (JL0) interfaceC4174fU;
            int i = jl0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jl0.Y = i - Integer.MIN_VALUE;
            } else {
                jl0 = new JL0(this, interfaceC4174fU);
            }
        } else {
            jl0 = new JL0(this, interfaceC4174fU);
        }
        JL0 jl1 = jl0;
        Object objF = jl1.W;
        XU xu = XU.O;
        int i2 = jl1.Y;
        WL0 wl1 = RL0.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                String str6 = jl1.V;
                String str7 = jl1.U;
                str2 = jl1.T;
                context2 = (Context) jl1.S;
                C1799Rh1 c1799Rh2 = jl1.R;
                Gg3.i(objF);
                str3 = str6;
                str4 = str7;
                c1799Rh1 = c1799Rh2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = (String) jl1.S;
                c1799Rh1 = jl1.R;
                Gg3.i(objF);
            }
            wl0 = (WL0) objF;
            if (!(wl0 instanceof QL0)) {
                wl1 = wl0;
            }
            str2 = str5;
            File file = AbstractC3806e6.a;
            c1799Rh1.getClass();
            String strF = F(wl1);
            if (str2.length() <= 0) {
                z = false;
            }
            AbstractC3806e6.c("LEASE " + strF + " proof=" + z);
            return wl1;
        }
        Gg3.i(objF);
        String strD = AbstractC7291r63.d("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==");
        if (strD.length() == 0) {
            return UL0.a;
        }
        try {
            nu1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str8 = (String) nu1;
        if (str8 == null) {
            str8 = "";
        }
        if (str8.length() == 0 || str8.equals("unknown")) {
            return VL0.a;
        }
        boolean z2 = str.length() > 0;
        jl1.R = this;
        jl1.S = context;
        jl1.T = str;
        jl1.U = strD;
        jl1.V = str8;
        jl1.Y = 1;
        Object objF2 = f(context, str8, strD, str, z2, false, jl1);
        if (objF2 == xu) {
            return xu;
        }
        context2 = context;
        str2 = str;
        c1799Rh1 = this;
        str3 = str8;
        objF = objF2;
        str4 = strD;
        WL0 wl2 = (WL0) objF;
        if (str2.length() <= 0 || !((wl2 instanceof QL0) || (wl2 instanceof ML0))) {
            z = true;
            if (!(wl2 instanceof QL0)) {
                wl1 = wl2;
            }
        } else {
            jl1.R = c1799Rh1;
            jl1.S = str2;
            jl1.T = null;
            jl1.U = null;
            jl1.V = null;
            jl1.Y = 2;
            objF = c1799Rh1.f(context2, str3, str4, str2, false, true, jl1);
            if (objF == xu) {
                return xu;
            }
            str5 = str2;
            wl0 = (WL0) objF;
            if (!(wl0 instanceof QL0)) {
                wl1 = wl0;
            }
            str2 = str5;
        }
        File file2 = AbstractC3806e6.a;
        c1799Rh1.getClass();
        String strF2 = F(wl1);
        if (str2.length() <= 0) {
            z = false;
        }
        AbstractC3806e6.c("LEASE " + strF2 + " proof=" + z);
        return wl1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:112:0x0302  */
    /* JADX WARN: Code duplicated, block: B:114:0x030c  */
    /* JADX WARN: Code duplicated, block: B:115:0x030f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0332  */
    /* JADX WARN: Code duplicated, block: B:120:0x033b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0341  */
    /* JADX WARN: Code duplicated, block: B:124:0x0349  */
    /* JADX WARN: Code duplicated, block: B:127:0x0352  */
    /* JADX WARN: Code duplicated, block: B:128:0x0355  */
    /* JADX WARN: Code duplicated, block: B:130:0x035d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0360  */
    /* JADX WARN: Code duplicated, block: B:133:0x0366  */
    /* JADX WARN: Code duplicated, block: B:137:0x0373  */
    /* JADX WARN: Code duplicated, block: B:139:0x0377  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:145:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:147:0x03be  */
    /* JADX WARN: Code duplicated, block: B:155:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0096  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x012e A[LOOP:2: B:43:0x012c->B:44:0x012e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x018e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x018f  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01da  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0212  */
    /* JADX WARN: Code duplicated, block: B:78:0x0216  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x021d  */
    /* JADX WARN: Code duplicated, block: B:88:0x024f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0254  */
    /* JADX WARN: Code duplicated, block: B:92:0x0259  */
    /* JADX WARN: Code duplicated, block: B:94:0x0269  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:145:0x03ae -> B:146:0x03b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object f(android.content.Context r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, boolean r42, boolean r43, defpackage.InterfaceC4174fU r44) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1799Rh1.f(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC9046xf1
    public void g(MenuC3957ef1 menuC3957ef1, boolean z) {
    }

    @Override // defpackage.KM1
    public Object get() {
        return new ExecutorC1418Nq0(Executors.newSingleThreadExecutor());
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case 6:
                return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(DG2.class, Executor.class)));
            default:
                return new C7191qj1(c8890x5.e(C3345cN1.a(AbstractC6923pj1.class)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object n(WU wu, long j, C6658ok0 c6658ok0, C6658ok0 c6658ok1, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9629zq0 c9629zq0;
        C4682hN c4682hNA;
        Object obj;
        WU wu2;
        C5230jQ1 c5230jQ1;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        if (interfaceC4174fU instanceof C9629zq0) {
            c9629zq0 = (C9629zq0) interfaceC4174fU;
            int i = c9629zq0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9629zq0.Y = i - Integer.MIN_VALUE;
            } else {
                c9629zq0 = new C9629zq0(this, interfaceC4174fU);
            }
        } else {
            c9629zq0 = new C9629zq0(this, interfaceC4174fU);
        }
        Object objA = c9629zq0.W;
        XU xu = XU.O;
        int i2 = c9629zq0.Y;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                c5230jQ1 = c9629zq0.V;
                obj = c9629zq0.U;
                c4682hNA = c9629zq0.T;
                interfaceC0139Bi0 = c9629zq0.S;
                wu2 = c9629zq0.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        c4682hNA = Th3.a();
        obj = new Object();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        c5230jQ2.O = 1;
        AbstractC5030if3.f(wu, null, 0, new C0171Bq0(c6658ok0, obj, c5230jQ2, c4682hNA, null), 3);
        C0067Aq0 c0067Aq0 = new C0067Aq0(c4682hNA, null);
        c9629zq0.R = wu;
        c9629zq0.S = c6658ok1;
        c9629zq0.T = c4682hNA;
        c9629zq0.U = obj;
        c9629zq0.V = c5230jQ2;
        c9629zq0.Y = 1;
        Object objQ = AbstractC6885pb3.q(j, c0067Aq0, c9629zq0);
        if (objQ == xu) {
            return xu;
        }
        wu2 = wu;
        c5230jQ1 = c5230jQ2;
        objA = objQ;
        interfaceC0139Bi0 = c6658ok1;
        if (objA != null) {
            return objA;
        }
        synchronized (obj) {
            if (c4682hNA.h0()) {
                z = false;
            } else {
                c5230jQ1.O++;
            }
        }
        if (z) {
            AbstractC5030if3.f(wu2, null, 0, new C0171Bq0(interfaceC0139Bi0, obj, c5230jQ1, c4682hNA, null), 3);
        }
        c9629zq0.R = null;
        c9629zq0.S = null;
        c9629zq0.T = null;
        c9629zq0.U = null;
        c9629zq0.V = null;
        c9629zq0.Y = 2;
        objA = c4682hNA.A(c9629zq0);
        return objA == xu ? xu : objA;
    }

    public C2017Tk o(Context context) {
        C2017Tk c2017Tk = C2017Tk.c;
        if (c2017Tk == null) {
            synchronized (this) {
                c2017Tk = C2017Tk.c;
                if (c2017Tk == null) {
                    c2017Tk = new C2017Tk(context);
                    C2017Tk.c = c2017Tk;
                }
            }
        }
        return c2017Tk;
    }

    public C6405no p(Context context) {
        C6405no c6405no = a0;
        if (c6405no == null) {
            synchronized (this) {
                c6405no = a0;
                if (c6405no == null) {
                    int i = 0;
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("noise_habit", 0);
                    int i2 = sharedPreferences.getInt("foreign", 0);
                    int i3 = sharedPreferences.getInt("total", 0);
                    c6405no = new C6405no();
                    c6405no.a = i2 < 0 ? 0 : i2;
                    if (i2 >= 0) {
                        i = i2;
                    }
                    if (i3 < i) {
                        i3 = i;
                    }
                    c6405no.b = i3;
                    a0 = c6405no;
                }
            }
        }
        return c6405no;
    }

    public TR q(Context context) {
        TR tr = TR.g;
        if (tr == null) {
            synchronized (this) {
                tr = TR.g;
                if (tr == null) {
                    Context applicationContext = context.getApplicationContext();
                    tr = new TR();
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    tr.b = applicationContext2;
                    tr.c = new File(applicationContext2.getFilesDir(), "intimacy_consent.json");
                    tr.d = new Object();
                    TR.g = tr;
                }
            }
        }
        return tr;
    }

    public void s(Context context, int i) {
        boolean z;
        boolean z2 = true;
        if (i == 1) {
            return;
        }
        C6405no c6405noP = p(context);
        synchronized (c6405noP) {
            if (i == 1) {
                z = false;
            } else {
                try {
                    boolean zA = c6405noP.a();
                    int i2 = c6405noP.b + 1;
                    c6405noP.b = i2;
                    if (i == 3) {
                        c6405noP.a++;
                    }
                    if (i2 >= 80) {
                        c6405noP.b = i2 / 2;
                        c6405noP.a /= 2;
                    }
                    z = c6405noP.a() != zA;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("NOISE habit open=" + c6405noP.a() + " foreign=" + c6405noP.a + " of=" + c6405noP.b);
        }
        synchronized (this) {
            int i3 = b0 + 1;
            b0 = i3;
            if (z || i3 >= 5) {
                b0 = 0;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            AbstractC0094Ax.d(0, context, "noise_habit").putInt("foreign", c6405noP.a).putInt("total", c6405noP.b).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0098 -> B:29:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object y(android.content.Context r10, defpackage.InterfaceC4174fU r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.IC
            if (r0 == 0) goto L13
            r0 = r11
            IC r0 = (defpackage.IC) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            IC r0 = new IC
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            java.lang.String r3 = "carrom"
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            int r10 = r0.T
            int r2 = r0.S
            rE0 r5 = r0.R
            defpackage.Gg3.i(r11)
            goto L9b
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            defpackage.Gg3.i(r11)
            Yl2 r11 = defpackage.C4098fB.u
            java.lang.Object r2 = r11.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5 = 0
            r11.j(r5, r2)
            rE0 r11 = com.getmaya.android.MainActivity.n0
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L60
            java.lang.String r2 = com.getmaya.android.MainActivity.r0
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r3)
            if (r2 == 0) goto L60
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L60:
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L6d
            Yl2 r10 = com.getmaya.android.MainActivity.p0
            r10.getClass()
            r10.j(r5, r3)
            goto L81
        L6d:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L81
            java.lang.Class<com.getmaya.android.MainActivity> r5 = com.getmaya.android.MainActivity.class
            r2.<init>(r10, r5)     // Catch: java.lang.Throwable -> L81
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r2.addFlags(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "open_route"
            r2.putExtra(r5, r3)     // Catch: java.lang.Throwable -> L81
            r10.startActivity(r2)     // Catch: java.lang.Throwable -> L81
        L81:
            r10 = 30
            r2 = 0
            r5 = r11
            r8 = r2
            r2 = r10
            r10 = r8
        L88:
            if (r10 >= r2) goto Laf
            r0.R = r5
            r0.S = r2
            r0.T = r10
            r0.W = r4
            r6 = 100
            java.lang.Object r11 = defpackage.R03.b(r6, r0)
            if (r11 != r1) goto L9b
            return r1
        L9b:
            r5.getClass()
            boolean r11 = com.getmaya.android.MainActivity.o0
            if (r11 == 0) goto Lad
            java.lang.String r11 = com.getmaya.android.MainActivity.r0
            boolean r11 = defpackage.AbstractC2894ag3.b(r11, r3)
            if (r11 == 0) goto Lad
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        Lad:
            int r10 = r10 + r4
            goto L88
        Laf:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1799Rh1.y(android.content.Context, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC9046xf1
    public boolean z(MenuC3957ef1 menuC3957ef1) {
        return false;
    }

    public C1799Rh1(C7398rW2 c7398rW2) {
        this.O = 28;
        new CopyOnWriteArrayList();
    }
}
