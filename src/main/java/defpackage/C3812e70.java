package defpackage;

/* JADX INFO: renamed from: e70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3812e70 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4348g70 Q;
    public final /* synthetic */ long R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3812e70(C4348g70 c4348g70, long j, int i) {
        super(1);
        this.P = i;
        this.Q = c4348g70;
        this.R = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC0139Bi0 interfaceC0139Bi0;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        int iOrdinal;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        InterfaceC0139Bi0 interfaceC0139Bi3;
        switch (this.P) {
            case 0:
                C4348g70 c4348g70 = this.Q;
                c4348g70.getClass();
                int iOrdinal2 = ((Z60) obj).ordinal();
                long j = this.R;
                if (iOrdinal2 == 0) {
                    C8123uD c8123uD = c4348g70.f0.a.c;
                    if (c8123uD != null && (interfaceC0139Bi0 = c8123uD.b) != null) {
                        j = ((C3568dC0) interfaceC0139Bi0.k(new C3568dC0(j))).a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C6288nN();
                    }
                    C8123uD c8123uD2 = c4348g70.g0.a.c;
                    if (c8123uD2 != null && (interfaceC0139Bi1 = c8123uD2.b) != null) {
                        j = ((C3568dC0) interfaceC0139Bi1.k(new C3568dC0(j))).a;
                    }
                }
                return new C3568dC0(j);
            case 1:
                Z60 z60 = (Z60) obj;
                C4348g70 c4348g71 = this.Q;
                long jB = 0;
                if (c4348g71.k0 != null && c4348g71.Q0() != null && !AbstractC2894ag3.b(c4348g71.k0, c4348g71.Q0()) && (iOrdinal = z60.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    C8123uD c8123uD3 = c4348g71.g0.a.c;
                    if (c8123uD3 != null) {
                        long j2 = this.R;
                        long j3 = ((C3568dC0) c8123uD3.b.k(new C3568dC0(j2))).a;
                        X8 x8Q0 = c4348g71.Q0();
                        EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
                        jB = WB0.b(x8Q0.a(j2, j3, enumC8144uI0), c4348g71.k0.a(j2, j3, enumC8144uI0));
                    }
                }
                return new WB0(jB);
            default:
                Z60 z61 = (Z60) obj;
                C4348g70 c4348g72 = this.Q;
                C0013Ac2 c0013Ac2 = c4348g72.f0.a.b;
                long j4 = this.R;
                long j5 = 0;
                long j6 = (c0013Ac2 == null || (interfaceC0139Bi3 = c0013Ac2.a) == null) ? 0L : ((WB0) interfaceC0139Bi3.k(new C3568dC0(j4))).a;
                C0013Ac2 c0013Ac3 = c4348g72.g0.a.b;
                long j7 = (c0013Ac3 == null || (interfaceC0139Bi2 = c0013Ac3.a) == null) ? 0L : ((WB0) interfaceC0139Bi2.k(new C3568dC0(j4))).a;
                int iOrdinal3 = z61.ordinal();
                if (iOrdinal3 == 0) {
                    j5 = j6;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        throw new C6288nN();
                    }
                    j5 = j7;
                }
                return new WB0(j5);
        }
    }
}
