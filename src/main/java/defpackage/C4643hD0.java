package defpackage;

import android.graphics.Paint;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: hD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4643hD0 extends HH0 implements InterfaceC0035Ai0 {
    public static final C4643hD0 Q = new C4643hD0(0, 0);
    public static final C4643hD0 R = new C4643hD0(0, 1);
    public static final C4643hD0 S = new C4643hD0(0, 2);
    public static final C4643hD0 T = new C4643hD0(0, 3);
    public static final C4643hD0 U = new C4643hD0(0, 4);
    public static final C4643hD0 V = new C4643hD0(0, 5);
    public static final C4643hD0 W = new C4643hD0(0, 6);
    public static final C4643hD0 X = new C4643hD0(0, 7);
    public static final C4643hD0 Y = new C4643hD0(0, 8);
    public static final C4643hD0 Z = new C4643hD0(0, 9);
    public static final C4643hD0 a0 = new C4643hD0(0, 10);
    public static final C4643hD0 b0 = new C4643hD0(0, 11);
    public static final C4643hD0 c0 = new C4643hD0(0, 12);
    public static final C4643hD0 d0 = new C4643hD0(0, 13);
    public static final C4643hD0 e0 = new C4643hD0(0, 14);
    public static final C4643hD0 f0 = new C4643hD0(0, 15);
    public static final C4643hD0 g0 = new C4643hD0(0, 16);
    public static final C4643hD0 h0 = new C4643hD0(0, 17);
    public static final C4643hD0 i0 = new C4643hD0(0, 18);
    public static final C4643hD0 j0 = new C4643hD0(0, 19);
    public static final C4643hD0 k0 = new C4643hD0(0, 20);
    public static final C4643hD0 l0 = new C4643hD0(0, 21);
    public static final C4643hD0 m0 = new C4643hD0(0, 22);
    public static final C4643hD0 n0 = new C4643hD0(0, 23);
    public static final C4643hD0 o0 = new C4643hD0(0, 24);
    public static final C4643hD0 p0 = new C4643hD0(0, 25);
    public static final C4643hD0 q0 = new C4643hD0(0, 26);
    public static final C4643hD0 r0 = new C4643hD0(0, 27);
    public static final C4643hD0 s0 = new C4643hD0(0, 28);
    public static final C4643hD0 t0 = new C4643hD0(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4643hD0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int i;
        C3045bF0 c3045bF0;
        int i2;
        int i3;
        int i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        int i5 = 0;
        int i6 = 1;
        switch (this.P) {
            case 0:
                return T03.h(Boolean.FALSE, H53.Y);
            case 1:
                return T03.h(Boolean.FALSE, H53.Y);
            case 2:
                return UG2.a;
            case 3:
                return UG2.a;
            case 4:
                double dA = C3312cF0.a(20.0d);
                double dA2 = (C3312cF0.a(8000.0d) - dA) / ((double) 81);
                C3045bF0[] c3045bF0Arr = new C3045bF0[80];
                int i7 = 0;
                for (int i8 = 80; i7 < i8; i8 = 80) {
                    double d = (((double) i7) * dA2) + dA;
                    double d2 = d + dA2;
                    double d3 = d2 + dA2;
                    double[] dArr = new double[i4];
                    double d4 = dA;
                    while (i5 < i4) {
                        double dA3 = C3312cF0.a(31.25d * ((double) i5));
                        dArr[i5] = Math.max(0.0d, Math.min((dA3 - d) / (d2 - d), (d3 - dA3) / (d3 - d2)));
                        i5++;
                        i6 = 1;
                        c3045bF0Arr = c3045bF0Arr;
                        i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    }
                    C3045bF0[] c3045bF0Arr2 = c3045bF0Arr;
                    int i9 = i6;
                    int i10 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            i11 = -1;
                        } else if (dArr[i11] <= 0.0d) {
                            i11 += i9;
                            i10 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        }
                    }
                    int i12 = 255;
                    while (true) {
                        int i13 = i12 - 1;
                        if (dArr[i12] <= 0.0d) {
                            if (i13 < 0) {
                                i12 = -1;
                            } else {
                                i12 = i13;
                            }
                        }
                    }
                    if (i11 < 0) {
                        i = 0;
                        c3045bF0 = new C3045bF0(new double[0], 0);
                        i3 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        i2 = 1;
                    } else {
                        i = 0;
                        i2 = 1;
                        int i14 = i12 + 1;
                        i3 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        AbstractC5813lb3.d(i14, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                        c3045bF0 = new C3045bF0(Arrays.copyOfRange(dArr, i11, i14), i11);
                    }
                    c3045bF0Arr2[i7] = c3045bF0;
                    i7 += i2;
                    i4 = i3;
                    i5 = i;
                    i6 = i2;
                    dA = d4;
                    c3045bF0Arr = c3045bF0Arr2;
                }
                return c3045bF0Arr;
            case 5:
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(512);
                int[] iArr = new int[512];
                while (i5 < 512) {
                    iArr[i5] = Integer.reverse(i5) >>> (32 - iNumberOfTrailingZeros);
                    i5++;
                }
                return iArr;
            case 6:
                double[] dArr2 = new double[400];
                while (i5 < 400) {
                    dArr2[i5] = Math.pow(0.5d - (Math.cos((((double) i5) * 6.283185307179586d) / ((double) 399)) * 0.5d), 0.85d);
                    i5++;
                }
                return dArr2;
            case 7:
                double[] dArr3 = new double[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                while (i5 < 256) {
                    dArr3[i5] = Math.sin((((double) i5) * (-6.283185307179586d)) / ((double) 512));
                    i5++;
                }
                return dArr3;
            case 8:
                double[] dArr4 = new double[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                while (i5 < 256) {
                    dArr4[i5] = Math.cos((((double) i5) * (-6.283185307179586d)) / ((double) 512));
                    i5++;
                }
                return dArr4;
            case 9:
                return T03.h("", H53.Y);
            case 10:
                return T03.h(Boolean.FALSE, H53.Y);
            case 11:
                return T03.h(Boolean.FALSE, H53.Y);
            case 12:
                return T03.h(Boolean.FALSE, H53.Y);
            case TYPE_UINT32_VALUE:
                return new HI0(3, 0, false);
            case TYPE_ENUM_VALUE:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2989b3(8));
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                return scheduledThreadPoolExecutor;
            case TYPE_SFIXED32_VALUE:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(20L, timeUnit);
                c4005eq1.e(120L, timeUnit);
                c4005eq1.f(60L, timeUnit);
                return new C4273fq1(c4005eq1);
            case 16:
                return null;
            case TYPE_SINT32_VALUE:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present".toString());
            case TYPE_SINT64_VALUE:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return null;
            case 20:
                Paint paint = new Paint(1);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setFakeBoldText(true);
                return paint;
            case 21:
                C7781sx0 c7781sx0 = ZR0.Q;
                return T03.h("red", H53.Y);
            case 22:
                return R03.d(4);
            case 23:
                return R03.d(0);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return null;
            case 25:
                return Boolean.FALSE;
            case 26:
                return Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(9));
            case 27:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.j();
                return UG2.a;
            case 28:
                GD0 gd1 = MayaForegroundService.T5;
                C2544Yl2 c2544Yl2 = MayaForegroundService.z7;
                EnumC8815wn2 enumC8815wn2 = EnumC8815wn2.O;
                c2544Yl2.getClass();
                c2544Yl2.j(null, enumC8815wn2);
                return UG2.a;
            default:
                C2544Yl2 c2544Yl3 = MayaForegroundService.G7;
                Boolean bool = Boolean.FALSE;
                c2544Yl3.getClass();
                c2544Yl3.j(null, bool);
                OO0 oo0 = OO0.j;
                synchronized (oo0) {
                    oo0.g = false;
                    oo0.d = 0;
                    oo0.h = ((Number) oo0.a.a()).longValue() + 1800000;
                }
                return UG2.a;
        }
    }
}
