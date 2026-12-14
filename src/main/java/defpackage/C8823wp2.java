package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: wp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8823wp2 extends HH0 implements InterfaceC0035Ai0 {
    public static final C8823wp2 Q = new C8823wp2(0, 0);
    public static final C8823wp2 R = new C8823wp2(0, 1);
    public static final C8823wp2 S = new C8823wp2(0, 2);
    public static final C8823wp2 T = new C8823wp2(0, 3);
    public static final C8823wp2 U = new C8823wp2(0, 4);
    public static final C8823wp2 V = new C8823wp2(0, 5);
    public static final C8823wp2 W = new C8823wp2(0, 6);
    public static final C8823wp2 X = new C8823wp2(0, 7);
    public static final C8823wp2 Y = new C8823wp2(0, 8);
    public static final C8823wp2 Z = new C8823wp2(0, 9);
    public static final C8823wp2 a0 = new C8823wp2(0, 10);
    public static final C8823wp2 b0 = new C8823wp2(0, 11);
    public static final C8823wp2 c0 = new C8823wp2(0, 12);
    public static final C8823wp2 d0 = new C8823wp2(0, 13);
    public static final C8823wp2 e0 = new C8823wp2(0, 14);
    public static final C8823wp2 f0 = new C8823wp2(0, 15);
    public static final C8823wp2 g0 = new C8823wp2(0, 16);
    public static final C8823wp2 h0 = new C8823wp2(0, 17);
    public static final C8823wp2 i0 = new C8823wp2(0, 18);
    public static final C8823wp2 j0 = new C8823wp2(0, 19);
    public static final C8823wp2 k0 = new C8823wp2(0, 20);
    public static final C8823wp2 l0 = new C8823wp2(0, 21);
    public static final C8823wp2 m0 = new C8823wp2(0, 22);
    public static final C8823wp2 n0 = new C8823wp2(0, 23);
    public static final C8823wp2 o0 = new C8823wp2(0, 24);
    public static final C8823wp2 p0 = new C8823wp2(0, 25);
    public static final C8823wp2 q0 = new C8823wp2(0, 26);
    public static final C8823wp2 r0 = new C8823wp2(0, 27);
    public static final C8823wp2 s0 = new C8823wp2(0, 28);
    public static final C8823wp2 t0 = new C8823wp2(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8823wp2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = false;
        switch (this.P) {
            case 0:
                return new K10(0);
            case 1:
                return T03.h(EnumC4305fy1.O, H53.Y);
            case 2:
                return S03.e(0L);
            case 3:
                return R03.d(1);
            case 4:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(15L, timeUnit);
                return AbstractC0094Ax.c(c4005eq1, 15L, timeUnit, c4005eq1);
            case 5:
                return AbstractC8138uG2.a;
            case 6:
                return new WB0(0L);
            case 7:
                return VA2.b;
            case 8:
                return UG2.a;
            case 9:
                return Q50.O;
            case 10:
                List listA = FB2.a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    int i = ((EB2) obj).b;
                    if (i == 1 || i == 2) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((EB2) it.next()).a);
                }
                return B52.g(AbstractC6552oM.t0(arrayList2), B52.i("find_tool", "run_tool", "wait", "wait_for_screen_text", "read_screen_elements", "read_screen_text", "take_screenshot", "get_lock_state", "get_current_time"));
            case 11:
                return Boolean.FALSE;
            case 12:
                return UG2.a;
            case TYPE_UINT32_VALUE:
                return EF2.b();
            case TYPE_ENUM_VALUE:
                EnumC7097qO0 enumC7097qO0 = AbstractC8070u13.b;
                if (enumC7097qO0 == null) {
                    enumC7097qO0 = AbstractC8070u13.a;
                }
                return Long.valueOf(enumC7097qO0.O);
            case TYPE_SFIXED32_VALUE:
                EnumC7097qO0 enumC7097qO1 = AbstractC8070u13.b;
                if (enumC7097qO1 == null) {
                    enumC7097qO1 = AbstractC8070u13.a;
                }
                return Long.valueOf(enumC7097qO1.P);
            case 16:
                EnumC7097qO0 enumC7097qO2 = AbstractC8070u13.b;
                if (enumC7097qO2 == null) {
                    enumC7097qO2 = AbstractC8070u13.a;
                }
                return Long.valueOf(enumC7097qO2.Q);
            case TYPE_SINT32_VALUE:
                EnumC7097qO0 enumC7097qO3 = AbstractC8070u13.b;
                if (enumC7097qO3 == null) {
                    enumC7097qO3 = AbstractC8070u13.a;
                }
                long j = enumC7097qO3.R;
                if (j <= 0) {
                    j = enumC7097qO3.O;
                }
                return Long.valueOf(j);
            case TYPE_SINT64_VALUE:
                C3701dh2 c3701dh2 = new C3701dh2(C2288Vz2.p0);
                c3701dh2.d();
                return c3701dh2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                try {
                    System.loadLibrary("onnxruntime");
                    System.loadLibrary("turndetector_jni");
                    z = true;
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(z);
            case 20:
                UH0 uh0 = UH0.a;
                return Long.valueOf(UH0.c);
            case 21:
                return Boolean.valueOf(UH0.d(UH0.a, 0L, 3) != null);
            case 22:
                UH0 uh1 = UH0.a;
                return Long.valueOf(UH0.c);
            case 23:
                return new C7334rG2(AbstractC7870tG2.d, AbstractC7870tG2.e, AbstractC7870tG2.f, AbstractC7870tG2.g, AbstractC7870tG2.h, AbstractC7870tG2.i, AbstractC7870tG2.m, AbstractC7870tG2.n, AbstractC7870tG2.o, AbstractC7870tG2.a, AbstractC7870tG2.b, AbstractC7870tG2.c, AbstractC7870tG2.j, AbstractC7870tG2.k, AbstractC7870tG2.l);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                C4005eq1 c4005eq1A = C8648wA0.c().a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c4005eq1A.b(8L, timeUnit2);
                c4005eq1A.e(30L, timeUnit2);
                c4005eq1A.a(90L, timeUnit2);
                return new C4273fq1(c4005eq1A);
            case 25:
                return AbstractC6552oM.k0(AbstractC6552oM.c0(AbstractC6535oH2.e, AbstractC6535oH2.d), new O92(17));
            case 26:
                C4005eq1 c4005eq2 = new C4005eq1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c4005eq2.b(20L, timeUnit3);
                c4005eq2.e(45L, timeUnit3);
                c4005eq2.h = true;
                c4005eq2.i = true;
                return new C4273fq1(c4005eq2);
            case 27:
                return UG2.a;
            case 28:
                C4005eq1 c4005eq1A2 = C4516gk0.b.a();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c4005eq1A2.b(20L, timeUnit4);
                return AbstractC0094Ax.c(c4005eq1A2, 90L, timeUnit4, c4005eq1A2);
            default:
                C4005eq1 c4005eq3 = new C4005eq1();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                c4005eq3.b(20L, timeUnit5);
                return AbstractC0094Ax.c(c4005eq3, 60L, timeUnit5, c4005eq3);
        }
    }
}
