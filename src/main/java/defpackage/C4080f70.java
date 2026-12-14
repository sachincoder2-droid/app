package defpackage;

/* JADX INFO: renamed from: f70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4080f70 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4348g70 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4080f70(C4348g70 c4348g70, int i) {
        super(1);
        this.P = i;
        this.Q = c4348g70;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC1262Md0 interfaceC1262Md0;
        InterfaceC1262Md0 interfaceC1262Md1;
        switch (this.P) {
            case 0:
                KE2 ke2 = (KE2) obj;
                Z60 z60 = Z60.O;
                Z60 z61 = Z60.P;
                boolean zB = ke2.b(z60, z61);
                Object obj2 = null;
                C4348g70 c4348g70 = this.Q;
                if (zB) {
                    C8123uD c8123uD = c4348g70.f0.a.c;
                    if (c8123uD != null) {
                        obj2 = c8123uD.c;
                    }
                } else if (ke2.b(z61, Z60.Q)) {
                    C8123uD c8123uD2 = c4348g70.g0.a.c;
                    if (c8123uD2 != null) {
                        obj2 = c8123uD2.c;
                    }
                } else {
                    obj2 = AbstractC3545d70.d;
                }
                return obj2 == null ? AbstractC3545d70.d : obj2;
            default:
                KE2 ke3 = (KE2) obj;
                Z60 z62 = Z60.O;
                Z60 z63 = Z60.P;
                boolean zB2 = ke3.b(z62, z63);
                C4348g70 c4348g71 = this.Q;
                if (zB2) {
                    C0013Ac2 c0013Ac2 = c4348g71.f0.a.b;
                    return (c0013Ac2 == null || (interfaceC1262Md1 = c0013Ac2.b) == null) ? AbstractC3545d70.c : interfaceC1262Md1;
                }
                if (!ke3.b(z63, Z60.Q)) {
                    return AbstractC3545d70.c;
                }
                C0013Ac2 c0013Ac3 = c4348g71.g0.a.b;
                return (c0013Ac3 == null || (interfaceC1262Md0 = c0013Ac3.b) == null) ? AbstractC3545d70.c : interfaceC1262Md0;
        }
    }
}
