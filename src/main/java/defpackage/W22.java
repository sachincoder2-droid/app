package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W22 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C7811t32 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W22(C7811t32 c7811t32, int i) {
        super(1);
        this.P = i;
        this.Q = c7811t32;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Q22 q22;
        Q22 q23;
        boolean z;
        switch (this.P) {
            case 0:
                return new P2(this.Q, 15);
            case 1:
                long jLongValue = ((Number) obj).longValue();
                C7811t32 c7811t32 = this.Q;
                if (c7811t32.a.a().a(jLongValue)) {
                    c7811t32.n();
                    c7811t32.p();
                }
                return UG2.a;
            case 2:
                long jLongValue2 = ((Number) obj).longValue();
                C7811t32 c7811t33 = this.Q;
                if (c7811t33.a.a().a(jLongValue2)) {
                    c7811t33.i();
                    c7811t33.m(null);
                }
                return UG2.a;
            case 3:
                long jLongValue3 = ((Number) obj).longValue();
                C7811t32 c7811t34 = this.Q;
                R22 r22E = c7811t34.e();
                if (r22E != null && (q23 = r22E.a) != null && jLongValue3 == q23.c) {
                    c7811t34.n.setValue(null);
                }
                R22 r22E2 = c7811t34.e();
                if (r22E2 != null && (q22 = r22E2.b) != null && jLongValue3 == q22.c) {
                    c7811t34.o.setValue(null);
                }
                if (c7811t34.a.a().a(jLongValue3)) {
                    c7811t34.p();
                }
                return UG2.a;
            case 4:
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj;
                C7811t32 c7811t35 = this.Q;
                c7811t35.k = interfaceC7876tI0;
                if (c7811t35.d() && c7811t35.e() != null) {
                    C1935Sp1 c1935Sp1 = interfaceC7876tI0 != null ? new C1935Sp1(interfaceC7876tI0.g(0L)) : null;
                    if (!AbstractC2894ag3.b(c7811t35.j, c1935Sp1)) {
                        c7811t35.j = c1935Sp1;
                        c7811t35.n();
                        c7811t35.p();
                    }
                }
                return UG2.a;
            case 5:
                EnumC0647Gf0 enumC0647Gf0 = (EnumC0647Gf0) obj;
                boolean zA = enumC0647Gf0.a();
                C7811t32 c7811t36 = this.Q;
                if (!zA && c7811t36.d()) {
                    c7811t36.i();
                }
                c7811t36.i.setValue(Boolean.valueOf(enumC0647Gf0.a()));
                return UG2.a;
            case 6:
                this.Q.l(((Boolean) obj).booleanValue());
                return UG2.a;
            case 7:
                if (AbstractC5927m13.a.B(((C7596sF0) obj).a) == 17) {
                    this.Q.b();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                this.Q.m((R22) obj);
                return UG2.a;
        }
    }
}
