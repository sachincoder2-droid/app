package defpackage;

/* JADX INFO: renamed from: xn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9082xn1 {
    public static final C9082xn1 a = new C9082xn1();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(InterfaceC7062qF1 interfaceC7062qF1, InterfaceC8401vF1 interfaceC8401vF1, InterfaceC4174fU interfaceC4174fU) {
        C8814wn1 c8814wn1;
        if (interfaceC4174fU instanceof C8814wn1) {
            c8814wn1 = (C8814wn1) interfaceC4174fU;
            int i = c8814wn1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8814wn1.T = i - Integer.MIN_VALUE;
            } else {
                c8814wn1 = new C8814wn1(this, interfaceC4174fU);
            }
        } else {
            c8814wn1 = new C8814wn1(this, interfaceC4174fU);
        }
        Object obj = c8814wn1.R;
        int i2 = c8814wn1.T;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        InterfaceC7062qF1 rf0 = new RF0(interfaceC7062qF1, 5);
        c8814wn1.T = 1;
        interfaceC8401vF1.j(rf0, c8814wn1);
    }
}
