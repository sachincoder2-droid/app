package defpackage;

import android.content.Context;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: mj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6119mj1 {
    public C5332jn2 A;
    public final LinkedBlockingQueue B;
    public final AtomicBoolean C;
    public Thread D;
    public C4766hg1 E;
    public volatile long F;
    public volatile EnumC6387nj1 G;
    public final Context a;
    public volatile C5048ij1 b;
    public final InterfaceC0555Fi0 c;
    public final InterfaceC0035Ai0 d;
    public final InterfaceC0035Ai0 e;
    public final InterfaceC0139Bi0 f;
    public final InterfaceC0139Bi0 g;
    public final C4636hB1 h;
    public final boolean i;
    public final InterfaceC0139Bi0 j;
    public final C7398rW2 k;
    public final C6648oi l;
    public final C5062in m;
    public final C1704Qj2 n;
    public final C4874i50 o;
    public final C7592sE0 p;
    public final C1563Pa1 q;
    public final C4089f9 r;
    public final C6666om0 s;
    public Xh3 t;
    public final C5441kC0 u;
    public final C6513oC0 v;
    public C8947xI w;
    public long x;
    public final AtomicBoolean y;
    public C9610zl1 z;

    public C6119mj1(Context context, C5048ij1 c5048ij1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, AbstractC3130ba1 abstractC3130ba1, InterfaceC0139Bi0 interfaceC0139Bi0, C4636hB1 c4636hB1, AbstractC3130ba1 abstractC3130ba2, int i) {
        boolean z = false;
        InterfaceC0139Bi0 interfaceC0139Bi1 = (i & 32) != 0 ? C1371Ne1.Z : abstractC3130ba1;
        c4636hB1 = (i & 128) != 0 ? AbstractC5033ig1.a : c4636hB1;
        boolean z2 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        InterfaceC0139Bi0 interfaceC0139Bi2 = (i & 512) != 0 ? C1371Ne1.a0 : abstractC3130ba2;
        this.a = context;
        this.b = c5048ij1;
        this.c = interfaceC0555Fi0;
        this.d = interfaceC0035Ai0;
        this.e = interfaceC0035Ai1;
        this.f = interfaceC0139Bi1;
        this.g = interfaceC0139Bi0;
        this.h = c4636hB1;
        this.i = z2;
        this.j = interfaceC0139Bi2;
        this.k = C7398rW2.V.n(context);
        C6648oi c6648oi = new C6648oi(4);
        c6648oi.P = 0.003f;
        this.l = c6648oi;
        this.m = new C5062in(1);
        this.n = new C1704Qj2(0);
        this.o = new C4874i50(2);
        C7592sE0 c7592sE0 = new C7592sE0();
        NQ1 nq1 = NQ1.SOLO;
        this.p = c7592sE0;
        U42 u42 = this.b.a;
        C1563Pa1 c1563Pa1 = new C1563Pa1(8, z);
        c1563Pa1.P = u42;
        this.q = c1563Pa1;
        this.r = new C4089f9();
        C1211Lq0 c1211Lq0 = new C1211Lq0();
        C6666om0 c6666om0 = new C6666om0(22, z);
        c6666om0.P = c1211Lq0;
        this.s = c6666om0;
        float fMax = Math.max(1.0f, this.b.b * 0.6f);
        C5441kC0 c5441kC0 = new C5441kC0();
        c5441kC0.a = fMax;
        this.u = c5441kC0;
        this.v = new C6513oC0(new C5851lj1(this, 0));
        this.y = new AtomicBoolean(false);
        this.B = new LinkedBlockingQueue();
        this.C = new AtomicBoolean(false);
        this.G = EnumC6387nj1.O;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0316  */
    /* JADX WARN: Code duplicated, block: B:148:0x0332  */
    /* JADX WARN: Code duplicated, block: B:229:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:231:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x0504 A[LOOP:6: B:232:0x0502->B:233:0x0504, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:236:0x051c A[LOOP:7: B:235:0x051a->B:236:0x051c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x052d  */
    /* JADX WARN: Code duplicated, block: B:241:0x053d A[LOOP:8: B:239:0x0539->B:241:0x053d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:244:0x054d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0550  */
    /* JADX WARN: Code duplicated, block: B:247:0x0556  */
    /* JADX WARN: Code duplicated, block: B:249:0x055c  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:254:0x056f  */
    /* JADX WARN: Code duplicated, block: B:258:0x057a  */
    /* JADX WARN: Code duplicated, block: B:259:0x057c  */
    /* JADX WARN: Code duplicated, block: B:263:0x058a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0598  */
    /* JADX WARN: Code duplicated, block: B:323:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:350:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:351:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:354:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:355:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:358:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:360:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:362:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:364:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:365:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:367:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:368:0x07f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:369:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:370:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:371:0x0802 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x0805  */
    /* JADX WARN: Code duplicated, block: B:376:0x0823  */
    /* JADX WARN: Code duplicated, block: B:377:0x0838 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x083a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0852  */
    /* JADX WARN: Code duplicated, block: B:381:0x0858  */
    /* JADX WARN: Code duplicated, block: B:383:0x085d  */
    /* JADX WARN: Code duplicated, block: B:389:0x0869  */
    /* JADX WARN: Code duplicated, block: B:392:0x0877  */
    /* JADX WARN: Code duplicated, block: B:394:0x087a  */
    /* JADX WARN: Code duplicated, block: B:396:0x087d  */
    /* JADX WARN: Code duplicated, block: B:398:0x089a  */
    /* JADX WARN: Code duplicated, block: B:400:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:402:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:403:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:404:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:408:0x090c  */
    /* JADX WARN: Code duplicated, block: B:412:0x0912  */
    /* JADX WARN: Code duplicated, block: B:413:0x091a  */
    /* JADX WARN: Code duplicated, block: B:415:0x0923  */
    /* JADX WARN: Code duplicated, block: B:417:0x0927  */
    /* JADX WARN: Code duplicated, block: B:420:0x093c  */
    /* JADX WARN: Code duplicated, block: B:422:0x0958  */
    /* JADX WARN: Code duplicated, block: B:423:0x095b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0965 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:428:0x0970  */
    /* JADX WARN: Code duplicated, block: B:438:0x099e  */
    /* JADX WARN: Code duplicated, block: B:440:0x09af  */
    /* JADX WARN: Code duplicated, block: B:443:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:444:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:453:0x09e0  */
    /* JADX WARN: Code duplicated, block: B:456:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:458:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:467:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:468:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:477:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:478:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:485:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:489:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:494:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:509:0x0975 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x09c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    public static final void a(C6119mj1 c6119mj1, NJ2 nj2) {
        float[] fArrB;
        long j;
        long j2;
        boolean z;
        float f;
        C2016Tj2 c2016Tj2;
        boolean z2;
        float f2;
        C6648oi c6648oi;
        float[] fArr;
        float f3;
        float f4;
        long j3;
        double d;
        float[] fArr2;
        C2016Tj2 c2016Tj3;
        C6648oi c6648oi2;
        float[] fArr3;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float fSqrt;
        float size;
        int i;
        float f11;
        float f12;
        float f13;
        int i2;
        int i3;
        float[] fArr4;
        int i4;
        float f14;
        int i5;
        float fMax;
        int i6;
        YB0 it;
        float f15;
        int i7;
        int i8;
        float f16;
        float f17;
        float f18;
        int i9;
        float f19;
        C7893tM1 c7893tM1;
        C8161uM1 c8161uM1;
        NQ1 nq1;
        String str;
        float f20;
        String str2;
        float f21;
        float f22;
        boolean z3;
        int i10;
        float fH;
        float fB;
        float f23;
        TW1 tw1;
        int i11;
        String str3;
        UW1 uw1;
        int i12;
        NJ2 nj3;
        long j4;
        String strB;
        boolean z4;
        C4089f9 c4089f9;
        boolean z5;
        boolean z6;
        boolean z7;
        long j5;
        C8791wi c8791wi;
        ZW zw;
        boolean z8;
        C5062in c5062in;
        float[] fArr5;
        int i13;
        C6409np c6409np;
        float f24;
        int i14;
        C4089f9 c4089f10;
        long j6;
        int i15;
        boolean z9;
        short[] sArr;
        String strI;
        C6119mj1 c6119mj2 = c6119mj1;
        c6119mj1.getClass();
        long j7 = nj2.b;
        C5441kC0 c5441kC0 = c6119mj2.u;
        if (c5441kC0.d) {
            float f25 = (j7 - c5441kC0.c) / 1000.0f;
            if (f25 > 0.0f) {
                float fExp = c5441kC0.b * ((float) Math.exp((-f25) / c5441kC0.a));
                c5441kC0.b = fExp;
                if (fExp < 0.001f) {
                    c5441kC0.b = 0.0f;
                }
                c5441kC0.c = j7;
            }
        } else {
            c5441kC0.d = true;
            c5441kC0.c = j7;
        }
        short[] sArrE = c6119mj2.h.e(nj2.a, nj2.b);
        int length = sArrE.length;
        float[] fArr6 = new float[length];
        for (int i16 = 0; i16 < length; i16++) {
            fArr6[i16] = sArrE[i16] / 32768.0f;
        }
        try {
            fArrB = C2912ak2.d.k(c6119mj2.a).b(fArr6);
        } catch (Throwable unused) {
            fArrB = fArr6;
        }
        C1704Qj2 c1704Qj2 = c6119mj2.n;
        if (fArrB.length < 8000) {
            fArrB = fArr6;
        }
        c1704Qj2.getClass();
        int length2 = fArrB.length;
        C2016Tj2 c2016Tj4 = C1704Qj2.Q;
        float f26 = 0.55f;
        if (length2 < 8000) {
            sArrE = sArrE;
        } else {
            try {
                C7898tN2 c7898tN2B = C9238yN2.B(fArrB, true);
                float[] fArr7 = c7898tN2B.e;
                if (fArr7 == null) {
                    sArrE = sArrE;
                } else {
                    boolean z10 = c7898tN2B.d && !c7898tN2B.a();
                    String str4 = c7898tN2B.a;
                    String str5 = z10 ? str4 : null;
                    if (str5 == null || AbstractC8011tn2.o(str5)) {
                        ArrayList arrayList = (ArrayList) c1704Qj2.P;
                        Iterator it2 = arrayList.iterator();
                        C1600Pj2 c1600Pj2 = null;
                        float f27 = -1.0f;
                        while (it2.hasNext()) {
                            C1600Pj2 c1600Pj3 = (C1600Pj2) it2.next();
                            C0457Ej2 c0457Ej2 = C0561Fj2.g;
                            Iterator it3 = it2;
                            float fD = C0457Ej2.d(c1600Pj3.b, fArr7);
                            if (fD > f27) {
                                f27 = fD;
                                c1600Pj2 = c1600Pj3;
                            }
                            it2 = it3;
                        }
                        if (c1600Pj2 == null || f27 < 0.55f) {
                            long j8 = c1704Qj2.O;
                            c1704Qj2.O = j8 + 1;
                            arrayList.add(new C1600Pj2(j8, Arrays.copyOf(fArr7, fArr7.length)));
                            while (arrayList.size() > 8) {
                                arrayList.remove(0);
                            }
                            j = j8;
                        } else {
                            float[] fArr8 = c1600Pj2.b;
                            int length3 = fArr8.length;
                            for (int i17 = 0; i17 < length3; i17++) {
                                fArr8[i17] = (fArr7[i17] * 0.25f) + (fArr8[i17] * 0.75f);
                            }
                            c1600Pj2.c++;
                            j2 = c1600Pj2.a;
                        }
                        if (z10) {
                            C9238yN2 c9238yN2 = C9238yN2.a;
                            if (C9238yN2.U(c7898tN2B.b).equals("boss")) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (!z10) {
                            str4 = "";
                        }
                        c2016Tj4 = new C2016Tj2(j, z, true, str4, c7898tN2B.c);
                    } else {
                        j2 = -(((long) str5.toLowerCase(Locale.ROOT).hashCode()) & 16777215);
                    }
                    j = j2;
                    if (z10) {
                        C9238yN2 c9238yN3 = C9238yN2.a;
                        if (C9238yN2.U(c7898tN2B.b).equals("boss")) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!z10) {
                        str4 = "";
                    }
                    c2016Tj4 = new C2016Tj2(j, z, true, str4, c7898tN2B.c);
                }
            } catch (Throwable unused2) {
            }
        }
        C2016Tj2 c2016Tj5 = c2016Tj4;
        C9610zl1 c9610zl1 = c6119mj2.z;
        if (c9610zl1 != null) {
            f = c9610zl1.d;
            c9610zl1.d = 0.0f;
        } else {
            f = 0.0f;
        }
        boolean z11 = f >= 0.5f || (c2016Tj5.c && c2016Tj5.b && f >= 0.25f);
        C6648oi c6648oi3 = c6119mj2.l;
        c6648oi3.getClass();
        if (length < 4000) {
            c7893tM1 = C7893tM1.k;
            c2016Tj2 = c2016Tj5;
            z2 = z11;
            f2 = f;
            j3 = j7;
        } else {
            float fA = C6648oi.a(0, length, fArr6);
            float fLog = (float) ((Math.log(fA + 1.0E-7f) * 20.0d) / Math.log(10.0d));
            float fLog2 = fLog - ((float) ((Math.log(c6648oi3.P + 1.0E-7f) * 20.0d) / Math.log(10.0d)));
            float f28 = 0.0f;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i18 = 0; i18 < length; i18++) {
                float f29 = fArr6[i18];
                f28 = (f28 * 0.456f) + (0.544f * f29);
                float f30 = f29 - f28;
                d3 += (double) (f28 * f28);
                d2 += (double) (f30 * f30);
            }
            float fLog10 = (float) (Math.log10((d2 + 1.0E-9d) / (d3 + 1.0E-9d)) * 10.0d);
            if (length < 1024) {
                fArr2 = new float[0];
                c2016Tj2 = c2016Tj5;
                z2 = z11;
                f2 = f;
                c6648oi = c6648oi3;
                fArr = fArr6;
                f3 = fLog10;
                f4 = fLog;
                j3 = j7;
                d = 0.0d;
            } else {
                int i19 = ((length - 1024) / 512) + 1;
                float[] fArr9 = new float[i19];
                float[] fArr10 = new float[1024];
                int i20 = 0;
                while (i20 < i19) {
                    int i21 = i19;
                    boolean z12 = z11;
                    System.arraycopy(fArr6, i20 * 512, fArr10, 0, 1024);
                    float f31 = 16000;
                    int i22 = (int) (f31 / 400.0f);
                    if (i22 < 2) {
                        i22 = 2;
                    }
                    int iL = AbstractC7404rY0.l(f31 / 60.0f);
                    float f32 = f;
                    if (iL > 512) {
                        iL = 512;
                    }
                    if (iL <= i22) {
                        c2016Tj3 = c2016Tj5;
                        c6648oi2 = c6648oi3;
                        fArr3 = fArr6;
                        f5 = fLog10;
                        f6 = fLog;
                        j7 = j7;
                        f8 = 0.0f;
                    } else {
                        int i23 = iL + 1;
                        c2016Tj3 = c2016Tj5;
                        float[] fArr11 = new float[i23];
                        if (i22 <= iL) {
                            int i24 = i22;
                            while (true) {
                                int i25 = 1024 - i24;
                                f5 = fLog10;
                                f6 = fLog;
                                double d4 = 0.0d;
                                int i26 = 0;
                                while (i26 < i25) {
                                    float f33 = fArr10[i26] - fArr10[i26 + i24];
                                    d4 += (double) (f33 * f33);
                                    i26++;
                                    c6648oi3 = c6648oi3;
                                    i25 = i25;
                                    fArr6 = fArr6;
                                }
                                c6648oi2 = c6648oi3;
                                fArr3 = fArr6;
                                fArr11[i24] = (float) d4;
                                if (i24 == iL) {
                                    break;
                                }
                                i24++;
                                fLog = f6;
                                fLog10 = f5;
                                c6648oi3 = c6648oi2;
                                fArr6 = fArr3;
                            }
                        } else {
                            c6648oi2 = c6648oi3;
                            fArr3 = fArr6;
                            f5 = fLog10;
                            f6 = fLog;
                        }
                        float[] fArr12 = new float[i23];
                        fArr12[i22] = 1.0f;
                        if (i22 <= iL) {
                            int i27 = i22;
                            double d5 = 0.0d;
                            while (true) {
                                float f34 = fArr11[i27];
                                d5 += (double) f34;
                                fArr12[i27] = d5 == 0.0d ? 1.0f : (float) (((double) (f34 * ((i27 - i22) + 1))) / d5);
                                if (i27 == iL) {
                                    break;
                                } else {
                                    i27++;
                                }
                            }
                        }
                        int i28 = i22;
                        while (true) {
                            if (i28 > iL) {
                                i28 = -1;
                                break;
                            } else if (fArr12[i28] < 0.15f) {
                                while (true) {
                                    int i29 = i28 + 1;
                                    if (i29 > iL || fArr12[i29] >= fArr12[i28]) {
                                        break;
                                    } else {
                                        i28 = i29;
                                    }
                                }
                            } else {
                                i28++;
                            }
                        }
                        if (i28 >= 0) {
                            if (i28 <= i22 || i28 >= iL) {
                                f7 = i28;
                            } else {
                                float f35 = fArr12[i28 - 1];
                                float f36 = fArr12[i28];
                                float f37 = fArr12[i28 + 1];
                                float f38 = 2;
                                float f39 = (f35 + f37) - (f36 * f38);
                                if (f39 == 0.0f) {
                                    f7 = i28;
                                } else {
                                    f7 = ((f35 - f37) / (f38 * f39)) + i28;
                                }
                            }
                            if (f7 <= 0.0f) {
                                f8 = 0.0f;
                            } else {
                                f8 = f31 / f7;
                                if (60.0f > f8 || f8 > 400.0f) {
                                    f8 = 0.0f;
                                }
                            }
                        } else {
                            f8 = 0.0f;
                        }
                    }
                    fArr9[i20] = f8;
                    i20++;
                    fLog = f6;
                    i19 = i21;
                    fLog10 = f5;
                    c6648oi3 = c6648oi2;
                    z11 = z12;
                    f = f32;
                    c2016Tj5 = c2016Tj3;
                    j7 = j7;
                    fArr6 = fArr3;
                }
                c2016Tj2 = c2016Tj5;
                z2 = z11;
                f2 = f;
                c6648oi = c6648oi3;
                fArr = fArr6;
                f3 = fLog10;
                f4 = fLog;
                j3 = j7;
                d = 0.0d;
                fArr2 = fArr9;
            }
            ArrayList arrayList2 = new ArrayList();
            for (float f40 : fArr2) {
                if (f40 > 0.0f) {
                    arrayList2.add(Float.valueOf(f40));
                }
            }
            if (arrayList2.isEmpty()) {
                f9 = 0.0f;
            } else {
                Iterator it4 = arrayList2.iterator();
                double dFloatValue = d;
                int i30 = 0;
                while (it4.hasNext()) {
                    dFloatValue += (double) ((Number) it4.next()).floatValue();
                    i30++;
                    if (i30 < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                f9 = (float) (i30 == 0 ? Double.NaN : dFloatValue / ((double) i30));
            }
            if (arrayList2.isEmpty()) {
                f10 = 0.0f;
            } else {
                Iterator it5 = arrayList2.iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                float fFloatValue = ((Number) it5.next()).floatValue();
                while (it5.hasNext()) {
                    fFloatValue = Math.max(fFloatValue, ((Number) it5.next()).floatValue());
                }
                Iterator it6 = arrayList2.iterator();
                if (!it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                float fFloatValue2 = ((Number) it6.next()).floatValue();
                while (it6.hasNext()) {
                    fFloatValue2 = Math.min(fFloatValue2, ((Number) it6.next()).floatValue());
                }
                f10 = fFloatValue - fFloatValue2;
            }
            if (arrayList2.size() < 2) {
                fSqrt = 0.0f;
            } else {
                Iterator it7 = arrayList2.iterator();
                double d6 = d;
                while (it7.hasNext()) {
                    float fFloatValue3 = ((Number) it7.next()).floatValue() - f9;
                    d6 += (double) (fFloatValue3 * fFloatValue3);
                }
                fSqrt = (float) Math.sqrt(d6 / ((double) arrayList2.size()));
            }
            if (fArr2.length == 0) {
                i = 16000;
                size = 0.0f;
            } else {
                size = arrayList2.size() / fArr2.length;
                i = 16000;
            }
            float f41 = i;
            float f42 = 512.0f / f41;
            if (fArr2.length < 6) {
                f11 = f9;
                f12 = f41;
            } else {
                int length4 = (fArr2.length * 2) / 3;
                int length5 = fArr2.length;
                f11 = f9;
                int i31 = length4;
                double d7 = d;
                double d8 = d7;
                double d9 = d8;
                int i32 = 0;
                while (i31 < length5) {
                    int i33 = length5;
                    float f43 = fArr2[i31];
                    if (f43 > 0.0f) {
                        double d10 = d;
                        double d11 = ((double) (i31 - length4)) * ((double) f42);
                        i2 = 1;
                        i32++;
                        d7 += d11;
                        double d12 = f43;
                        d8 += d12;
                        d9 = (d12 * d11) + d9;
                        d = (d11 * d11) + d10;
                    } else {
                        i2 = 1;
                    }
                    i31 += i2;
                    length5 = i33;
                    fArr2 = fArr2;
                    f41 = f41;
                    length4 = length4;
                }
                f12 = f41;
                double d13 = d;
                if (i32 >= 3) {
                    double d14 = i32;
                    double d15 = (d14 * d13) - (d7 * d7);
                    if (Math.abs(d15) >= 1.0E-9d) {
                        f13 = (float) (((d14 * d9) - (d7 * d8)) / d15);
                    }
                }
                int i34 = (int) ((((long) length) * 1000) / ((long) 16000));
                if (length < 800) {
                    fArr6 = fArr;
                } else {
                    i3 = length / 160;
                    fArr4 = new float[i3];
                    for (i4 = 0; i4 < i3; i4++) {
                        fArr4[i4] = C6648oi.a(i4 * 160, 160, fArr);
                    }
                    fArr6 = fArr;
                    f14 = fArr4[0];
                    for (i5 = 0; i5 < i3; i5++) {
                        f14 = (f14 * 0.7f) + (fArr4[i5] * 0.3f);
                        fArr4[i5] = f14;
                    }
                    if (i3 != 0) {
                        throw new NoSuchElementException();
                    }
                    fMax = fArr4[0];
                    i6 = i3 - 1;
                    it = new ZB0(1, i6, 1).iterator();
                    while (it.Q) {
                        fMax = Math.max(fMax, fArr4[it.a()]);
                    }
                    if (fMax <= 0.0f) {
                        f15 = fMax * 0.25f;
                        i7 = 0;
                        i8 = 1;
                        while (i8 < i6) {
                            f18 = fArr4[i8];
                            if (f18 > f15) {
                                i9 = 1;
                                if (f18 < fArr4[i8 - 1] && f18 > fArr4[i8 + 1]) {
                                    i7++;
                                }
                            } else {
                                i9 = 1;
                            }
                            i8 += i9;
                        }
                        f16 = length / f12;
                        if (f16 <= 0.0f) {
                            f17 = 0.0f;
                        } else {
                            f17 = i7 / f16;
                        }
                        c6648oi = c6648oi;
                    }
                    f19 = c6648oi.P;
                    if (fA < 2.0f * f19) {
                        c6648oi.P = (fA * 0.1f) + (f19 * 0.9f);
                    }
                    c7893tM1 = new C7893tM1(f4, fLog2, f3, f11, f10, fSqrt, f13, f17, i34, size);
                    c6119mj2 = c6119mj1;
                }
                f17 = 0.0f;
                f19 = c6648oi.P;
                if (fA < 2.0f * f19) {
                    c6648oi.P = (fA * 0.1f) + (f19 * 0.9f);
                }
                c7893tM1 = new C7893tM1(f4, fLog2, f3, f11, f10, fSqrt, f13, f17, i34, size);
                c6119mj2 = c6119mj1;
            }
            f13 = 0.0f;
            int i35 = (int) ((((long) length) * 1000) / ((long) 16000));
            if (length < 800) {
                fArr6 = fArr;
            } else {
                i3 = length / 160;
                fArr4 = new float[i3];
                while (i4 < i3) {
                    fArr4[i4] = C6648oi.a(i4 * 160, 160, fArr);
                }
                fArr6 = fArr;
                f14 = fArr4[0];
                while (i5 < i3) {
                    f14 = (f14 * 0.7f) + (fArr4[i5] * 0.3f);
                    fArr4[i5] = f14;
                }
                if (i3 != 0) {
                    throw new NoSuchElementException();
                }
                fMax = fArr4[0];
                i6 = i3 - 1;
                it = new ZB0(1, i6, 1).iterator();
                while (it.Q) {
                    fMax = Math.max(fMax, fArr4[it.a()]);
                }
                if (fMax <= 0.0f) {
                    f15 = fMax * 0.25f;
                    i7 = 0;
                    i8 = 1;
                    while (i8 < i6) {
                        f18 = fArr4[i8];
                        if (f18 > f15) {
                            i9 = 1;
                            if (f18 < fArr4[i8 - 1]) {
                            }
                        } else {
                            i9 = 1;
                        }
                        i8 += i9;
                    }
                    f16 = length / f12;
                    if (f16 <= 0.0f) {
                        f17 = 0.0f;
                    } else {
                        f17 = i7 / f16;
                    }
                    c6648oi = c6648oi;
                }
                f19 = c6648oi.P;
                if (fA < 2.0f * f19) {
                    c6648oi.P = (fA * 0.1f) + (f19 * 0.9f);
                }
                c7893tM1 = new C7893tM1(f4, fLog2, f3, f11, f10, fSqrt, f13, f17, i35, size);
                c6119mj2 = c6119mj1;
            }
            f17 = 0.0f;
            f19 = c6648oi.P;
            if (fA < 2.0f * f19) {
                c6648oi.P = (fA * 0.1f) + (f19 * 0.9f);
            }
            c7893tM1 = new C7893tM1(f4, fLog2, f3, f11, f10, fSqrt, f13, f17, i35, size);
            c6119mj2 = c6119mj1;
        }
        C5062in c5062in2 = c6119mj2.m;
        if (c5062in2.a >= 8) {
            float[] fArr13 = {c7893tM1.a, c7893tM1.b, c7893tM1.c, c7893tM1.d, c7893tM1.e, c7893tM1.h};
            C6409np[] c6409npArr = (C6409np[]) c5062in2.b;
            c8161uM1 = new C8161uM1(c6409npArr[0].a(fArr13[0]), c6409npArr[1].a(fArr13[1]), c6409npArr[2].a(fArr13[2]), c6409npArr[3].a(fArr13[3]), c6409npArr[4].a(fArr13[4]), c6409npArr[5].a(fArr13[5]));
        } else {
            c8161uM1 = C8161uM1.g;
        }
        C7592sE0 c7592sE0 = c6119mj2.p;
        long j9 = j3;
        C9402z00 c9402z00 = new C9402z00(new HE2(Z42.f(new C0554Fi(c6119mj2.o.a, 1), new C1873Sa(22, j9)), C2288Vz2.q0).iterator());
        int i36 = 0;
        while (c9402z00.hasNext()) {
            c9402z00.next();
            i36++;
            if (i36 < 0) {
                AbstractC6820pM.p();
                throw null;
            }
        }
        C2016Tj2 c2016Tj6 = c2016Tj2;
        int i37 = c2016Tj6.a != 0 ? 1 : 0;
        if (i36 < i37) {
            i36 = i37;
        }
        boolean z13 = c6119mj2.b.d && ((Boolean) c6119mj2.e.a()).booleanValue();
        boolean zBooleanValue = ((Boolean) c6119mj2.d.a()).booleanValue();
        c7592sE0.getClass();
        if (zBooleanValue) {
            nq1 = NQ1.MAYA_SPEAKING;
        } else if (z13) {
            nq1 = NQ1.MEDIA;
        } else {
            nq1 = i36 >= 2 ? NQ1.CONVERSATION : NQ1.SOLO;
        }
        DF2 df2 = (DF2) c6119mj2.o.a.m();
        if (df2 != null) {
            long j10 = df2.d;
            if (j10 != 0) {
                long j11 = c2016Tj6.a;
                if (j11 != 0 && j10 != j11) {
                    c6119mj2.u.b = 0.0f;
                }
            }
        }
        if (c6119mj2.b.c && c2016Tj6.c && !c2016Tj6.b) {
            C9238yN2 c9238yN4 = C9238yN2.a;
            if (C9238yN2.y()) {
                String str6 = c2016Tj6.d;
                if (AbstractC8011tn2.o(str6)) {
                    str6 = "unrecognised voice";
                }
                str = "owner-only: " + ((Object) str6);
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        C6666om0 c6666om0 = c6119mj2.s;
        boolean z14 = c2016Tj6.b;
        boolean z15 = c2016Tj6.c;
        boolean z16 = c6119mj2.m.a >= 8;
        C1211Lq0 c1211Lq0 = (C1211Lq0) c6666om0.P;
        float f44 = c1211Lq0.a;
        if (z16) {
            f44 = (c1211Lq0.e * c8161uM1.c) + (c1211Lq0.d * c8161uM1.e) + (c1211Lq0.c * (-c8161uM1.f)) + (c1211Lq0.b * c8161uM1.a) + f44;
        }
        float fH2 = (AbstractC9316yf3.h(c7893tM1.g / 120.0f, -1.0f, 1.0f) * c1211Lq0.g) + (AbstractC9316yf3.h((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c1211Lq0.f) + f44;
        if (z15) {
            fH2 += z14 ? c1211Lq0.h : -c1211Lq0.h;
        }
        float fExp2 = 1.0f / (((float) Math.exp(-(fH2 - (AbstractC9316yf3.h(c7893tM1.i / 8000.0f, 0.0f, 1.0f) * c1211Lq0.i)))) + 1.0f);
        Xh3 xh3 = c6119mj2.t;
        if (!z2) {
            if (xh3 != null) {
                float[][] fArr14 = (float[][]) xh3.d;
                float[][] fArr15 = (float[][]) xh3.c;
                Arrays.fill(fArr15[0], 0.0f);
                int i38 = xh3.a;
                int iMin = Math.min(length, i38);
                System.arraycopy(fArr6, length - iMin, fArr15[0], i38 - iMin, iMin);
                try {
                    ((Interpreter) xh3.b).run(fArr15, fArr14);
                    f20 = 1.0f;
                    try {
                        fExp2 = AbstractC9316yf3.h(fArr14[0][0], 0.0f, 1.0f);
                    } catch (Throwable unused3) {
                        fExp2 = 0.0f;
                    }
                } catch (Throwable unused4) {
                    f20 = 1.0f;
                }
            }
            if (xh3 != null) {
                str2 = "tflite-addressee";
            } else {
                c6119mj2.s.getClass();
                str2 = "heuristic-v1";
            }
            C1563Pa1 c1563Pa1 = c6119mj2.q;
            f21 = c6119mj2.u.b;
            f22 = (0.25f * f21) + 0.75f;
            if (f21 > 0.7f) {
                z3 = true;
            } else {
                z3 = false;
            }
            U42 u42 = (U42) c1563Pa1.P;
            i10 = AbstractC7850tB2.a[nq1.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        f26 = 0.88f;
                    } else {
                        if (i10 == 4) {
                            throw new C6288nN();
                        }
                        f26 = 0.9f;
                    }
                } else if (z3) {
                    f26 = 0.67f;
                } else {
                    f26 = 0.82f;
                }
            } else if (!z3) {
                f26 = 0.7f;
            }
            fH = AbstractC9316yf3.h(u42.getOffset() + f26, 0.3f, 0.98f);
            fB = AbstractC9316yf3.b(fH - 0.15f, 0.0f);
            if (str != null) {
                uw1 = new UW1(TW1.SUPPRESS, fExp2, f22, 0.0f, fH, fB, nq1, f21, false, str);
            } else if (z2) {
                uw1 = new UW1(TW1.FORWARD, 1.0f, f22, 1.0f, fH, fB, nq1, f21, true, "wake word / name");
            } else {
                f23 = fExp2 * f22;
                if (f23 >= fH) {
                    tw1 = TW1.FORWARD;
                } else if (f23 < fB || fExp2 >= fH) {
                    tw1 = TW1.ABSTAIN;
                } else {
                    tw1 = TW1.SUPPRESS;
                }
                TW1 tw2 = tw1;
                i11 = WW1.a[tw2.ordinal()];
                if (i11 != 1) {
                    str3 = String.format("p=%.2f ≥ τ %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fH), nq1.name()}, 3));
                } else if (i11 != 2) {
                    if (i11 == 3) {
                        throw new C6288nN();
                    }
                    str3 = String.format("p=%.2f < τlow %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fB), nq1.name()}, 3));
                } else if (fExp2 >= fH) {
                    str3 = String.format("confident (%.2f) but not engaged (E=%.2f)", Arrays.copyOf(new Object[]{Float.valueOf(fExp2), Float.valueOf(f21)}, 2));
                } else {
                    str3 = String.format("near miss %.2f vs τ %.2f", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fH)}, 2));
                }
                uw1 = new UW1(tw2, fExp2, f22, f23, fH, fB, nq1, f21, false, str3);
            }
            i12 = AbstractC5583kj1.a[uw1.a.ordinal()];
            if (i12 != 1) {
                if (i12 != 2 || i12 == 3) {
                    c6119mj2.d(EnumC6387nj1.S);
                    if (nq1 == NQ1.SOLO || !c2016Tj6.b) {
                        C5441kC0 c5441kC1 = c6119mj2.u;
                        c5441kC1.b = Math.max(0.0f, c5441kC1.b - 0.3f);
                    }
                    if (c6119mj2.b.e) {
                        c4089f10 = c6119mj2.r;
                        j6 = c2016Tj6.a;
                        nj3 = nj2;
                        i15 = (int) (nj3.b - nj3.a);
                        z9 = c2016Tj6.b;
                        if (c4089f10.a.m()) {
                            sArr = sArrE;
                        } else {
                            sArr = null;
                        }
                        if (c4089f10.a.m() || sArr == null) {
                            strI = null;
                        } else {
                            strI = c4089f10.a.i(sArr);
                        }
                        synchronized (c4089f10.d) {
                            c4089f10.c.h(new C3821e9(i15, j9, j6, strI, z9));
                            j4 = j9;
                            c4089f10.a(j4);
                        }
                    } else {
                        nj3 = nj2;
                        j4 = j9;
                    }
                } else {
                    nj3 = nj2;
                    j4 = j9;
                }
                z5 = false;
            } else {
                nj3 = nj2;
                nq1 = nq1;
                float f45 = f20;
                j4 = j9;
                c6119mj2.d(EnumC6387nj1.R);
                strB = c6119mj2.b.e ? c6119mj2.r.b(j4) : null;
                if (strB != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                try {
                    c6119mj2.c.j(nj3, strB);
                } catch (Throwable unused5) {
                }
                c4089f9 = c6119mj2.r;
                synchronized (c4089f9.d) {
                    c4089f9.c.clear();
                }
                C5441kC0 c5441kC2 = c6119mj2.u;
                c5441kC2.b = Math.min(f45, c5441kC2.b + 0.6f);
                z5 = z4;
            }
            if (c2016Tj6.b) {
                c5062in = c6119mj2.m;
                c5062in.getClass();
                if (c7893tM1.i <= 0) {
                    z6 = false;
                } else {
                    z6 = false;
                    fArr5 = new float[]{c7893tM1.a, c7893tM1.b, c7893tM1.c, c7893tM1.d, c7893tM1.e, c7893tM1.h};
                    i13 = 0;
                    while (i13 < 6) {
                        c6409np = ((C6409np[]) c5062in.b)[i13];
                        f24 = fArr5[i13];
                        if (c6409np.c) {
                            float f46 = c6409np.a;
                            float f47 = f24 - f46;
                            float f48 = 0.0952381f * f47;
                            c6409np.a = f46 + f48;
                            c6409np.b = AbstractC6494o8.r(f48, f47, c6409np.b, 0.9047619f);
                            i14 = 1;
                        } else {
                            c6409np.a = f24;
                            c6409np.b = 1.0f;
                            c6409np.c = true;
                            i14 = 1;
                        }
                        i13 += i14;
                    }
                    c5062in.a++;
                }
            } else {
                z6 = false;
            }
            C4874i50 c4874i50 = c6119mj2.o;
            TW1 tw3 = uw1.a;
            long j12 = c2016Tj6.a;
            boolean z17 = c2016Tj6.b;
            long jC = AbstractC9316yf3.c(nj3.a - c6119mj2.F, 0L);
            if (uw1.a == TW1.FORWARD) {
                z7 = true;
            } else {
                z7 = z6;
            }
            j5 = j4;
            DF2 df3 = new DF2(j5, fExp2, tw3, j12, z17, jC, z7);
            c8791wi = c4874i50.a;
            c8791wi.h(df3);
            while ((!c8791wi.isEmpty()) && df3.a - ((DF2) c8791wi.first()).a > 30000) {
                c8791wi.o();
            }
            c6119mj2.F = nj3.b;
            if (c6119mj2.i) {
                zw = C7398rW2.M(c6119mj2.k, uw1, c2016Tj6.b, f2, (int) (nj3.b - nj3.a), z5, str2);
            } else {
                zw = new ZW(j5, j5, uw1.g.name(), uw1.a, uw1.b, uw1.c, uw1.d, uw1.e, uw1.h, c2016Tj6.b, f2, (int) (nj3.b - nj3.a), uw1.i, z5, str2, uw1.j, (String) null, 196608);
            }
            c6119mj2.g.k(zw);
            TW1 tw4 = uw1.a;
            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fExp2)}, 1));
            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.c)}, 1));
            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.d)}, 1));
            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.e)}, 1));
            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6119mj2.u.b)}, 1));
            Objects.toString(tw4);
            nq1.toString();
            if (uw1.a != TW1.FORWARD) {
                if (f2 >= 0.18f) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                c6119mj2.c(j5, nq1, z8);
            }
            if (c6119mj2.G != EnumC6387nj1.R) {
                c6119mj2.d(EnumC6387nj1.P);
            }
        }
        fExp2 = 1.0f;
        f20 = 1.0f;
        if (xh3 != null) {
            str2 = "tflite-addressee";
        } else {
            c6119mj2.s.getClass();
            str2 = "heuristic-v1";
        }
        C1563Pa1 c1563Pa2 = c6119mj2.q;
        f21 = c6119mj2.u.b;
        f22 = (0.25f * f21) + 0.75f;
        if (f21 > 0.7f) {
            z3 = true;
        } else {
            z3 = false;
        }
        U42 u43 = (U42) c1563Pa2.P;
        i10 = AbstractC7850tB2.a[nq1.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    f26 = 0.88f;
                } else {
                    if (i10 == 4) {
                        throw new C6288nN();
                    }
                    f26 = 0.9f;
                }
            } else if (z3) {
                f26 = 0.67f;
            } else {
                f26 = 0.82f;
            }
        } else if (!z3) {
            f26 = 0.7f;
        }
        fH = AbstractC9316yf3.h(u43.getOffset() + f26, 0.3f, 0.98f);
        fB = AbstractC9316yf3.b(fH - 0.15f, 0.0f);
        if (str != null) {
            uw1 = new UW1(TW1.SUPPRESS, fExp2, f22, 0.0f, fH, fB, nq1, f21, false, str);
        } else if (z2) {
            uw1 = new UW1(TW1.FORWARD, 1.0f, f22, 1.0f, fH, fB, nq1, f21, true, "wake word / name");
        } else {
            f23 = fExp2 * f22;
            if (f23 >= fH) {
                tw1 = TW1.FORWARD;
            } else if (f23 < fB) {
                tw1 = TW1.ABSTAIN;
            } else {
                tw1 = TW1.ABSTAIN;
            }
            TW1 tw5 = tw1;
            i11 = WW1.a[tw5.ordinal()];
            if (i11 != 1) {
                str3 = String.format("p=%.2f ≥ τ %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fH), nq1.name()}, 3));
            } else if (i11 != 2) {
                if (i11 == 3) {
                    throw new C6288nN();
                }
                str3 = String.format("p=%.2f < τlow %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fB), nq1.name()}, 3));
            } else if (fExp2 >= fH) {
                str3 = String.format("confident (%.2f) but not engaged (E=%.2f)", Arrays.copyOf(new Object[]{Float.valueOf(fExp2), Float.valueOf(f21)}, 2));
            } else {
                str3 = String.format("near miss %.2f vs τ %.2f", Arrays.copyOf(new Object[]{Float.valueOf(f23), Float.valueOf(fH)}, 2));
            }
            uw1 = new UW1(tw5, fExp2, f22, f23, fH, fB, nq1, f21, false, str3);
        }
        i12 = AbstractC5583kj1.a[uw1.a.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                c6119mj2.d(EnumC6387nj1.S);
                if (nq1 == NQ1.SOLO) {
                    C5441kC0 c5441kC3 = c6119mj2.u;
                    c5441kC3.b = Math.max(0.0f, c5441kC3.b - 0.3f);
                } else {
                    C5441kC0 c5441kC4 = c6119mj2.u;
                    c5441kC4.b = Math.max(0.0f, c5441kC4.b - 0.3f);
                }
                if (c6119mj2.b.e) {
                    c4089f10 = c6119mj2.r;
                    j6 = c2016Tj6.a;
                    nj3 = nj2;
                    i15 = (int) (nj3.b - nj3.a);
                    z9 = c2016Tj6.b;
                    if (c4089f10.a.m()) {
                        sArr = sArrE;
                    } else {
                        sArr = null;
                    }
                    if (c4089f10.a.m()) {
                        strI = null;
                    } else {
                        strI = null;
                    }
                    synchronized (c4089f10.d) {
                        c4089f10.c.h(new C3821e9(i15, j9, j6, strI, z9));
                        j4 = j9;
                        c4089f10.a(j4);
                    }
                } else {
                    nj3 = nj2;
                    j4 = j9;
                }
            } else {
                c6119mj2.d(EnumC6387nj1.S);
                if (nq1 == NQ1.SOLO) {
                    C5441kC0 c5441kC5 = c6119mj2.u;
                    c5441kC5.b = Math.max(0.0f, c5441kC5.b - 0.3f);
                } else {
                    C5441kC0 c5441kC6 = c6119mj2.u;
                    c5441kC6.b = Math.max(0.0f, c5441kC6.b - 0.3f);
                }
                if (c6119mj2.b.e) {
                    c4089f10 = c6119mj2.r;
                    j6 = c2016Tj6.a;
                    nj3 = nj2;
                    i15 = (int) (nj3.b - nj3.a);
                    z9 = c2016Tj6.b;
                    if (c4089f10.a.m()) {
                        sArr = sArrE;
                    } else {
                        sArr = null;
                    }
                    if (c4089f10.a.m()) {
                        strI = null;
                    } else {
                        strI = null;
                    }
                    synchronized (c4089f10.d) {
                        c4089f10.c.h(new C3821e9(i15, j9, j6, strI, z9));
                        j4 = j9;
                        c4089f10.a(j4);
                    }
                } else {
                    nj3 = nj2;
                    j4 = j9;
                }
            }
            z5 = false;
        } else {
            nj3 = nj2;
            nq1 = nq1;
            float f49 = f20;
            j4 = j9;
            c6119mj2.d(EnumC6387nj1.R);
            strB = c6119mj2.b.e ? c6119mj2.r.b(j4) : null;
            if (strB != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            c6119mj2.c.j(nj3, strB);
            c4089f9 = c6119mj2.r;
            synchronized (c4089f9.d) {
                c4089f9.c.clear();
                C5441kC0 c5441kC7 = c6119mj2.u;
                c5441kC7.b = Math.min(f49, c5441kC7.b + 0.6f);
                z5 = z4;
            }
        }
        if (c2016Tj6.b) {
            c5062in = c6119mj2.m;
            c5062in.getClass();
            if (c7893tM1.i <= 0) {
                z6 = false;
            } else {
                z6 = false;
                fArr5 = new float[]{c7893tM1.a, c7893tM1.b, c7893tM1.c, c7893tM1.d, c7893tM1.e, c7893tM1.h};
                i13 = 0;
                while (i13 < 6) {
                    c6409np = ((C6409np[]) c5062in.b)[i13];
                    f24 = fArr5[i13];
                    if (c6409np.c) {
                        c6409np.a = f24;
                        c6409np.b = 1.0f;
                        c6409np.c = true;
                        i14 = 1;
                    } else {
                        float f410 = c6409np.a;
                        float f411 = f24 - f410;
                        float f412 = 0.0952381f * f411;
                        c6409np.a = f410 + f412;
                        c6409np.b = AbstractC6494o8.r(f412, f411, c6409np.b, 0.9047619f);
                        i14 = 1;
                    }
                    i13 += i14;
                }
                c5062in.a++;
            }
        } else {
            z6 = false;
        }
        C4874i50 c4874i51 = c6119mj2.o;
        TW1 tw6 = uw1.a;
        long j13 = c2016Tj6.a;
        boolean z18 = c2016Tj6.b;
        long jC2 = AbstractC9316yf3.c(nj3.a - c6119mj2.F, 0L);
        if (uw1.a == TW1.FORWARD) {
            z7 = true;
        } else {
            z7 = z6;
        }
        j5 = j4;
        DF2 df4 = new DF2(j5, fExp2, tw6, j13, z18, jC2, z7);
        c8791wi = c4874i51.a;
        c8791wi.h(df4);
        while (!c8791wi.isEmpty()) {
            c8791wi.o();
        }
        c6119mj2.F = nj3.b;
        if (c6119mj2.i) {
            zw = C7398rW2.M(c6119mj2.k, uw1, c2016Tj6.b, f2, (int) (nj3.b - nj3.a), z5, str2);
        } else {
            zw = new ZW(j5, j5, uw1.g.name(), uw1.a, uw1.b, uw1.c, uw1.d, uw1.e, uw1.h, c2016Tj6.b, f2, (int) (nj3.b - nj3.a), uw1.i, z5, str2, uw1.j, (String) null, 196608);
        }
        c6119mj2.g.k(zw);
        TW1 tw7 = uw1.a;
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fExp2)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.c)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.d)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(uw1.e)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c6119mj2.u.b)}, 1));
        Objects.toString(tw7);
        nq1.toString();
        if (uw1.a != TW1.FORWARD) {
            if (f2 >= 0.18f) {
                z8 = true;
            } else {
                z8 = z6;
            }
            c6119mj2.c(j5, nq1, z8);
        }
        if (c6119mj2.G != EnumC6387nj1.R) {
            c6119mj2.d(EnumC6387nj1.P);
        }
    }

    public final void b(C5048ij1 c5048ij1) {
        boolean z;
        this.b = c5048ij1;
        this.q.P = c5048ij1.a;
        this.u.a = AbstractC9316yf3.b(AbstractC9316yf3.b(c5048ij1.b * 0.6f, 1.0f), 1.0f);
        this.r.a = c5048ij1.f ? new C8947xI(0) : C8770wd3.i0;
        if (!c5048ij1.e) {
            C4089f9 c4089f9 = this.r;
            synchronized (c4089f9.d) {
                c4089f9.c.clear();
            }
        }
        C6513oC0 c6513oC0 = this.v;
        if (c5048ij1.g && this.r.a.m()) {
            this.v.getClass();
            z = true;
        } else {
            z = false;
        }
        c6513oC0.a = z;
        this.w = this.v.a ? new C8947xI(1) : null;
    }

    public final void c(long j, final NQ1 nq1, final boolean z) {
        final C8947xI c8947xI;
        if (this.v.a && (c8947xI = this.w) != null && j - this.x >= 30000 && this.y.compareAndSet(false, true)) {
            this.x = j;
            final String strB = this.r.b(j);
            if (strB == null || AbstractC8011tn2.o(strB)) {
                this.y.set(false);
            } else {
                final long jC = AbstractC9316yf3.c(AbstractC5033ig1.a.c() - this.F, 0L);
                new Thread(new Runnable() { // from class: jj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8947xI c8947xI2 = c8947xI;
                        String str = strB;
                        C6119mj1 c6119mj1 = this;
                        NQ1 nq2 = nq1;
                        long j2 = jC;
                        boolean z2 = z;
                        try {
                            C6245nC0 c6245nC0A = c8947xI2.a(str, c6119mj1.b.h);
                            if (c6245nC0A != null) {
                                c6119mj1.v.a(c6245nC0A, System.currentTimeMillis(), nq2, j2, z2);
                            }
                        } catch (Throwable unused) {
                        }
                        c6119mj1.y.set(false);
                    }
                }, "maya-msa-interject").start();
            }
        }
    }

    public final void d(EnumC6387nj1 enumC6387nj1) {
        if (this.G == enumC6387nj1) {
            return;
        }
        this.G = enumC6387nj1;
        try {
            this.f.k(enumC6387nj1);
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        AtomicBoolean atomicBoolean = this.C;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        Context context = this.a;
        this.z = new C9610zl1(context);
        C5332jn2 c5332jn2 = new C5332jn2(context, C0653Gg2.n0, new C3663da(1, this, C6119mj1.class, "onSegment", "onSegment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 13));
        c5332jn2.d(0L);
        this.A = c5332jn2;
        d(EnumC6387nj1.P);
    }

    public final void f() {
        if (this.C.getAndSet(false)) {
            C4636hB1 c4636hB1 = AbstractC5033ig1.a;
            AbstractC5033ig1.b(this.E);
            this.E = null;
            this.B.clear();
            Thread thread = this.D;
            if (thread != null) {
                thread.interrupt();
            }
            this.D = null;
            C5332jn2 c5332jn2 = this.A;
            if (c5332jn2 != null) {
                c5332jn2.h = false;
                c5332jn2.j = 0;
                c5332jn2.k = 0;
                c5332jn2.l = 0;
            }
            this.A = null;
            C9610zl1 c9610zl1 = this.z;
            if (c9610zl1 != null) {
                C5207jK2 c5207jK2 = c9610zl1.a;
                if (c5207jK2 != null) {
                    c5207jK2.h();
                }
                c9610zl1.c = 0;
                c9610zl1.d = 0.0f;
            }
            this.z = null;
            C5441kC0 c5441kC0 = this.u;
            c5441kC0.b = 0.0f;
            c5441kC0.c = 0L;
            c5441kC0.d = false;
            this.o.a.clear();
            this.p.getClass();
            NQ1 nq1 = NQ1.SOLO;
            C1704Qj2 c1704Qj2 = this.n;
            ((ArrayList) c1704Qj2.P).clear();
            c1704Qj2.O = 1L;
            C4089f9 c4089f9 = this.r;
            synchronized (c4089f9.d) {
                c4089f9.c.clear();
            }
            C4636hB1 c4636hB2 = this.h;
            synchronized (c4636hB2.O) {
                Arrays.fill((short[]) c4636hB2.S, (short) 0);
                c4636hB2.Q = c4636hB2.P;
            }
            d(EnumC6387nj1.O);
        }
    }
}
