package defpackage;

/* JADX INFO: renamed from: b70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3010b70 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4616h70 Q;
    public final /* synthetic */ B80 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3010b70(C4616h70 c4616h70, B80 b80, int i) {
        super(1);
        this.P = i;
        this.Q = c4616h70;
        this.R = b80;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC1262Md0 interfaceC1262Md0;
        InterfaceC1262Md0 interfaceC1262Md1;
        InterfaceC1262Md0 interfaceC1262Md2;
        InterfaceC1262Md0 interfaceC1262Md3;
        switch (this.P) {
            case 0:
                KE2 ke2 = (KE2) obj;
                Z60 z60 = Z60.O;
                Z60 z61 = Z60.P;
                if (ke2.b(z60, z61)) {
                    C2294Wb0 c2294Wb0 = this.Q.a.a;
                    return (c2294Wb0 == null || (interfaceC1262Md1 = c2294Wb0.b) == null) ? AbstractC3545d70.b : interfaceC1262Md1;
                }
                if (!ke2.b(z61, Z60.Q)) {
                    return AbstractC3545d70.b;
                }
                C2294Wb0 c2294Wb1 = this.R.a.a;
                return (c2294Wb1 == null || (interfaceC1262Md0 = c2294Wb1.b) == null) ? AbstractC3545d70.b : interfaceC1262Md0;
            case 1:
                int iOrdinal = ((Z60) obj).ordinal();
                float f = 1.0f;
                if (iOrdinal == 0) {
                    C2294Wb0 c2294Wb2 = this.Q.a.a;
                    if (c2294Wb2 != null) {
                        f = c2294Wb2.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    C2294Wb0 c2294Wb3 = this.R.a.a;
                    if (c2294Wb3 != null) {
                        f = c2294Wb3.a;
                    }
                }
                return Float.valueOf(f);
            case 2:
                KE2 ke3 = (KE2) obj;
                Z60 z62 = Z60.O;
                Z60 z63 = Z60.P;
                if (ke3.b(z62, z63)) {
                    C5530kY1 c5530kY1 = this.Q.a.d;
                    return (c5530kY1 == null || (interfaceC1262Md3 = c5530kY1.c) == null) ? AbstractC3545d70.b : interfaceC1262Md3;
                }
                if (!ke3.b(z63, Z60.Q)) {
                    return AbstractC3545d70.b;
                }
                C5530kY1 c5530kY2 = this.R.a.d;
                return (c5530kY2 == null || (interfaceC1262Md2 = c5530kY2.c) == null) ? AbstractC3545d70.b : interfaceC1262Md2;
            default:
                int iOrdinal2 = ((Z60) obj).ordinal();
                float f2 = 1.0f;
                if (iOrdinal2 == 0) {
                    C5530kY1 c5530kY3 = this.Q.a.d;
                    if (c5530kY3 != null) {
                        f2 = c5530kY3.a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C6288nN();
                    }
                    C5530kY1 c5530kY4 = this.R.a.d;
                    if (c5530kY4 != null) {
                        f2 = c5530kY4.a;
                    }
                }
                return Float.valueOf(f2);
        }
    }
}
