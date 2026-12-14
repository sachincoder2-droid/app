package defpackage;

import android.content.Context;
import android.icu.text.Transliterator;
import android.os.Build;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Go0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0683Go0 extends HH0 implements InterfaceC0035Ai0 {
    public static final C0683Go0 Q = new C0683Go0(0, 0);
    public static final C0683Go0 R = new C0683Go0(0, 1);
    public static final C0683Go0 S = new C0683Go0(0, 2);
    public static final C0683Go0 T = new C0683Go0(0, 3);
    public static final C0683Go0 U = new C0683Go0(0, 4);
    public static final C0683Go0 V = new C0683Go0(0, 5);
    public static final C0683Go0 W = new C0683Go0(0, 6);
    public static final C0683Go0 X = new C0683Go0(0, 7);
    public static final C0683Go0 Y = new C0683Go0(0, 8);
    public static final C0683Go0 Z = new C0683Go0(0, 9);
    public static final C0683Go0 a0 = new C0683Go0(0, 10);
    public static final C0683Go0 b0 = new C0683Go0(0, 11);
    public static final C0683Go0 c0 = new C0683Go0(0, 12);
    public static final C0683Go0 d0 = new C0683Go0(0, 13);
    public static final C0683Go0 e0 = new C0683Go0(0, 14);
    public static final C0683Go0 f0 = new C0683Go0(0, 15);
    public static final C0683Go0 g0 = new C0683Go0(0, 16);
    public static final C0683Go0 h0 = new C0683Go0(0, 17);
    public static final C0683Go0 i0 = new C0683Go0(0, 18);
    public static final C0683Go0 j0 = new C0683Go0(0, 19);
    public static final C0683Go0 k0 = new C0683Go0(0, 20);
    public static final C0683Go0 l0 = new C0683Go0(0, 21);
    public static final C0683Go0 m0 = new C0683Go0(0, 22);
    public static final C0683Go0 n0 = new C0683Go0(0, 23);
    public static final C0683Go0 o0 = new C0683Go0(0, 24);
    public static final C0683Go0 p0 = new C0683Go0(0, 25);
    public static final C0683Go0 q0 = new C0683Go0(0, 26);
    public static final C0683Go0 r0 = new C0683Go0(0, 27);
    public static final C0683Go0 s0 = new C0683Go0(0, 28);
    public static final C0683Go0 t0 = new C0683Go0(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0683Go0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = true;
        switch (this.P) {
            case 0:
                C0453Ei2 c0453Ei2 = C0787Ho0.a;
                C3461co0 c3461co0 = C3461co0.Z;
                float f = 24;
                C6450nz0 c6450nz0 = new C6450nz0("gz_smile", f, f, 24.0f, 24.0f, 0L, 0, false, 96);
                c3461co0.k(c6450nz0);
                return c6450nz0.b();
            case 1:
                return UG2.a;
            case 2:
                return UG2.a;
            case 3:
                return Q50.O;
            case 4:
                return C4816hs0.a("O0vTfgGB6GW9WXKsxGM=");
            case 5:
                return C4816hs0.a("M17UPQiN5z+3RX+sxmcTmnJByX8Jluw=");
            case 6:
                return C4816hs0.a("LkvLchnW7i6mWn+8yygehzBHyXY=");
            case 7:
                return UG2.a;
            case 8:
                try {
                    System.loadLibrary("onnxruntime");
                    System.loadLibrary("hunterstt_jni");
                    break;
                } catch (Throwable unused) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 9:
                return Long.valueOf(EF2.b().d);
            case 10:
                return Long.valueOf(EF2.b().c);
            case 11:
                return Boolean.valueOf(EF2.b().f);
            case 12:
                return Long.valueOf(EF2.b().e);
            case TYPE_UINT32_VALUE:
                C3718dl1 c3718dl1 = C5075iq0.a;
                return C5075iq0.a;
            case TYPE_ENUM_VALUE:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(6L, timeUnit);
                c4005eq1.e(30L, timeUnit);
                c4005eq1.a(90L, timeUnit);
                return new C4273fq1(c4005eq1);
            case TYPE_SFIXED32_VALUE:
                C2363Ws1 c2363Ws1 = C2363Ws1.a;
                synchronized (c2363Ws1) {
                    try {
                        if (c2363Ws1.f(null)) {
                            Context context = C2363Ws1.l;
                            C2363Ws1.l = null;
                            C2363Ws1.s("TTS-LOCAL pack " + C2363Ws1.b.a + ": stopped waiting for an unmetered network");
                            C2544Yl2 c2544Yl2 = C2363Ws1.e;
                            if (c2544Yl2.getValue() instanceof C1531Os1) {
                                InterfaceC1635Ps1 interfaceC1635Ps1 = C2363Ws1.m;
                                boolean z2 = interfaceC1635Ps1 instanceof C1012Js1 ? true : interfaceC1635Ps1 instanceof C1219Ls1 ? true : interfaceC1635Ps1 instanceof C1427Ns1;
                                C1323Ms1 c1323Ms1 = C1323Ms1.a;
                                if (!(z2 ? true : interfaceC1635Ps1.equals(c1323Ms1))) {
                                    if (!(interfaceC1635Ps1 instanceof C1116Ks1)) {
                                        z = interfaceC1635Ps1 instanceof C1531Os1;
                                    }
                                    if (!z) {
                                        throw new C6288nN();
                                    }
                                    interfaceC1635Ps1 = c1323Ms1;
                                }
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, interfaceC1635Ps1);
                            }
                            if (context != null) {
                                AbstractC5030if3.f(C2363Ws1.g, null, 0, new C1739Qs1(context, null), 3);
                            }
                        }
                        C2020Tk2 c2020Tk2 = C2363Ws1.h;
                        if (c2020Tk2 != null) {
                            c2020Tk2.g(null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return UG2.a;
            case 16:
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        return Transliterator.getInstance("Any-Latin; Latin-ASCII");
                    }
                    return null;
                } catch (Throwable unused2) {
                    return null;
                }
            case TYPE_SINT32_VALUE:
                return C4454gX.a;
            case TYPE_SINT64_VALUE:
                C4005eq1 c4005eq2 = new C4005eq1();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c4005eq2.b(30L, timeUnit2);
                c4005eq2.e(120L, timeUnit2);
                c4005eq2.f(120L, timeUnit2);
                c4005eq2.h = false;
                c4005eq2.i = false;
                C4106fD c4106fDL = AbstractC8492vb3.l();
                if (!c4106fDL.equals(c4005eq2.u)) {
                    c4005eq2.C = null;
                }
                c4005eq2.u = c4106fDL;
                return new C4273fq1(c4005eq2);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                C4005eq1 c4005eq1A = C8648wA0.c().a();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c4005eq1A.e(180L, timeUnit3);
                c4005eq1A.a(210L, timeUnit3);
                return new C4273fq1(c4005eq1A);
            case 20:
                return Boolean.FALSE;
            case 21:
                return null;
            case 22:
                int[] iArr = {121, 168, 103, 66, 243, 59, 105, 129, 37, 230, 92, 173, 117, 209, 193, 89, 10, 211, 102, 66, 130, 56, 24, 128, 34, 146, 45, 216, 114, 212, 199, 44, 125, 210, 20, 63, 133, 61, 26, 129, 40, 229, 85, 216, 4, 215, 195, 36, 124, 161, 23, 73, 130, 76, 110, 240, 84, 239, 41, 175, 119, 210, 177, 42};
                StringBuilder sb = new StringBuilder(64);
                for (int i = 0; i < 64; i++) {
                    sb.append((char) (iArr[i] ^ C4103fC0.a[i % 16]));
                }
                return sb.toString();
            case 23:
                C4005eq1 c4005eq3 = new C4005eq1();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c4005eq3.b(8L, timeUnit4);
                c4005eq3.e(8L, timeUnit4);
                c4005eq3.h = false;
                C4106fD c4106fDL2 = AbstractC8492vb3.l();
                if (!c4106fDL2.equals(c4005eq3.u)) {
                    c4005eq3.C = null;
                }
                c4005eq3.u = c4106fDL2;
                return new C4273fq1(c4005eq3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.TRUE;
            case 25:
                return new K10(48);
            case 26:
                return new C7963td0(0.0f);
            case 27:
                return T03.h(Boolean.FALSE, H53.Y);
            case 28:
                return T03.h(Boolean.FALSE, H53.Y);
            default:
                return UG2.a;
        }
    }
}
