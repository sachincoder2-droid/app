package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Ze0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2618Ze0 extends HH0 implements InterfaceC0035Ai0 {
    public static final C2618Ze0 Q = new C2618Ze0(0, 0);
    public static final C2618Ze0 R = new C2618Ze0(0, 1);
    public static final C2618Ze0 S = new C2618Ze0(0, 2);
    public static final C2618Ze0 T = new C2618Ze0(0, 3);
    public static final C2618Ze0 U = new C2618Ze0(0, 4);
    public static final C2618Ze0 V = new C2618Ze0(0, 5);
    public static final C2618Ze0 W = new C2618Ze0(0, 6);
    public static final C2618Ze0 X = new C2618Ze0(0, 7);
    public static final C2618Ze0 Y = new C2618Ze0(0, 8);
    public static final C2618Ze0 Z = new C2618Ze0(0, 9);
    public static final C2618Ze0 a0 = new C2618Ze0(0, 10);
    public static final C2618Ze0 b0 = new C2618Ze0(0, 11);
    public static final C2618Ze0 c0 = new C2618Ze0(0, 12);
    public static final C2618Ze0 d0 = new C2618Ze0(0, 13);
    public static final C2618Ze0 e0 = new C2618Ze0(0, 14);
    public static final C2618Ze0 f0 = new C2618Ze0(0, 15);
    public static final C2618Ze0 g0 = new C2618Ze0(0, 16);
    public static final C2618Ze0 h0 = new C2618Ze0(0, 17);
    public static final C2618Ze0 i0 = new C2618Ze0(0, 18);
    public static final C2618Ze0 j0 = new C2618Ze0(0, 19);
    public static final C2618Ze0 k0 = new C2618Ze0(0, 20);
    public static final C2618Ze0 l0 = new C2618Ze0(0, 21);
    public static final C2618Ze0 m0 = new C2618Ze0(0, 22);
    public static final C2618Ze0 n0 = new C2618Ze0(0, 23);
    public static final C2618Ze0 o0 = new C2618Ze0(0, 24);
    public static final C2618Ze0 p0 = new C2618Ze0(0, 25);
    public static final C2618Ze0 q0 = new C2618Ze0(0, 26);
    public static final C2618Ze0 r0 = new C2618Ze0(0, 27);
    public static final C2618Ze0 s0 = new C2618Ze0(0, 28);
    public static final C2618Ze0 t0 = new C2618Ze0(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2618Ze0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return null;
            case 1:
                return Boolean.FALSE;
            case 2:
                return ug2;
            case 3:
                return LocalDate.now().toString();
            case 4:
                return T03.h("ludo", H53.Y);
            case 5:
                return Long.valueOf(System.currentTimeMillis());
            case 6:
                AtomicBoolean atomicBoolean = C1494Oj0.c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        nu1 = C1494Oj0.b.schedule(new Z9(), 2000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (OU1.a(nu1) != null) {
                        atomicBoolean.set(false);
                    }
                    break;
                }
                return ug2;
            case 7:
                C4005eq1 c4005eq1A = C4516gk0.b.a();
                c4005eq1A.c(30L, TimeUnit.SECONDS);
                return new C4273fq1(c4005eq1A);
            case 8:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(15L, timeUnit);
                c4005eq1.e(20L, timeUnit);
                c4005eq1.a(30L, timeUnit);
                return new C4273fq1(c4005eq1);
            case 9:
                C4005eq1 c4005eq1A2 = C4516gk0.b.a();
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                c4005eq1A2.a(12000L, timeUnit2);
                return AbstractC0094Ax.c(c4005eq1A2, 12000L, timeUnit2, c4005eq1A2);
            case 10:
                C4005eq1 c4005eq2 = new C4005eq1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c4005eq2.b(15L, timeUnit3);
                return AbstractC0094Ax.c(c4005eq2, 60L, timeUnit3, c4005eq2);
            case 11:
                return Long.valueOf(System.currentTimeMillis());
            case 12:
                return Boolean.FALSE;
            case TYPE_UINT32_VALUE:
                return Boolean.FALSE;
            case TYPE_ENUM_VALUE:
                C4005eq1 c4005eq3 = new C4005eq1();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c4005eq3.b(15L, timeUnit4);
                return AbstractC0094Ax.c(c4005eq3, 30L, timeUnit4, c4005eq3);
            case TYPE_SFIXED32_VALUE:
                C0432Ed1 c0432Ed1 = C8537vl0.b;
                C4005eq1 c4005eq1A3 = C0675Gm0.i().a();
                c4005eq1A3.h = false;
                c4005eq1A3.i = false;
                return new C4273fq1(c4005eq1A3);
            case 16:
                C4005eq1 c4005eq1A4 = C4516gk0.b.a();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                c4005eq1A4.b(15L, timeUnit5);
                c4005eq1A4.e(20L, timeUnit5);
                c4005eq1A4.a(35L, timeUnit5);
                c4005eq1A4.h = false;
                c4005eq1A4.i = false;
                return new C4273fq1(c4005eq1A4);
            case TYPE_SINT32_VALUE:
                C4005eq1 c4005eq4 = new C4005eq1();
                TimeUnit timeUnit6 = TimeUnit.SECONDS;
                c4005eq4.b(20L, timeUnit6);
                return AbstractC0094Ax.c(c4005eq4, 90L, timeUnit6, c4005eq4);
            case TYPE_SINT64_VALUE:
                return C3169bi0.s0;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C1562Pa0(5, AbstractC6885pb3.j("M29 66h22l-2-6H31z"), AbstractC6885pb3.j("M33 60c1-7 2-11 2-15-3-1-4-4-4-6 0-5 4-9 9-9 6 0 10 4 10 10 0 3-2 5-4 6 0 4 1 8 2 14z"));
            case 20:
                return new C2393Xa(16, AbstractC6820pM.i(new C5911ly1(AbstractC6885pb3.j("M39 39L32 32h14z"), new C8427vM(C0247Cj0.E)), new C5911ly1(AbstractC6885pb3.j("M39 39l7-7v14z"), new C8427vM(C0247Cj0.G)), new C5911ly1(AbstractC6885pb3.j("M39 39l7 7H32z"), new C8427vM(C0247Cj0.F)), new C5911ly1(AbstractC6885pb3.j("M39 39l-7 7V32z"), new C8427vM(C0247Cj0.D))));
            case 21:
                return new C5670l4(AbstractC6885pb3.j("M1 20h76M1 39h76M1 58h76M20 1v76M39 1v76M58 1v76"), AbstractC6885pb3.j("M18 70L48 14M30 74L60 18"), AbstractC6885pb3.j("M21 63l12 6M25 55l12 6M29 47l12 6M33 39l12 6M37 31l12 6M41 23l12 6"), AbstractC6885pb3.j("M62 10c-12 4 2 14-10 20s-2 18-14 22-10 16-24 16"), 12);
            case 22:
                C0453Ei2 c0453Ei2 = C0787Ho0.a;
                float f = 24;
                C6450nz0 c6450nz0 = new C6450nz0("gz_back", f, f, 24.0f, 24.0f, 0L, 0, true, 96);
                C0787Ho0.c(c6450nz0, "M15 5l-7 7 7 7", 2.4f);
                return c6450nz0.b();
            case 23:
                C0453Ei2 c0453Ei3 = C0787Ho0.a;
                float f2 = 24;
                C6450nz0 c6450nz1 = new C6450nz0("gz_forward", f2, f2, 24.0f, 24.0f, 0L, 0, true, 96);
                C0787Ho0.c(c6450nz1, "M9 5l7 7-7 7", 2.4f);
                return c6450nz1.b();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C0453Ei2 c0453Ei4 = C0787Ho0.a;
                float f3 = 24;
                C6450nz0 c6450nz2 = new C6450nz0("gz_friends", f3, f3, 24.0f, 24.0f, 0L, 0, false, 96);
                C0787Ho0.c(c6450nz2, C0787Ho0.a(9.0f, 8.0f, 3.5f), 2.0f);
                C0787Ho0.c(c6450nz2, "M2.5 19c.8-3.4 3.3-5.2 6.5-5.2s5.7 1.8 6.5 5.2", 2.0f);
                C0787Ho0.c(c6450nz2, C0787Ho0.a(17.0f, 9.0f, 2.6f), 2.0f);
                C0787Ho0.c(c6450nz2, "M16 13.9c2.6-.2 4.8 1.2 5.5 4.1", 2.0f);
                return c6450nz2.b();
            case 25:
                C0453Ei2 c0453Ei5 = C0787Ho0.a;
                float f4 = 24;
                C6450nz0 c6450nz3 = new C6450nz0("gz_more", f4, f4, 24.0f, 24.0f, 0L, 0, false, 96);
                C0787Ho0.b(c6450nz3, C0787Ho0.a(12.0f, 5.0f, 2.0f));
                C0787Ho0.b(c6450nz3, C0787Ho0.a(12.0f, 12.0f, 2.0f));
                C0787Ho0.b(c6450nz3, C0787Ho0.a(12.0f, 19.0f, 2.0f));
                return c6450nz3.b();
            case 26:
                C0453Ei2 c0453Ei6 = C0787Ho0.a;
                float f5 = 24;
                C6450nz0 c6450nz4 = new C6450nz0("gz_play", f5, f5, 24.0f, 24.0f, 0L, 0, false, 96);
                C0787Ho0.b(c6450nz4, "M7 4.5v15l13-7.5z");
                return c6450nz4.b();
            case 27:
                C0453Ei2 c0453Ei7 = C0787Ho0.a;
                float f6 = 24;
                C6450nz0 c6450nz5 = new C6450nz0("gz_plus", f6, f6, 24.0f, 24.0f, 0L, 0, false, 96);
                C0787Ho0.c(c6450nz5, "M12 5v14M5 12h14", 2.4f);
                return c6450nz5.b();
            case 28:
                C0453Ei2 c0453Ei8 = C0787Ho0.a;
                float f7 = 24;
                C6450nz0 c6450nz6 = new C6450nz0("gz_send", f7, f7, 24.0f, 24.0f, 0L, 0, true, 96);
                C0787Ho0.b(c6450nz6, "M3.5 11.2L20 4l-7.2 16.5-2.1-7.2z");
                return c6450nz6.b();
            default:
                C0453Ei2 c0453Ei9 = C0787Ho0.a;
                float f8 = 24;
                C6450nz0 c6450nz7 = new C6450nz0("gz_shield", f8, f8, 24.0f, 24.0f, 0L, 0, false, 96);
                C0787Ho0.c(c6450nz7, "M12 3l8 3v6c0 5-3.5 8-8 9-4.5-1-8-4-8-9V6z", 2.0f);
                return c6450nz7.b();
        }
    }
}
