package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.media.AudioRecord;
import android.os.SystemClock;
import android.view.Surface;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PO1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ PO1(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:203:0x040b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:209:0x0417  */
    /* JADX WARN: Code duplicated, block: B:211:0x041a A[Catch: all -> 0x0458, TRY_LEAVE, TryCatch #7 {all -> 0x0458, blocks: (B:195:0x03f9, B:197:0x03ff, B:211:0x041a, B:216:0x0435, B:219:0x043b, B:215:0x042f, B:224:0x045c, B:225:0x045d, B:212:0x0420, B:173:0x0389, B:176:0x0393), top: B:386:0x03f9, inners: #2, #9 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x043a  */
    /* JADX WARN: Code duplicated, block: B:234:0x048f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0496  */
    /* JADX WARN: Code duplicated, block: B:239:0x0499  */
    /* JADX WARN: Code duplicated, block: B:241:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:242:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:244:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:245:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x054b  */
    /* JADX WARN: Code duplicated, block: B:252:0x057d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0581 A[LOOP:6: B:254:0x057f->B:255:0x0581, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:407:0x0504 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [DQ2] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v16, types: [int] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r7v22, types: [DQ2] */
    /* JADX WARN: Type inference failed for: r7v8, types: [DQ2] */
    /* JADX WARN: Type inference failed for: r7v9, types: [DQ2] */
    @Override // java.lang.Runnable
    public final void run() {
        C8379vA c8379vA;
        int i;
        int i2;
        C9502zM2 c9502zM2;
        Object nu1;
        int i3;
        float fMax;
        float fMax2;
        int i4;
        float f;
        int i5;
        int i6;
        String str;
        ?? r15;
        C5207jK2 c5207jK2;
        ?? Max;
        boolean z;
        ?? r16;
        boolean z2;
        boolean z3;
        Object nu2;
        C8982xQ2 c8982xQ2;
        ?? r17;
        boolean z4;
        ?? r18;
        boolean z5;
        long jElapsedRealtime;
        C7910tQ2 c7910tQ2C;
        C5294jf0 c5294jf0;
        int iMin;
        short[] sArr;
        int i7;
        int i8;
        C5911ly1 c5911ly1;
        float f2;
        float f3;
        float f4;
        int i9 = 1280;
        switch (this.O) {
            case 0:
                ((C6397nm) this.P).W.a((AbstractC7354rL2) this.Q);
                return;
            case 1:
                ((Cg3) this.P).f((Typeface) this.Q);
                return;
            case 2:
                C0377Dp2 c0377Dp2 = (C0377Dp2) this.P;
                c0377Dp2.getClass();
                ((InterfaceC7379rS) ((AtomicReference) this.Q).get()).a(new C9344ym(c0377Dp2));
                return;
            case 3:
                ((C2944as2) this.P).S.remove((TT1) this.Q);
                return;
            case 4:
                C0466Em c0466Em = (C0466Em) this.P;
                AbstractC3424cf3 abstractC3424cf3 = c0466Em.c;
                boolean z6 = abstractC3424cf3 != null;
                InterfaceC9385yw0 interfaceC9385yw0 = c0466Em.d;
                boolean z7 = interfaceC9385yw0 != null;
                C0195Bw0 c0195Bw0 = (C0195Bw0) this.Q;
                if (z6 && !z7) {
                    Objects.requireNonNull(abstractC3424cf3);
                    abstractC3424cf3.h(c0195Bw0);
                    return;
                } else {
                    if (!z7 || z6) {
                        throw new IllegalStateException("One and only one callback is allowed.");
                    }
                    Objects.requireNonNull(interfaceC9385yw0);
                    interfaceC9385yw0.g(c0195Bw0);
                    return;
                }
            case 5:
                AbstractC3424cf3 abstractC3424cf4 = ((C0466Em) this.P).c;
                Objects.requireNonNull(abstractC3424cf4);
                InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) this.Q;
                Objects.requireNonNull(interfaceC1446Nx0);
                abstractC3424cf4.g(interfaceC1446Nx0);
                return;
            case 6:
                InterfaceC9385yw0 interfaceC9385yw1 = ((C0466Em) this.P).d;
                Objects.requireNonNull(interfaceC9385yw1);
                C6666om0 c6666om0 = (C6666om0) this.Q;
                Objects.requireNonNull(c6666om0);
                interfaceC9385yw1.n(c6666om0);
                return;
            case 7:
                ((C1852Ru2) this.P).e((Activity) this.Q);
                return;
            case 8:
                C5171jB2 c5171jB2 = (C5171jB2) this.P;
                C1105Kp2 c1105Kp2 = c5171jB2.h;
                if (c1105Kp2 == null || c1105Kp2 != ((C1105Kp2) this.Q)) {
                    c8379vA = null;
                } else {
                    c8379vA = null;
                    c5171jB2.h = null;
                    c5171jB2.g = null;
                }
                C8379vA c8379vA2 = c5171jB2.l;
                if (c8379vA2 != null) {
                    c8379vA2.d();
                    c5171jB2.l = c8379vA;
                    return;
                }
                return;
            case 9:
                ((YJ1) ((C5166jA1) this.P).c).w((C1504Ol2) this.Q, 3);
                return;
            case 10:
                TK2 tk2 = (TK2) this.P;
                int i10 = tk2.h;
                if (i10 > 0) {
                    tk2.h = i10 - 1;
                }
                if (tk2.h == 0) {
                    int i11 = UK2.i0;
                    ((UK2) this.Q).a();
                    return;
                }
                return;
            case 11:
                C3338cL2 c3338cL2 = (C3338cL2) this.P;
                if (((SX) this.Q) == c3338cL2.m) {
                    c3338cL2.F();
                    return;
                }
                return;
            case 12:
                ZK2 zk2 = (ZK2) this.P;
                zk2.getClass();
                C5946m52 c5946m52 = (C5946m52) this.Q;
                c5946m52.b.e.remove(zk2);
                c5946m52.f.remove(zk2);
                return;
            case TYPE_UINT32_VALUE:
                ((InterfaceC3272c60) ((C5207jK2) this.P).X).a((Surface) this.Q);
                return;
            case TYPE_ENUM_VALUE:
                AM2 am2 = (AM2) this.Q;
                ArrayList arrayList = new ArrayList();
                for (Object obj : (ArrayList) this.P) {
                    if (((Number) obj).floatValue() > 0.0f) {
                        arrayList.add(obj);
                    }
                }
                List listJ0 = AbstractC6552oM.j0(arrayList);
                float size = (listJ0.size() * 32.0f) / 1000.0f;
                int i12 = 3;
                if (listJ0.size() < 94) {
                    c9502zM2 = new C9502zM2(0.0f, size, 0.0f, 3, listJ0.size());
                } else {
                    float fFloatValue = ((Number) listJ0.get(listJ0.size() / 2)).floatValue();
                    if (listJ0.isEmpty()) {
                        i2 = 0;
                        i = 1;
                    } else {
                        Iterator it = listJ0.iterator();
                        int i13 = 0;
                        while (it.hasNext()) {
                            if (((Number) it.next()).floatValue() >= 250.0f && (i13 = i13 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                        i = 1;
                        i2 = i13;
                    }
                    float size2 = i2 / listJ0.size();
                    if (fFloatValue < 400.0f) {
                        if (fFloatValue >= 285.0f && size2 >= 0.7f) {
                            i12 = i;
                        } else if (fFloatValue <= 235.0f) {
                            i12 = 2;
                        }
                    }
                    c9502zM2 = new C9502zM2(fFloatValue, size, size2, i12, listJ0.size());
                }
                try {
                    am2.a.k(c9502zM2);
                    nu1 = UG2.a;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                OU1.a(nu1);
                return;
            case TYPE_SFIXED32_VALUE:
                DQ2 dq2 = (DQ2) this.P;
                C7642sQ2 c7642sQ2 = (C7642sQ2) this.Q;
                int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                if (minBufferSize <= 0) {
                    dq2.b("min_buffer " + minBufferSize);
                    return;
                }
                try {
                    AudioRecord audioRecord = new AudioRecord(1, 16000, 16, 2, Math.max(minBufferSize, 10240));
                    dq2.k = audioRecord;
                    if (audioRecord.getState() != 1) {
                        dq2.c();
                        dq2.b("not_initialized");
                        return;
                    }
                    C5207jK2 c5207jK3 = new C5207jK2(c7642sQ2);
                    c5207jK3.h();
                    C2986b21 c2986b21 = (C2986b21) dq2.f;
                    C0565Fk2 c0565Fk2 = C0565Fk2.d;
                    C0669Gk2 c0669Gk2 = new C0669Gk2();
                    C4561gv1 c4561gv1 = new C4561gv1();
                    c4561gv1.a = c7642sQ2;
                    c4561gv1.b = c0565Fk2;
                    c4561gv1.c = c2986b21;
                    c4561gv1.d = c0669Gk2;
                    float[][] fArr = new float[32][];
                    for (int i14 = 0; i14 < 32; i14++) {
                        fArr[i14] = new float[96];
                    }
                    c4561gv1.e = new float[][][]{fArr};
                    c4561gv1.f = new float[][]{new float[4]};
                    try {
                        audioRecord.startRecording();
                        AbstractC1028Jw1.c(audioRecord, "wake");
                        dq2.c.a();
                        short[] sArr2 = new short[1280];
                        C5294jf0 c5294jf1 = new C5294jf0(dq2.e);
                        int i15 = 0;
                        int i16 = 0;
                        int i17 = 0;
                        int i18 = 0;
                        ?? r11 = dq2;
                        while (true) {
                            int i19 = 0;
                            float f5 = 0.0f;
                            float f6 = 0.0f;
                            float f7 = 0.0f;
                            while (true) {
                                if (r11.g && !r11.h) {
                                    int i20 = 0;
                                    while (i20 < i9 && r11.g) {
                                        int i21 = audioRecord.read(sArr2, i20, 1280 - i20);
                                        if (i21 <= 0) {
                                            r11.c();
                                            r11.b("read " + i21);
                                            return;
                                        }
                                        i20 += i21;
                                    }
                                    if (r11.g) {
                                        int i22 = i9;
                                        int i23 = 0;
                                        while (i22 > 0) {
                                            int iMin2 = Math.min(i22, 64000 - c5294jf1.b);
                                            System.arraycopy(sArr2, i23, (short[]) c5294jf1.e, c5294jf1.b, iMin2);
                                            c5294jf1.b = (c5294jf1.b + iMin2) % 64000;
                                            int i24 = c5294jf1.c;
                                            if (i24 < 64000) {
                                                c5294jf1.c = Math.min(64000, i24 + iMin2);
                                            }
                                            i23 += iMin2;
                                            i22 -= iMin2;
                                        }
                                        int i25 = 1280;
                                        C6536oI.b0.X(sArr2, 1280);
                                        double d = 0.0d;
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            double d2 = sArr2[i26];
                                            d = (d2 * d2) + d;
                                            i26++;
                                            i25 = 1280;
                                        }
                                        float fSqrt = (float) (Math.sqrt(d / ((double) i25)) / 32768.0d);
                                        if (fSqrt == 0.0f) {
                                            i3 = i15 + 1;
                                            if (i3 >= 3750 && (i15 - 3749) % 45000 == 0) {
                                                try {
                                                    r11.d.k(Boolean.TRUE);
                                                    break;
                                                } catch (Throwable unused) {
                                                }
                                            }
                                        } else {
                                            if (i15 >= 3750) {
                                                try {
                                                    r11.d.k(Boolean.FALSE);
                                                    break;
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            i3 = 0;
                                        }
                                        boolean z8 = fSqrt >= 0.02f;
                                        if (z8) {
                                            i18 = 25;
                                        } else if (i18 > 0) {
                                            i18--;
                                        }
                                        if (z8 || i18 != 0) {
                                            int i27 = i19;
                                            float f8 = f5;
                                            float f9 = f6;
                                            i3 = i3;
                                            i18 = i18;
                                            float f10 = f7;
                                            try {
                                                C8714wQ2 c8714wQ2G = c5207jK3.g(sArr2);
                                                if (c8714wQ2G == null) {
                                                    if (((C7642sQ2) c5207jK3.Q).i) {
                                                        r11.c();
                                                        return;
                                                    }
                                                    f5 = f8;
                                                    f7 = f10;
                                                    i9 = 1280;
                                                    f6 = f9;
                                                    i19 = i27;
                                                    i15 = i3;
                                                } else if (SystemClock.elapsedRealtime() >= O63.b) {
                                                    boolean z9 = i16 >= 3;
                                                    boolean z10 = i17 >= 3;
                                                    short[] sArr3 = sArr2;
                                                    boolean z11 = i27 >= 3;
                                                    float f11 = c8714wQ2G.b;
                                                    if (f11 >= 0.5f) {
                                                        i17++;
                                                        fMax = Math.max(f9, f11);
                                                    } else {
                                                        if (z10) {
                                                            c5294jf1.d("near", "wake_up_maya", f9);
                                                        }
                                                        DQ2.a(f9, i17, 4, "wake_up_maya", "fell");
                                                        fMax = 0.0f;
                                                        i17 = 0;
                                                    }
                                                    float f12 = c8714wQ2G.a;
                                                    if (f12 >= 0.5f) {
                                                        i16++;
                                                        fMax2 = Math.max(f8, f12);
                                                    } else {
                                                        if (z9) {
                                                            c5294jf1.d("near", "hey_maya", f8);
                                                        }
                                                        DQ2.a(f8, i16, 2, "hey_maya", "fell");
                                                        fMax2 = 0.0f;
                                                        i16 = 0;
                                                    }
                                                    float f13 = c8714wQ2G.c;
                                                    if (f13 >= 0.5f) {
                                                        float fMax3 = Math.max(f10, f13);
                                                        i6 = 4;
                                                        i4 = 5;
                                                        i5 = i27 + 1;
                                                        f = fMax3;
                                                    } else {
                                                        if (z11) {
                                                            c5294jf1.d("near", "hello_maya", f10);
                                                        }
                                                        i4 = 5;
                                                        DQ2.a(f10, i27, 5, "hello_maya", "fell");
                                                        f = 0.0f;
                                                        i5 = 0;
                                                        i6 = 4;
                                                    }
                                                    if (i17 >= i6 && fMax >= 0.5f) {
                                                        str = "wake_up_maya";
                                                    } else if (i5 < i4 || f < 0.5f) {
                                                        str = (i16 < 2 || fMax2 < 0.5f) ? null : "hey_maya";
                                                    } else {
                                                        str = "hello_maya";
                                                    }
                                                    if (str != null) {
                                                        if (str.equals("wake_up_maya")) {
                                                            fMax2 = fMax;
                                                        } else if (str.equals("hello_maya")) {
                                                            fMax2 = f;
                                                        }
                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                        C7642sQ2 c7642sQ3 = (C7642sQ2) c4561gv1.a;
                                                        Interpreter interpreter = c7642sQ3.f;
                                                        if (interpreter == null || c7642sQ3.j) {
                                                            c5294jf1 = c5294jf1;
                                                            r15 = r11;
                                                            c5207jK2 = c5207jK3;
                                                        } else {
                                                            try {
                                                                long jNanoTime = System.nanoTime();
                                                                float[][] fArr2 = ((float[][][]) c4561gv1.e)[0];
                                                                C8791wi c8791wi = ((C4874i50) c5207jK3.S).a;
                                                                if (c8791wi.isEmpty()) {
                                                                    c5207jK2 = c5207jK3;
                                                                    Max = -1;
                                                                } else {
                                                                    int length = fArr2.length;
                                                                    c5207jK2 = c5207jK3;
                                                                    try {
                                                                        Max = Math.max(0, length - c8791wi.Q);
                                                                        int i28 = c8791wi.Q - (length - Max);
                                                                        int i29 = 0;
                                                                        while (i29 < length) {
                                                                            int i30 = length;
                                                                            float[] fArr3 = i29 < Max ? (float[]) c8791wi.get(0) : (float[]) c8791wi.get((i28 + i29) - Max);
                                                                            C8791wi c8791wi2 = c8791wi;
                                                                            System.arraycopy(fArr3, 0, fArr2[i29], 0, fArr3.length);
                                                                            i29++;
                                                                            length = i30;
                                                                            c8791wi = c8791wi2;
                                                                            fArr2 = fArr2;
                                                                            i28 = i28;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        c5294jf1 = c5294jf1;
                                                                        r15 = r11;
                                                                        String strConcat = "run_".concat(th.getClass().getSimpleName());
                                                                        ((C7642sQ2) c4561gv1.a).j = true;
                                                                        try {
                                                                            File file = AbstractC3806e6.a;
                                                                            C0565Fk2 c0565Fk3 = C0565Fk2.d;
                                                                            AbstractC3806e6.c("WAKE stage2 off why=".concat(strConcat));
                                                                            break;
                                                                        } catch (Throwable unused3) {
                                                                        }
                                                                        c8982xQ2 = null;
                                                                        r18 = r15;
                                                                        if (c8982xQ2 == null) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        if (z5) {
                                                                            ?? r7 = r18;
                                                                            r7.h = true;
                                                                            AtomicInteger atomicInteger = AbstractC5733lI0.a;
                                                                            AbstractC5733lI0.d("wake-full model=" + str + " peak=" + String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fMax2)}, 1)));
                                                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                            List list = AbstractC8178uQ2.a;
                                                                            c7910tQ2C = AbstractC8178uQ2.c(AbstractC8178uQ2.a, jElapsedRealtime, 15000L, 1000L);
                                                                            if (c7910tQ2C != null) {
                                                                                File file2 = AbstractC3806e6.a;
                                                                                AbstractC3806e6.c(AbstractC8178uQ2.a(AbstractC6079mb1.e("WAKE second try: ", str, " fired"), c7910tQ2C, jElapsedRealtime));
                                                                            }
                                                                            AbstractC8178uQ2.a = Q50.O;
                                                                            c5294jf0 = c5294jf1;
                                                                            c5294jf0.d("wake", str, fMax2);
                                                                            C7176qg1 c7176qg1 = C7176qg1.a;
                                                                            iMin = Math.min(41600, c5294jf0.c);
                                                                            sArr = new short[iMin];
                                                                            i7 = c5294jf0.b - iMin;
                                                                            if (i7 < 0) {
                                                                                i7 += 64000;
                                                                            }
                                                                            for (i8 = 0; i8 < iMin; i8++) {
                                                                                sArr[i8] = ((short[]) c5294jf0.e)[(i7 + i8) % 64000];
                                                                            }
                                                                            C7176qg1.a.b(audioRecord, sArr, 8000);
                                                                            r7.k = null;
                                                                            r7.a.j(EnumC6035mQ2.O, sArr);
                                                                            return;
                                                                        }
                                                                        if (str.equals("wake_up_maya")) {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i17), 4);
                                                                        } else if (str.equals("hello_maya")) {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i5), 5);
                                                                        } else {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i16), 2);
                                                                        }
                                                                        AbstractC8178uQ2.b(fMax2, ((Number) c5911ly1.O).intValue(), ((Number) c5911ly1.P).intValue(), jElapsedRealtime2, str, "stage2");
                                                                        r11 = r18;
                                                                        i15 = i3;
                                                                        i18 = i18;
                                                                        audioRecord = audioRecord;
                                                                        sArr2 = sArr3;
                                                                        c5207jK3 = c5207jK2;
                                                                        c5294jf1 = c5294jf1;
                                                                        break;
                                                                        i9 = 1280;
                                                                        i16 = 0;
                                                                        i17 = 0;
                                                                        r11 = r11;
                                                                    }
                                                                }
                                                                if (Max >= 0) {
                                                                    try {
                                                                        synchronized (((C7642sQ2) c4561gv1.a).h) {
                                                                            try {
                                                                                if (((C7642sQ2) c4561gv1.a).i) {
                                                                                    z = false;
                                                                                } else {
                                                                                    interpreter.run((float[][][]) c4561gv1.e, (float[][]) c4561gv1.f);
                                                                                    z = true;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                Max = r11;
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                        if (z) {
                                                                            double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
                                                                            C0565Fk2 c0565Fk4 = C0565Fk2.d;
                                                                            float fC = AbstractC2735a53.c(((float[][]) c4561gv1.f)[0]);
                                                                            if (!Float.isNaN(fC)) {
                                                                                C0461Ek2 c0461Ek2A = ((C0565Fk2) c4561gv1.b).a(str, fC);
                                                                                boolean z12 = c0461Ek2A.c;
                                                                                try {
                                                                                    if (z12) {
                                                                                        C0669Gk2 c0669Gk3 = (C0669Gk2) c4561gv1.d;
                                                                                        long j = c0669Gk3.c;
                                                                                        if (j != Long.MIN_VALUE) {
                                                                                            long j2 = jElapsedRealtime2 - j;
                                                                                            Max = r11;
                                                                                            try {
                                                                                                r17 = Max;
                                                                                                if (c0669Gk3.a <= j2) {
                                                                                                    r17 = Max;
                                                                                                    if (j2 <= c0669Gk3.b) {
                                                                                                        z4 = true;
                                                                                                        r16 = Max;
                                                                                                    }
                                                                                                }
                                                                                                if (z4) {
                                                                                                    z2 = true;
                                                                                                    Max = r16;
                                                                                                }
                                                                                                if (z12 || z2) {
                                                                                                    z3 = false;
                                                                                                } else {
                                                                                                    z3 = true;
                                                                                                }
                                                                                                if (z3) {
                                                                                                    ((C0669Gk2) c4561gv1.d).c = jElapsedRealtime2;
                                                                                                }
                                                                                                nu2 = (Boolean) ((InterfaceC0035Ai0) c4561gv1.c).a();
                                                                                                nu2.getClass();
                                                                                                if (nu2 instanceof NU1) {
                                                                                                    nu2 = null;
                                                                                                }
                                                                                                Boolean bool = (Boolean) nu2;
                                                                                                File file3 = AbstractC3806e6.a;
                                                                                                C0565Fk2 c0565Fk5 = C0565Fk2.d;
                                                                                                AbstractC3806e6.c(AbstractC2735a53.b(c0461Ek2A, str, fMax2, dNanoTime, z3, z2, bool));
                                                                                                c8982xQ2 = new C8982xQ2(c0461Ek2A, z3);
                                                                                                r18 = Max;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                r15 = Max;
                                                                                                String strConcat2 = "run_".concat(th.getClass().getSimpleName());
                                                                                                ((C7642sQ2) c4561gv1.a).j = true;
                                                                                                File file4 = AbstractC3806e6.a;
                                                                                                C0565Fk2 c0565Fk6 = C0565Fk2.d;
                                                                                                AbstractC3806e6.c("WAKE stage2 off why=".concat(strConcat2));
                                                                                                c8982xQ2 = null;
                                                                                                r18 = r15;
                                                                                            }
                                                                                        } else {
                                                                                            r17 = r11;
                                                                                        }
                                                                                        z4 = false;
                                                                                        r16 = r17;
                                                                                        if (z4) {
                                                                                            z2 = true;
                                                                                            Max = r16;
                                                                                        }
                                                                                        if (z12) {
                                                                                            z3 = false;
                                                                                        } else {
                                                                                            z3 = false;
                                                                                        }
                                                                                        if (z3) {
                                                                                            ((C0669Gk2) c4561gv1.d).c = jElapsedRealtime2;
                                                                                        }
                                                                                        nu2 = (Boolean) ((InterfaceC0035Ai0) c4561gv1.c).a();
                                                                                        nu2.getClass();
                                                                                        if (nu2 instanceof NU1) {
                                                                                            nu2 = null;
                                                                                        }
                                                                                        Boolean bool2 = (Boolean) nu2;
                                                                                        File file5 = AbstractC3806e6.a;
                                                                                        C0565Fk2 c0565Fk7 = C0565Fk2.d;
                                                                                        AbstractC3806e6.c(AbstractC2735a53.b(c0461Ek2A, str, fMax2, dNanoTime, z3, z2, bool2));
                                                                                        c8982xQ2 = new C8982xQ2(c0461Ek2A, z3);
                                                                                        r18 = Max;
                                                                                    } else {
                                                                                        r16 = r11;
                                                                                    }
                                                                                    nu2 = (Boolean) ((InterfaceC0035Ai0) c4561gv1.c).a();
                                                                                    nu2.getClass();
                                                                                } catch (Throwable th5) {
                                                                                    nu2 = new NU1(th5);
                                                                                }
                                                                                z2 = false;
                                                                                Max = r16;
                                                                                if (z12) {
                                                                                    z3 = false;
                                                                                } else {
                                                                                    z3 = false;
                                                                                }
                                                                                if (z3) {
                                                                                    ((C0669Gk2) c4561gv1.d).c = jElapsedRealtime2;
                                                                                }
                                                                                if (nu2 instanceof NU1) {
                                                                                    nu2 = null;
                                                                                }
                                                                                Boolean bool3 = (Boolean) nu2;
                                                                                File file6 = AbstractC3806e6.a;
                                                                                C0565Fk2 c0565Fk8 = C0565Fk2.d;
                                                                                AbstractC3806e6.c(AbstractC2735a53.b(c0461Ek2A, str, fMax2, dNanoTime, z3, z2, bool3));
                                                                                c8982xQ2 = new C8982xQ2(c0461Ek2A, z3);
                                                                                r18 = Max;
                                                                                break;
                                                                            } else {
                                                                                ((C7642sQ2) c4561gv1.a).j = true;
                                                                                try {
                                                                                    File file7 = AbstractC3806e6.a;
                                                                                    AbstractC3806e6.c("WAKE stage2 off why=".concat("nan"));
                                                                                    break;
                                                                                } catch (Throwable unused4) {
                                                                                }
                                                                            }
                                                                            if (c8982xQ2 == null && c8982xQ2.b) {
                                                                                z5 = true;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                            if (z5) {
                                                                                if (str.equals("wake_up_maya")) {
                                                                                    c5911ly1 = new C5911ly1(Integer.valueOf(i17), 4);
                                                                                } else if (str.equals("hello_maya")) {
                                                                                    c5911ly1 = new C5911ly1(Integer.valueOf(i5), 5);
                                                                                } else {
                                                                                    c5911ly1 = new C5911ly1(Integer.valueOf(i16), 2);
                                                                                }
                                                                                AbstractC8178uQ2.b(fMax2, ((Number) c5911ly1.O).intValue(), ((Number) c5911ly1.P).intValue(), jElapsedRealtime2, str, "stage2");
                                                                                r11 = r18;
                                                                                i15 = i3;
                                                                                i18 = i18;
                                                                                audioRecord = audioRecord;
                                                                                sArr2 = sArr3;
                                                                                c5207jK3 = c5207jK2;
                                                                                c5294jf1 = c5294jf1;
                                                                                break;
                                                                            }
                                                                            ?? r8 = r18;
                                                                            r8.h = true;
                                                                            AtomicInteger atomicInteger2 = AbstractC5733lI0.a;
                                                                            AbstractC5733lI0.d("wake-full model=" + str + " peak=" + String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fMax2)}, 1)));
                                                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                            List list2 = AbstractC8178uQ2.a;
                                                                            c7910tQ2C = AbstractC8178uQ2.c(AbstractC8178uQ2.a, jElapsedRealtime, 15000L, 1000L);
                                                                            if (c7910tQ2C != null) {
                                                                                File file8 = AbstractC3806e6.a;
                                                                                AbstractC3806e6.c(AbstractC8178uQ2.a(AbstractC6079mb1.e("WAKE second try: ", str, " fired"), c7910tQ2C, jElapsedRealtime));
                                                                            }
                                                                            AbstractC8178uQ2.a = Q50.O;
                                                                            c5294jf0 = c5294jf1;
                                                                            c5294jf0.d("wake", str, fMax2);
                                                                            C7176qg1 c7176qg2 = C7176qg1.a;
                                                                            iMin = Math.min(41600, c5294jf0.c);
                                                                            sArr = new short[iMin];
                                                                            i7 = c5294jf0.b - iMin;
                                                                            if (i7 < 0) {
                                                                                i7 += 64000;
                                                                            }
                                                                            while (i8 < iMin) {
                                                                                sArr[i8] = ((short[]) c5294jf0.e)[(i7 + i8) % 64000];
                                                                            }
                                                                            C7176qg1.a.b(audioRecord, sArr, 8000);
                                                                            r8.k = null;
                                                                            r8.a.j(EnumC6035mQ2.O, sArr);
                                                                            return;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        r15 = r11;
                                                                        String strConcat3 = "run_".concat(th.getClass().getSimpleName());
                                                                        ((C7642sQ2) c4561gv1.a).j = true;
                                                                        File file9 = AbstractC3806e6.a;
                                                                        C0565Fk2 c0565Fk9 = C0565Fk2.d;
                                                                        AbstractC3806e6.c("WAKE stage2 off why=".concat(strConcat3));
                                                                        c8982xQ2 = null;
                                                                        r18 = r15;
                                                                        if (c8982xQ2 == null) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = false;
                                                                        }
                                                                        if (z5) {
                                                                            ?? r9 = r18;
                                                                            r9.h = true;
                                                                            AtomicInteger atomicInteger3 = AbstractC5733lI0.a;
                                                                            AbstractC5733lI0.d("wake-full model=" + str + " peak=" + String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fMax2)}, 1)));
                                                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                            List list3 = AbstractC8178uQ2.a;
                                                                            c7910tQ2C = AbstractC8178uQ2.c(AbstractC8178uQ2.a, jElapsedRealtime, 15000L, 1000L);
                                                                            if (c7910tQ2C != null) {
                                                                                File file10 = AbstractC3806e6.a;
                                                                                AbstractC3806e6.c(AbstractC8178uQ2.a(AbstractC6079mb1.e("WAKE second try: ", str, " fired"), c7910tQ2C, jElapsedRealtime));
                                                                            }
                                                                            AbstractC8178uQ2.a = Q50.O;
                                                                            c5294jf0 = c5294jf1;
                                                                            c5294jf0.d("wake", str, fMax2);
                                                                            C7176qg1 c7176qg3 = C7176qg1.a;
                                                                            iMin = Math.min(41600, c5294jf0.c);
                                                                            sArr = new short[iMin];
                                                                            i7 = c5294jf0.b - iMin;
                                                                            if (i7 < 0) {
                                                                                i7 += 64000;
                                                                            }
                                                                            while (i8 < iMin) {
                                                                                sArr[i8] = ((short[]) c5294jf0.e)[(i7 + i8) % 64000];
                                                                            }
                                                                            C7176qg1.a.b(audioRecord, sArr, 8000);
                                                                            r9.k = null;
                                                                            r9.a.j(EnumC6035mQ2.O, sArr);
                                                                            return;
                                                                        }
                                                                        if (str.equals("wake_up_maya")) {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i17), 4);
                                                                        } else if (str.equals("hello_maya")) {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i5), 5);
                                                                        } else {
                                                                            c5911ly1 = new C5911ly1(Integer.valueOf(i16), 2);
                                                                        }
                                                                        AbstractC8178uQ2.b(fMax2, ((Number) c5911ly1.O).intValue(), ((Number) c5911ly1.P).intValue(), jElapsedRealtime2, str, "stage2");
                                                                        r11 = r18;
                                                                        i15 = i3;
                                                                        i18 = i18;
                                                                        audioRecord = audioRecord;
                                                                        sArr2 = sArr3;
                                                                        c5207jK3 = c5207jK2;
                                                                        c5294jf1 = c5294jf1;
                                                                        break;
                                                                        i9 = 1280;
                                                                        i16 = 0;
                                                                        i17 = 0;
                                                                        r11 = r11;
                                                                    }
                                                                }
                                                                r15 = r11;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                c5294jf1 = c5294jf1;
                                                                r15 = r11;
                                                                c5207jK2 = c5207jK3;
                                                            }
                                                        }
                                                        c8982xQ2 = null;
                                                        r18 = r15;
                                                        if (c8982xQ2 == null) {
                                                            z5 = false;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        if (z5) {
                                                            if (str.equals("wake_up_maya")) {
                                                                c5911ly1 = new C5911ly1(Integer.valueOf(i17), 4);
                                                            } else if (str.equals("hello_maya")) {
                                                                c5911ly1 = new C5911ly1(Integer.valueOf(i5), 5);
                                                            } else {
                                                                c5911ly1 = new C5911ly1(Integer.valueOf(i16), 2);
                                                            }
                                                            AbstractC8178uQ2.b(fMax2, ((Number) c5911ly1.O).intValue(), ((Number) c5911ly1.P).intValue(), jElapsedRealtime2, str, "stage2");
                                                            r11 = r18;
                                                            i15 = i3;
                                                            i18 = i18;
                                                            audioRecord = audioRecord;
                                                            sArr2 = sArr3;
                                                            c5207jK3 = c5207jK2;
                                                            c5294jf1 = c5294jf1;
                                                            break;
                                                            break;
                                                        }
                                                        ?? r10 = r18;
                                                        r10.h = true;
                                                        AtomicInteger atomicInteger4 = AbstractC5733lI0.a;
                                                        AbstractC5733lI0.d("wake-full model=" + str + " peak=" + String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(fMax2)}, 1)));
                                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                                        List list4 = AbstractC8178uQ2.a;
                                                        c7910tQ2C = AbstractC8178uQ2.c(AbstractC8178uQ2.a, jElapsedRealtime, 15000L, 1000L);
                                                        if (c7910tQ2C != null) {
                                                            File file11 = AbstractC3806e6.a;
                                                            AbstractC3806e6.c(AbstractC8178uQ2.a(AbstractC6079mb1.e("WAKE second try: ", str, " fired"), c7910tQ2C, jElapsedRealtime));
                                                        }
                                                        AbstractC8178uQ2.a = Q50.O;
                                                        c5294jf0 = c5294jf1;
                                                        c5294jf0.d("wake", str, fMax2);
                                                        C7176qg1 c7176qg4 = C7176qg1.a;
                                                        iMin = Math.min(41600, c5294jf0.c);
                                                        sArr = new short[iMin];
                                                        i7 = c5294jf0.b - iMin;
                                                        if (i7 < 0) {
                                                            i7 += 64000;
                                                        }
                                                        while (i8 < iMin) {
                                                            sArr[i8] = ((short[]) c5294jf0.e)[(i7 + i8) % 64000];
                                                        }
                                                        C7176qg1.a.b(audioRecord, sArr, 8000);
                                                        r10.k = null;
                                                        r10.a.j(EnumC6035mQ2.O, sArr);
                                                        return;
                                                    }
                                                    f5 = fMax2;
                                                    audioRecord = audioRecord;
                                                    sArr2 = sArr3;
                                                    i9 = 1280;
                                                    f7 = f;
                                                    f6 = fMax;
                                                    i15 = i3;
                                                    i19 = i5;
                                                }
                                            } catch (Exception e) {
                                                ?? r12 = r11;
                                                r12.c();
                                                if (((C7642sQ2) c5207jK3.Q).i) {
                                                    return;
                                                }
                                                r12.b("inference ".concat(e.getClass().getSimpleName()));
                                                return;
                                            }
                                        } else {
                                            if (i16 >= 3) {
                                                f2 = f5;
                                                c5294jf1.d("gate", "hey_maya", f2);
                                            } else {
                                                f2 = f5;
                                            }
                                            if (i17 >= 3) {
                                                f3 = f6;
                                                c5294jf1.d("gate", "wake_up_maya", f3);
                                            } else {
                                                f3 = f6;
                                            }
                                            int i31 = i19;
                                            if (i31 >= 3) {
                                                f4 = f7;
                                                c5294jf1.d("gate", "hello_maya", f4);
                                            } else {
                                                f4 = f7;
                                            }
                                            i18 = i18;
                                            DQ2.a(f2, i16, 2, "hey_maya", "gate");
                                            DQ2.a(f3, i17, 4, "wake_up_maya", "gate");
                                            DQ2.a(f4, i31, 5, "hello_maya", "gate");
                                        }
                                        i15 = i3;
                                        i18 = i18;
                                    }
                                    break;
                                }
                            }
                            i9 = 1280;
                            i16 = 0;
                            i17 = 0;
                            r11 = r11;
                        }
                        r11.c();
                        return;
                    } catch (Exception e2) {
                        dq2.c();
                        dq2.b("start ".concat(e2.getClass().getSimpleName()));
                        return;
                    }
                } catch (Exception e3) {
                    dq2.b("construct ".concat(e3.getClass().getSimpleName()));
                    return;
                }
            case 16:
                ZV2 zv2 = (ZV2) this.P;
                C52 c52 = (C52) this.Q;
                if (zv2.O.O instanceof Q) {
                    c52.cancel(true);
                    return;
                } else {
                    c52.l(zv2.R.a());
                    return;
                }
            default:
                FW2 fw2 = (FW2) this.P;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = (InterfaceFutureC7364rO0) this.Q;
                if (fw2.d0.O instanceof Q) {
                    interfaceFutureC7364rO0.cancel(true);
                    return;
                }
                return;
        }
    }
}
