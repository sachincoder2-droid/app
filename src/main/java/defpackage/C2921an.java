package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2921an extends HH0 implements InterfaceC0035Ai0 {
    public static final C2921an Q = new C2921an(0, 0);
    public static final C2921an R = new C2921an(0, 1);
    public static final C2921an S = new C2921an(0, 2);
    public static final C2921an T = new C2921an(0, 3);
    public static final C2921an U = new C2921an(0, 4);
    public static final C2921an V = new C2921an(0, 5);
    public static final C2921an W = new C2921an(0, 6);
    public static final C2921an X = new C2921an(0, 7);
    public static final C2921an Y = new C2921an(0, 8);
    public static final C2921an Z = new C2921an(0, 9);
    public static final C2921an a0 = new C2921an(0, 10);
    public static final C2921an b0 = new C2921an(0, 11);
    public static final C2921an c0 = new C2921an(0, 12);
    public static final C2921an d0 = new C2921an(0, 13);
    public static final C2921an e0 = new C2921an(0, 14);
    public static final C2921an f0 = new C2921an(0, 15);
    public static final C2921an g0 = new C2921an(0, 16);
    public static final C2921an h0 = new C2921an(0, 17);
    public static final C2921an i0 = new C2921an(0, 18);
    public static final C2921an j0 = new C2921an(0, 19);
    public static final C2921an k0 = new C2921an(0, 20);
    public static final C2921an l0 = new C2921an(0, 21);
    public static final C2921an m0 = new C2921an(0, 22);
    public static final C2921an n0 = new C2921an(0, 23);
    public static final C2921an o0 = new C2921an(0, 24);
    public static final C2921an p0 = new C2921an(0, 25);
    public static final C2921an q0 = new C2921an(0, 26);
    public static final C2921an r0 = new C2921an(0, 27);
    public static final C2921an s0 = new C2921an(0, 28);
    public static final C2921an t0 = new C2921an(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2921an(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int i = 1;
        int i2 = 0;
        UG2 ug2 = UG2.a;
        InterfaceC4174fU interfaceC4174fU = null;
        switch (this.P) {
            case 0:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(12L, timeUnit);
                return AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
            case 1:
                C4005eq1 c4005eq2 = new C4005eq1();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c4005eq2.b(20L, timeUnit2);
                return AbstractC0094Ax.c(c4005eq2, 60L, timeUnit2, c4005eq2);
            case 2:
                C4005eq1 c4005eq3 = new C4005eq1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c4005eq3.b(10L, timeUnit3);
                return AbstractC0094Ax.c(c4005eq3, 15L, timeUnit3, c4005eq3);
            case 3:
                return null;
            case 4:
                C2713a11.d.i(null);
                return ug2;
            case 5:
                return T03.h("", H53.Y);
            case 6:
                return T03.h(Boolean.FALSE, H53.Y);
            case 7:
                return T03.h(Boolean.FALSE, H53.Y);
            case 8:
                C4005eq1 c4005eq4 = new C4005eq1();
                c4005eq4.b(2L, TimeUnit.SECONDS);
                c4005eq4.a(3000L, TimeUnit.MILLISECONDS);
                return new C4273fq1(c4005eq4);
            case 9:
                return Boolean.FALSE;
            case 10:
                int i3 = AbstractC2065Tw.a;
                byte[] bArr = new byte[6];
                new SecureRandom().nextBytes(bArr);
                return AbstractC0450Ei.D(bArr, "", null, null, C9616zn.i0, 30);
            case 11:
                return Long.valueOf(((long) C4098fB.g.g(0, 600)) + 700);
            case 12:
                return new C0340Dg1(16);
            case TYPE_UINT32_VALUE:
                return new C0340Dg1(17);
            case TYPE_ENUM_VALUE:
                return new C0340Dg1(16);
            case TYPE_SFIXED32_VALUE:
                return new C0340Dg1(16);
            case 16:
                return R03.d(0);
            case TYPE_SINT32_VALUE:
                C9203yF c9203yF = C9203yF.a;
                C2020Tk2 c2020Tk2 = C9203yF.r;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                c9203yF.B(JE.a);
                return ug2;
            case TYPE_SINT64_VALUE:
                C9203yF c9203yF2 = C9203yF.a;
                C9203yF.i(new C6528oG(i, i2, interfaceC4174fU));
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C9203yF c9203yF3 = C9203yF.a;
                C9203yF.i(new C6528oG(i, 3, interfaceC4174fU));
                return ug2;
            case 20:
                C9203yF c9203yF4 = C9203yF.a;
                C9203yF.i(new C6528oG(i, 4, interfaceC4174fU));
                return ug2;
            case 21:
                return Boolean.FALSE;
            case 22:
                return BM.e();
            case 23:
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                GD0 gd0 = MayaForegroundService.T5;
                C2544Yl2 c2544Yl2 = MayaForegroundService.B7;
                Q50 q50 = Q50.O;
                c2544Yl2.getClass();
                c2544Yl2.j(null, q50);
                return ug2;
            case 25:
                return new HI0(2, 0, true);
            case 26:
            case 27:
                return null;
            case 28:
                CQ.b("LocalAutofillTree");
                throw null;
            default:
                CQ.b("LocalClipboardManager");
                throw null;
        }
    }
}
