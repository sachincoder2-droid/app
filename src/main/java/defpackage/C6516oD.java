package defpackage;

/* JADX INFO: renamed from: oD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6516oD {
    public final C6516oD a;
    public final C9126xy1 b;

    public C6516oD(C6516oD c6516oD) {
        C9082xn1 c9082xn1 = C9082xn1.a;
        this.a = c6516oD;
        this.b = T03.h(c9082xn1, H53.Y);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(InterfaceC1443Nw1 interfaceC1443Nw1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C4910iD c4910iD;
        if (interfaceC4174fU instanceof C4910iD) {
            c4910iD = (C4910iD) interfaceC4174fU;
            int i = c4910iD.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4910iD.T = i - Integer.MIN_VALUE;
            } else {
                c4910iD = new C4910iD(this, interfaceC4174fU);
            }
        } else {
            c4910iD = new C4910iD(this, interfaceC4174fU);
        }
        Object obj = c4910iD.R;
        int i2 = c4910iD.T;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        C6248nD c6248nD = new C6248nD(interfaceC0555Fi0, this, null);
        c4910iD.T = 1;
        AbstractC7865tF1.c(interfaceC1443Nw1, this.a, c6248nD, c4910iD);
    }
}
