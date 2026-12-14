package defpackage;

import android.view.View;
import androidx.compose.ui.viewinterop.a;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class B1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(C4084f8 c4084f8, C5412k6 c5412k6, int i) {
        super(2);
        this.P = 3;
        C6724p01 c6724p01 = C6724p01.p0;
        this.S = c4084f8;
        this.Q = c5412k6;
        this.R = i;
        this.T = c6724p01;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                AbstractC4624h83.e((InterfaceC6289nN0) this.S, (InterfaceC0139Bi0) this.T, (InterfaceC0035Ai0) this.Q, (C7639sQ) obj, iE);
                return UG2.a;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.T;
                G83.f((EnumC8612w3) this.S, interfaceC0035Ai0, interfaceC0035Ai1, (C7639sQ) obj, iE2);
                return UG2.a;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                L83.o((String) this.S, (G3) ((InterfaceC0139Bi0) this.T), (InterfaceC0139Bi0) this.Q, (C7639sQ) obj, iE3);
                return UG2.a;
            case 3:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean z = ((C5412k6) this.Q).e;
                C4084f8 c4084f8 = (C4084f8) this.S;
                boolean zB = c4084f8.b();
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.T;
                if (!zB) {
                    return new X7(c4084f8.a.b, c4084f8.b, str, z, this.R, zBooleanValue, null, null, 15000L, interfaceC0139Bi0, 192);
                }
                return new X7(C8933xE1.f(), "", str, z, 0, false, C8933xE1.a, Collections.singletonMap("X-Maya-Purpose", "brain"), 15000L, interfaceC0139Bi0, 48);
            case 4:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.R | 1);
                InterfaceC2455Xp1 interfaceC2455Xp1 = (InterfaceC2455Xp1) this.S;
                JN jn = (JN) ((InterfaceC0555Fi0) this.Q);
                AbstractC7951ta3.a(interfaceC2455Xp1, (X8) this.T, jn, (C7639sQ) obj, iE4);
                return UG2.a;
            case 5:
                ((Number) obj2).intValue();
                int iE5 = Gf3.e(this.R | 1);
                InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.Q;
                a.a((InterfaceC0139Bi0) this.T, (InterfaceC3170bi1) this.S, interfaceC0139Bi1, (C7639sQ) obj, iE5);
                return UG2.a;
            case 6:
                ((Number) obj2).intValue();
                int iE6 = Gf3.e(this.R | 1);
                AbstractC8492vb3.a((DV0) ((InterfaceC0035Ai0) this.Q), (DV0) ((InterfaceC0035Ai0) this.S), (InterfaceC3170bi1) this.T, (C7639sQ) obj, iE6);
                return UG2.a;
            case 7:
                ((Number) obj2).intValue();
                int iE7 = Gf3.e(this.R | 1);
                C2641Zk c2641Zk = (C2641Zk) this.T;
                AH2 ah2 = (AH2) this.Q;
                AbstractC5016ic3.c((C2017Tk) this.S, c2641Zk, ah2, (C7639sQ) obj, iE7);
                return UG2.a;
            case 8:
                ((Number) obj2).intValue();
                int iE8 = Gf3.e(this.R | 1);
                C5286jd2 c5286jd2 = (C5286jd2) this.S;
                C8637w8 c8637w8 = (C8637w8) ((InterfaceC0035Ai0) this.T);
                AbstractC1629Pr.d(c5286jd2, (InterfaceC0035Ai0) this.Q, c8637w8, (C7639sQ) obj, iE8);
                return UG2.a;
            case 9:
                ((Number) obj2).intValue();
                int iE9 = Gf3.e(this.R | 1);
                String str2 = (String) this.T;
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.Q;
                Dg3.g((EnumC4366gB) this.S, str2, interfaceC0555Fi0, (C7639sQ) obj, iE9);
                return UG2.a;
            case 10:
                ((Number) obj2).intValue();
                int iE10 = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) this.T;
                AbstractC5307jh3.r((ME) this.S, interfaceC0035Ai2, interfaceC0035Ai3, (C7639sQ) obj, iE10);
                return UG2.a;
            case 11:
                ((Number) obj2).intValue();
                int iE11 = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) this.Q;
                InterfaceC0763Hi0 interfaceC0763Hi0 = (InterfaceC0763Hi0) this.T;
                AbstractC5307jh3.g((C9471zF) this.S, interfaceC0035Ai4, interfaceC0763Hi0, (C7639sQ) obj, iE11);
                return UG2.a;
            case 12:
                ((Number) obj2).intValue();
                int iE12 = Gf3.e(this.R | 1);
                InterfaceC0035Ai0 interfaceC0035Ai5 = (InterfaceC0035Ai0) this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai6 = (InterfaceC0035Ai0) this.T;
                AbstractC5307jh3.n((PE) this.S, interfaceC0035Ai5, interfaceC0035Ai6, (C7639sQ) obj, iE12);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                int iE13 = Gf3.e(this.R) | 1;
                Object obj3 = this.T;
                Object obj4 = this.Q;
                ((JN) this.S).f(obj3, obj4, (C7639sQ) obj, iE13);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                int iE14 = Gf3.e(this.R | 1);
                C0426Ec c0426Ec = (C0426Ec) this.T;
                InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) this.Q;
                CQ.a((InterfaceC1443Nw1) this.S, c0426Ec, interfaceC0555Fi1, (C7639sQ) obj, iE14);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                int iE15 = Gf3.e(this.R | 1);
                C8983xR c8983xR = (C8983xR) this.T;
                InterfaceC0035Ai0 interfaceC0035Ai7 = (InterfaceC0035Ai0) this.Q;
                AbstractC5312ji3.a((C8715wR) this.S, c8983xR, interfaceC0035Ai7, (C7639sQ) obj, iE15);
                return UG2.a;
            case 16:
                ((Number) obj2).intValue();
                int iE16 = Gf3.e(this.R | 1);
                PT pt = (PT) this.S;
                JN jn2 = (JN) ((InterfaceC0659Gi0) this.Q);
                AbstractC3104bU.a(pt, (InterfaceC3170bi1) this.T, jn2, (C7639sQ) obj, iE16);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                int iE17 = Gf3.e(this.R | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.S;
                JN jn3 = (JN) ((InterfaceC0555Fi0) this.Q);
                AbstractC7404rY0.b(interfaceC3170bi1, (C4901iA2) this.T, jn3, (C7639sQ) obj, iE17);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                int iE18 = Gf3.e(this.R | 1);
                GY gy = (GY) this.T;
                InterfaceC0035Ai0 interfaceC0035Ai8 = (InterfaceC0035Ai0) this.Q;
                N80.b((View) this.S, gy, interfaceC0035Ai8, (C7639sQ) obj, iE18);
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                int iE19 = Gf3.e(this.R | 1);
                C8124uD0 c8124uD0 = (C8124uD0) this.S;
                C8637w8 c8637w9 = (C8637w8) ((InterfaceC0035Ai0) this.T);
                AbstractC8368v73.c(c8124uD0, (InterfaceC0035Ai0) this.Q, c8637w9, (C7639sQ) obj, iE19);
                return UG2.a;
            case 20:
                ((Number) obj2).intValue();
                int iE20 = Gf3.e(this.R | 1);
                Set set = (Set) this.S;
                C2602Za0 c2602Za0 = (C2602Za0) ((InterfaceC0139Bi0) this.T);
                F73.a(set, (InterfaceC0035Ai0) this.Q, c2602Za0, (C7639sQ) obj, iE20);
                return UG2.a;
            case 21:
                ((Number) obj2).intValue();
                int iE21 = Gf3.e(this.R | 1);
                InterfaceC3170bi1 interfaceC3170bi2 = (InterfaceC3170bi1) this.Q;
                AbstractC7420rb3.f((List) this.S, (InterfaceC0139Bi0) this.T, interfaceC3170bi2, (C7639sQ) obj, iE21);
                return UG2.a;
            case 22:
                ((Number) obj2).intValue();
                int iE22 = Gf3.e(this.R | 1);
                C7328rF0 c7328rF0 = (C7328rF0) this.T;
                String str3 = (String) this.Q;
                Dg3.c((NM) this.S, c7328rF0, str3, (C7639sQ) obj, iE22);
                return UG2.a;
            case 23:
                ((Number) obj2).intValue();
                int iE23 = Gf3.e(this.R | 1);
                MZ0 mz0 = (MZ0) ((InterfaceC0035Ai0) this.Q);
                C2397Xb c2397Xb = (C2397Xb) ((InterfaceC0035Ai0) this.T);
                Dg3.d((S72) this.S, mz0, c2397Xb, (C7639sQ) obj, iE23);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                int iE24 = Gf3.e(this.R | 1);
                BK0 bk0 = (BK0) this.S;
                JN jn4 = (JN) ((InterfaceC0555Fi0) this.Q);
                bk0.e(this.T, jn4, (C7639sQ) obj, iE24);
                return UG2.a;
            case 25:
                ((Number) obj2).intValue();
                int iE25 = Gf3.e(this.R | 1);
                XM0 xm0 = (XM0) this.T;
                String str4 = (String) this.Q;
                AbstractC7986th3.a((WM0) this.S, xm0, str4, (C7639sQ) obj, iE25);
                return UG2.a;
            case 26:
                ((Number) obj2).intValue();
                int iE26 = Gf3.e(this.R | 1);
                EnumC3077bN0 enumC3077bN0 = (EnumC3077bN0) this.T;
                C3594dI2 c3594dI2 = (C3594dI2) ((InterfaceC0035Ai0) this.Q);
                AbstractC8522vh3.a(enumC3077bN0, (InterfaceC6289nN0) this.S, c3594dI2, (C7639sQ) obj, iE26);
                return UG2.a;
            case 27:
                ((Number) obj2).intValue();
                int iE27 = Gf3.e(this.R | 1);
                C4595h3 c4595h3 = (C4595h3) ((InterfaceC0035Ai0) this.Q);
                C7988ti0 c7988ti0 = (C7988ti0) ((InterfaceC0035Ai0) this.T);
                Th3.e((ED0) this.S, c4595h3, c7988ti0, (C7639sQ) obj, iE27);
                return UG2.a;
            case 28:
                ((Number) obj2).intValue();
                int iE28 = Gf3.e(this.R | 1);
                C3632dS0 c3632dS0 = (C3632dS0) this.S;
                S8 s8 = (S8) ((InterfaceC0555Fi0) this.T);
                AbstractC0762Hi.d(c3632dS0, (InterfaceC0035Ai0) this.Q, s8, (C7639sQ) obj, iE28);
                return UG2.a;
            default:
                ((Number) obj2).intValue();
                int iE29 = Gf3.e(this.R | 1);
                C5625ku c5625ku = (C5625ku) this.S;
                C7081qK0 c7081qK0 = (C7081qK0) ((InterfaceC0139Bi0) this.T);
                AbstractC5257jX0.f(c5625ku, (InterfaceC0035Ai0) this.Q, c7081qK0, (C7639sQ) obj, iE29);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(DV0 dv0, DV0 dv1, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = 6;
        this.Q = dv0;
        this.S = dv1;
        this.T = interfaceC3170bi1;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0347Di0 interfaceC0347Di0, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.Q = interfaceC0035Ai0;
        this.T = interfaceC0347Di0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, Object obj2, InterfaceC0347Di0 interfaceC0347Di0, int i, int i2) {
        super(2);
        this.P = i2;
        this.T = obj;
        this.S = obj2;
        this.Q = interfaceC0347Di0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.T = obj2;
        this.Q = obj3;
        this.R = i;
    }
}
