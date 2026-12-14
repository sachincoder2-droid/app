package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;

/* JADX INFO: renamed from: co0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3461co0 extends HH0 implements InterfaceC0139Bi0 {
    public static final C3461co0 Q = new C3461co0(1, 0);
    public static final C3461co0 R = new C3461co0(1, 1);
    public static final C3461co0 S = new C3461co0(1, 2);
    public static final C3461co0 T = new C3461co0(1, 3);
    public static final C3461co0 U = new C3461co0(1, 4);
    public static final C3461co0 V = new C3461co0(1, 5);
    public static final C3461co0 W = new C3461co0(1, 6);
    public static final C3461co0 X = new C3461co0(1, 7);
    public static final C3461co0 Y = new C3461co0(1, 8);
    public static final C3461co0 Z = new C3461co0(1, 9);
    public static final C3461co0 a0 = new C3461co0(1, 10);
    public static final C3461co0 b0 = new C3461co0(1, 11);
    public static final C3461co0 c0 = new C3461co0(1, 12);
    public static final C3461co0 d0 = new C3461co0(1, 13);
    public static final C3461co0 e0 = new C3461co0(1, 14);
    public static final C3461co0 f0 = new C3461co0(1, 15);
    public static final C3461co0 g0 = new C3461co0(1, 16);
    public static final C3461co0 h0 = new C3461co0(1, 17);
    public static final C3461co0 i0 = new C3461co0(1, 18);
    public static final C3461co0 j0 = new C3461co0(1, 19);
    public static final C3461co0 k0 = new C3461co0(1, 20);
    public static final C3461co0 l0 = new C3461co0(1, 21);
    public static final C3461co0 m0 = new C3461co0(1, 22);
    public static final C3461co0 n0 = new C3461co0(1, 23);
    public static final C3461co0 o0 = new C3461co0(1, 24);
    public static final C3461co0 p0 = new C3461co0(1, 25);
    public static final C3461co0 q0 = new C3461co0(1, 26);
    public static final C3461co0 r0 = new C3461co0(1, 27);
    public static final C3461co0 s0 = new C3461co0(1, 28);
    public static final C3461co0 t0 = new C3461co0(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3461co0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        long j;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return ug2;
            case 1:
                return ug2;
            case 2:
                return ug2;
            case 3:
                return ug2;
            case 4:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fC = interfaceC2990b30.C(1);
                InterfaceC2990b30.e0(interfaceC2990b30, C0247Cj0.g, R73.a(0.0f, C2088Ub2.b(interfaceC2990b30.d()) - fC), AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b30.d()), fC), 0.0f, null, 120);
                return ug2;
            case 5:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case 6:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                InterfaceC2990b30.e0(interfaceC2990b31, C0247Cj0.g, 0L, AbstractC4986iW.a(C2088Ub2.d(interfaceC2990b31.d()), interfaceC2990b31.C(1)), 0.0f, null, 120);
                return ug2;
            case 7:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case 8:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case 9:
                C6450nz0 c6450nz0 = (C6450nz0) obj;
                C0787Ho0.c(c6450nz0, C0787Ho0.a(12.0f, 12.0f, 9.0f), 2.0f);
                C0787Ho0.c(c6450nz0, "M8.5 14.5c1 1.3 2.2 2 3.5 2s2.5-.7 3.5-2", 2.0f);
                Iterator it = AbstractC6820pM.i(Float.valueOf(9.0f), Float.valueOf(15.0f)).iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    C0787Ho0.b(c6450nz0, C0787Ho0.a(fFloatValue, 10.0f, 0.8f));
                    C0787Ho0.c(c6450nz0, C0787Ho0.a(fFloatValue, 10.0f, 0.8f), 2.0f);
                }
                return ug2;
            case 10:
                InterfaceC2990b30 interfaceC2990b32 = (InterfaceC2990b30) obj;
                float fC2 = interfaceC2990b32.C(AbstractC0039Aj0.Z);
                float fC3 = (C2088Ub2.c(interfaceC2990b32.d()) / 2.0f) - (fC2 / 2.0f);
                float f = (float) (((double) fC3) * 6.283185307179586d);
                float fMax = f / Math.max(4, AbstractC7404rY0.l(f / (5.0f * fC2)));
                interfaceC2990b32.G(C0247Cj0.h, fC3, (120 & 4) != 0 ? interfaceC2990b32.b0() : R73.a(C2088Ub2.d(interfaceC2990b32.d()) / 2.0f, C2088Ub2.b(interfaceC2990b32.d()) / 2.0f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : new C8279un2(fC2, 0.0f, 0, 0, Ki3.q(new float[]{0.6f * fMax, fMax * 0.4f}), 14), null, 3);
                return ug2;
            case 11:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case 12:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case TYPE_UINT32_VALUE:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case TYPE_ENUM_VALUE:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                return ug2;
            case 16:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case TYPE_SINT32_VALUE:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case TYPE_SINT64_VALUE:
                AbstractC8084u42.f((C5137j42) obj);
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ug2;
            case 20:
                return ug2;
            case 21:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case 22:
                InterfaceC2990b30 interfaceC2990b33 = (InterfaceC2990b30) obj;
                float fD = C2088Ub2.d(interfaceC2990b33.d());
                float fB = C2088Ub2.b(interfaceC2990b33.d());
                C1461Ob c1461ObA = AbstractC7148qa3.a();
                c1461ObA.i(0.0f, 0.0f);
                c1461ObA.h(fD, 0.0f);
                float f2 = 0.4f * fB;
                c1461ObA.h(fD, f2);
                float f3 = 0.58f * fB;
                c1461ObA.h(0.0f, f3);
                c1461ObA.e();
                C1461Ob c1461ObA2 = AbstractC7148qa3.a();
                c1461ObA2.i(0.0f, f3);
                c1461ObA2.h(fD, f2);
                c1461ObA2.h(fD, fB);
                c1461ObA2.h(0.0f, fB);
                c1461ObA2.e();
                InterfaceC2990b30.Q(interfaceC2990b33, c1461ObA, C0247Cj0.f0, null, 60);
                InterfaceC2990b30.Q(interfaceC2990b33, c1461ObA2, C0247Cj0.g0, null, 60);
                float f4 = fB * 0.49f;
                float fC4 = interfaceC2990b33.C(AbstractC0039Aj0.x0);
                float fC5 = interfaceC2990b33.C(10);
                long jA = R73.a(fD / 2.0f, f4);
                C7398rW2 c7398rW2H = interfaceC2990b33.H();
                long jC = c7398rW2H.C();
                c7398rW2H.t().o();
                try {
                    ((LW1) c7398rW2H.P).I(-12.5f, jA);
                    long j2 = C0247Cj0.n;
                    long jA2 = R73.a(-fC5, f4 - (fC4 / 2.0f));
                    long jA3 = AbstractC4986iW.a((2 * fC5) + fD, fC4);
                    j = jC;
                    try {
                        InterfaceC2990b30.e0(interfaceC2990b33, j2, jA2, jA3, 0.0f, null, 120);
                        AbstractC3708dj.p(c7398rW2H, j);
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC3708dj.p(c7398rW2H, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jC;
                }
                break;
            case 23:
                AbstractC8084u42.d((C5137j42) obj);
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC8084u42.f((C5137j42) obj);
                return ug2;
            case 25:
                return ug2;
            case 26:
                return ug2;
            case 27:
                ((QU1) obj).b(0.0f);
                return ug2;
            case 28:
                return ((C3469cq0) obj).a;
            default:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                return (((Boolean) c5911ly1.O).booleanValue() ? "Maya: " : "User: ").concat(AbstractC5868ln2.p0(220, AbstractC5868ln2.s0((String) c5911ly1.P).toString().replace('\n', ' ')));
        }
    }
}
