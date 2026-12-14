package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: b02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2977b02 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C2628Zg2 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ C3773dz1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2977b02(C2628Zg2 c2628Zg2, float f, float f2, C3773dz1 c3773dz1, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.P = c2628Zg2;
        this.Q = f;
        this.R = f2;
        this.S = c3773dz1;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long j;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        int iD = (int) C2088Ub2.d(interfaceC2990b30.d());
        int iB = (int) C2088Ub2.b(interfaceC2990b30.d());
        ZB0 zb0 = new ZB0(0, 8, 1);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
        YB0 it = zb0.iterator();
        while (it.Q) {
            int iA = it.a();
            C3773dz1 c3773dz1 = this.S;
            arrayList.add(new C4041ez1(((((((iA % 3) * 2) + 1) / 6.0f) * c3773dz1.b()) + c3773dz1.a) * iD, ((((((iA / 3) * 2) + 1) / 6.0f) * c3773dz1.a()) + c3773dz1.b) * iB));
        }
        C2628Zg2 c2628Zg2 = this.P;
        int size = c2628Zg2.size() - 1;
        int i = 0;
        while (i < size) {
            C4041ez1 c4041ez1 = (C4041ez1) arrayList.get(((Number) c2628Zg2.get(i)).intValue());
            int i2 = i + 1;
            C4041ez1 c4041ez2 = (C4041ez1) arrayList.get(((Number) c2628Zg2.get(i2)).intValue());
            C4506gi.a.a();
            interfaceC2990b30.y(C4506gi.c().k, R73.a(c4041ez1.a, c4041ez1.b), R73.a(c4041ez2.a, c4041ez2.b), this.Q, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            size = size;
            i = i2;
        }
        C1935Sp1 c1935Sp1 = (C1935Sp1) this.T.getValue();
        Integer num = (Integer) AbstractC6552oM.S(c2628Zg2);
        if (c1935Sp1 != null && num != null) {
            C4041ez1 c4041ez3 = (C4041ez1) arrayList.get(num.intValue());
            C4506gi.a.a();
            interfaceC2990b30.y(C8427vM.b(0.4f, C4506gi.c().k), R73.a(c4041ez3.a, c4041ez3.b), c1935Sp1.a, this.Q, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
        }
        for (int i3 = 0; i3 < 9; i3++) {
            C4041ez1 c4041ez4 = (C4041ez1) arrayList.get(i3);
            boolean zContains = c2628Zg2.contains(Integer.valueOf(i3));
            if (zContains) {
                C4506gi.a.a();
                interfaceC2990b30.G(C8427vM.b(0.18f, C4506gi.c().k), 2.4f * this.R, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(c4041ez4.a, c4041ez4.b), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
            }
            if (zContains) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().j;
            }
            interfaceC2990b30.G(j, this.R, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(c4041ez4.a, c4041ez4.b), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
        }
        return UG2.a;
    }
}
