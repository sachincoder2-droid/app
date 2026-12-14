package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class QY extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QY(int i, int i2, Serializable serializable, Object obj, Object obj2) {
        super(1);
        this.P = i2;
        this.R = obj;
        this.S = obj2;
        this.Q = i;
        this.T = serializable;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                if (obj == ((RY) this.R)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself".toString());
                }
                if (obj instanceof InterfaceC4258fm2) {
                    int i = ((C3033bC0) this.S).a - this.Q;
                    C2431Xj1 c2431Xj1 = (C2431Xj1) this.T;
                    int iC = c2431Xj1.c(obj);
                    c2431Xj1.f(Math.min(i, iC >= 0 ? c2431Xj1.c[iC] : Reader.READ_DONE), obj);
                }
                return UG2.a;
            case 1:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                C4548gs0 c4548gs0 = (C4548gs0) this.S;
                int i2 = c4548gs0.c;
                HA2 ha2 = (HA2) c4548gs0.e.a();
                GA2 ga2 = ha2 != null ? ha2.a : null;
                boolean z = ((InterfaceC3145bd1) this.R).getLayoutDirection() == EnumC8144uI0.P;
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) this.T;
                C6298nP1 c6298nP1B = AbstractC7148qa3.b((InterfaceC3145bd1) this.R, i2, c4548gs0.d, ga2, z, abstractC4380gE1.O);
                EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.P;
                int i3 = abstractC4380gE1.O;
                C4365gA2 c4365gA2 = c4548gs0.b;
                c4365gA2.b(enumC1855Rv1, c6298nP1B, this.Q, i3);
                AbstractC4112fE1.f(abstractC4112fE1, abstractC4380gE1, Math.round(-c4365gA2.a.h()), 0);
                return UG2.a;
            case 2:
                InterfaceC0790Hp interfaceC0790Hp = (InterfaceC0790Hp) obj;
                boolean zO = I2.o((C0751Hf0) this.R, (C0751Hf0) this.S, this.Q, (A1) ((InterfaceC0139Bi0) this.T));
                Boolean boolValueOf = Boolean.valueOf(zO);
                if (zO || !interfaceC0790Hp.a()) {
                    return boolValueOf;
                }
                return null;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                C9114xv1 c9114xv1 = (C9114xv1) this.R;
                if (c9114xv1.a < 0) {
                    c9114xv1.a = jLongValue;
                }
                long j = c9114xv1.b;
                if (j < 0 || jLongValue - j >= (((long) this.Q) * 1000000) - 500000) {
                    c9114xv1.b = jLongValue;
                    long j2 = c9114xv1.a;
                    int i4 = ((EnumC0400Dv1) this.T).P;
                    ((C8054ty1) this.S).i(i4 <= 0 ? 0.0f : (((jLongValue - j2) / 1000000) % ((long) i4)) / i4);
                }
                return UG2.a;
            case 4:
                AbstractC4112fE1 abstractC4112fE2 = (AbstractC4112fE1) obj;
                AbstractC4380gE1[] abstractC4380gE1Arr = (AbstractC4380gE1[]) this.R;
                int length = abstractC4380gE1Arr.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    AbstractC4380gE1 abstractC4380gE2 = abstractC4380gE1Arr[i5];
                    int i7 = i6 + 1;
                    Object objI = abstractC4380gE2.i();
                    ZW1 zw1 = objI instanceof ZW1 ? (ZW1) objI : null;
                    C3118bX1 c3118bX1 = (C3118bX1) this.S;
                    c3118bX1.getClass();
                    AbstractC6726p03 abstractC6726p03 = zw1 != null ? zw1.c : null;
                    int i8 = this.Q;
                    AbstractC4112fE1.d(abstractC4112fE2, abstractC4380gE2, ((int[]) this.T)[i6], abstractC6726p03 != null ? abstractC6726p03.a(i8 - abstractC4380gE2.P, EnumC8144uI0.O) : c3118bX1.b.a(0, i8 - abstractC4380gE2.P));
                    i5++;
                    i6 = i7;
                }
                return UG2.a;
            case 5:
                InterfaceC0790Hp interfaceC0790Hp2 = (InterfaceC0790Hp) obj;
                boolean zX = AbstractC6086mc3.x(this.Q, (A1) ((InterfaceC0139Bi0) this.T), (C0751Hf0) this.R, (C6298nP1) this.S);
                Boolean boolValueOf2 = Boolean.valueOf(zX);
                if (zX || !interfaceC0790Hp2.a()) {
                    return boolValueOf2;
                }
                return null;
            default:
                AbstractC4112fE1 abstractC4112fE3 = (AbstractC4112fE1) obj;
                LK2 lk2 = (LK2) this.S;
                int i9 = lk2.c;
                HA2 ha3 = (HA2) lk2.e.a();
                GA2 ga3 = ha3 != null ? ha3.a : null;
                AbstractC4380gE1 abstractC4380gE3 = (AbstractC4380gE1) this.T;
                C6298nP1 c6298nP1B2 = AbstractC7148qa3.b((InterfaceC3145bd1) this.R, i9, lk2.d, ga3, false, abstractC4380gE3.O);
                EnumC1855Rv1 enumC1855Rv2 = EnumC1855Rv1.O;
                int i10 = abstractC4380gE3.P;
                C4365gA2 c4365gA3 = lk2.b;
                c4365gA3.b(enumC1855Rv2, c6298nP1B2, this.Q, i10);
                AbstractC4112fE1.f(abstractC4112fE3, abstractC4380gE3, 0, Math.round(-c4365gA3.a.h()));
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QY(C9114xv1 c9114xv1, int i, C8054ty1 c8054ty1, EnumC0400Dv1 enumC0400Dv1) {
        super(1);
        this.P = 3;
        this.R = c9114xv1;
        this.Q = i;
        this.S = c8054ty1;
        this.T = enumC0400Dv1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QY(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(1);
        this.P = i2;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = i;
    }
}
