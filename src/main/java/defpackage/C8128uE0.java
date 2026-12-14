package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: uE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8128uE0 implements OU, InterfaceC2247Vp1, KM1, EN, InterfaceC4601h40, FE2 {
    public static LZ1 b(Context context, String str) {
        byte[] bArrK;
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        if (AbstractC8011tn2.o(str)) {
            str = C0561Fj2.h.a();
        }
        C1185Lj2 c1185Lj2K = C0457Ej2.k(str);
        LZ1 lz1 = null;
        if (c1185Lj2K == null) {
            return null;
        }
        synchronized (LZ1.d) {
            LZ1 lz2 = (LZ1) LZ1.f.get(c1185Lj2K.a());
            if (lz2 != null) {
                return lz2;
            }
            if (LZ1.g.contains(c1185Lj2K.a())) {
                return null;
            }
            try {
                C2238Vn0 c2238Vn0 = C2238Vn0.a;
                File file = new File(C2238Vn0.l(context, c1185Lj2K.a()), "cohort.bin");
                if (file.isFile() && C2238Vn0.k(context, c1185Lj2K.a())) {
                    bArrK = AbstractC3946ed0.k(file);
                } else {
                    try {
                        InputStream inputStreamOpen = context.getAssets().open(c1185Lj2K.b);
                        try {
                            byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
                            AbstractC8254uh3.a(inputStreamOpen, null);
                            bArrK = bArrG;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(inputStreamOpen, th);
                                throw th2;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        c1185Lj2K.a();
                        return null;
                    }
                }
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrK).order(ByteOrder.LITTLE_ENDIAN);
                byte[] bArr = new byte[8];
                byteBufferOrder.get(bArr);
                if (!new String(bArr, SD.a).equals("MAYACOH1")) {
                    throw new IllegalArgumentException("bad cohort magic".toString());
                }
                int i = byteBufferOrder.getInt();
                int i2 = byteBufferOrder.getInt();
                if (1 > i || i >= 100001 || 1 > i2 || i2 >= 4097) {
                    throw new IllegalArgumentException(("bad cohort shape " + i + " x " + i2).toString());
                }
                float[][] fArr = new float[i][];
                for (int i3 = 0; i3 < i; i3++) {
                    fArr[i3] = new float[i2];
                }
                for (int i4 = 0; i4 < i; i4++) {
                    float[] fArr2 = fArr[i4];
                    for (int i5 = 0; i5 < i2; i5++) {
                        fArr2[i5] = byteBufferOrder.getFloat();
                    }
                    float f = 0.0f;
                    for (float f2 : fArr2) {
                        f += f2 * f2;
                    }
                    float fSqrt = (float) Math.sqrt(f);
                    if (fSqrt > 1.0E-9f) {
                        int length = fArr2.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            fArr2[i6] = fArr2[i6] / fSqrt;
                        }
                    }
                }
                c1185Lj2K.a();
                LZ1 lz3 = new LZ1(fArr, c1185Lj2K.c, c1185Lj2K.d);
                LZ1.f.put(c1185Lj2K.a(), lz3);
                lz1 = lz3;
                return lz1;
            } catch (Throwable unused2) {
                c1185Lj2K.a();
                LZ1.g.add(c1185Lj2K.a());
            }
        }
    }

    public static EnumC4104fC1 e(String str) {
        Object next;
        C5954m70 c5954m70 = EnumC4104fC1.W;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((EnumC4104fC1) next).O, str));
        EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) next;
        if (enumC4104fC1 != null) {
            return enumC4104fC1;
        }
        EnumC4104fC1 enumC4104fC2 = (EnumC4104fC1) EnumC4104fC1.Q.get(str);
        return enumC4104fC2 == null ? EnumC4104fC1.MAYA : enumC4104fC2;
    }

    public static EnumC8942xG2 f(String str) {
        String string;
        Object obj = null;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
            return null;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        C5954m70 c5954m70 = EnumC8942xG2.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            Object next = c2974b0K.next();
            if (AbstractC2894ag3.b(((EnumC8942xG2) next).O, string)) {
                obj = next;
                break;
            }
        }
        return (EnumC8942xG2) obj;
    }

    public static byte[] m(byte[] bArr, int i, int i2) {
        if (bArr.length < 4 || i == i2 || i <= 0 || i2 <= 0) {
            return bArr;
        }
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferWrap.order(byteOrder).asShortBuffer().get(sArr);
        int iMax = Math.max(1, (int) Math.round((((double) length) * ((double) i2)) / ((double) i)));
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(iMax * 2).order(byteOrder);
        double d = iMax > 1 ? ((double) (length - 1)) / ((double) (iMax - 1)) : 0.0d;
        for (int i3 = 0; i3 < iMax; i3++) {
            double d2 = ((double) i3) * d;
            int i4 = (int) d2;
            int i5 = length - 1;
            if (i4 > i5) {
                i4 = i5;
            }
            int i6 = i4 + 1;
            if (i6 <= i5) {
                i5 = i6;
            }
            double d3 = d2 - ((double) i4);
            byteBufferOrder.putShort((short) AbstractC9316yf3.i((int) Math.round((((double) sArr[i5]) * d3) + ((((double) 1) - d3) * ((double) sArr[i4]))), -32768, 32767));
        }
        return byteBufferOrder.array();
    }

    @Override // defpackage.InterfaceC4601h40
    public I30 a(Context context, String str, InterfaceC4333g40 interfaceC4333g40) {
        I30 i30 = new I30();
        int iD = interfaceC4333g40.d(context, str);
        i30.a = iD;
        if (iD != 0) {
            i30.c = -1;
        } else {
            int iE = interfaceC4333g40.e(context, str, true);
            i30.b = iE;
            if (iE != 0) {
                i30.c = 1;
            }
        }
        return i30;
    }

    @Override // defpackage.FE2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC2247Vp1
    public int c(int i) {
        return i;
    }

    @Override // defpackage.InterfaceC2247Vp1
    public int d(int i) {
        return i;
    }

    public VV0 g(Context context) {
        VV0 vv0 = VV0.l;
        if (vv0 == null) {
            synchronized (this) {
                vv0 = VV0.l;
                if (vv0 == null) {
                    vv0 = new VV0(context.getApplicationContext());
                    VV0.l = vv0;
                }
            }
        }
        return vv0;
    }

    @Override // defpackage.KM1
    public Object get() {
        return new KI2(0);
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return new I53((C5694l83) c8890x5.b(C5694l83.class), (C5155j80) c8890x5.b(C5155j80.class), (C4771hh1) c8890x5.b(C4771hh1.class));
    }

    public MH1 i(Context context) {
        MH1 mh1 = MH1.g;
        if (mh1 == null) {
            synchronized (this) {
                mh1 = MH1.g;
                if (mh1 == null) {
                    mh1 = new MH1(context.getApplicationContext(), 0);
                    MH1.g = mh1;
                }
            }
        }
        return mh1;
    }

    public NR1 j(Context context) {
        NR1 nr1 = NR1.f0;
        if (nr1 == null) {
            synchronized (this) {
                nr1 = NR1.f0;
                if (nr1 == null) {
                    nr1 = new NR1(context.getApplicationContext());
                    NR1.f0 = nr1;
                }
            }
        }
        return nr1;
    }

    public synchronized C2912ak2 k(Context context) {
        C0109Ba2 c0109Ba2;
        C2912ak2 c2912ak2 = C2912ak2.e;
        if (c2912ak2 != null) {
            return c2912ak2;
        }
        try {
            c0109Ba2 = new C0109Ba2(context);
        } catch (Throwable unused) {
            c0109Ba2 = null;
        }
        C2912ak2 c2912ak3 = new C2912ak2(c0109Ba2);
        C2912ak2.e = c2912ak3;
        return c2912ak3;
    }

    public C7398rW2 l(Context context) {
        C7398rW2 c7398rW2 = C7398rW2.Y;
        if (c7398rW2 == null) {
            synchronized (this) {
                c7398rW2 = C7398rW2.Y;
                if (c7398rW2 == null) {
                    c7398rW2 = new C7398rW2(context.getApplicationContext(), 4);
                    C7398rW2.Y = c7398rW2;
                }
            }
        }
        return c7398rW2;
    }
}
