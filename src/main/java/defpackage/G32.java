package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class G32 implements InterfaceC7258r00 {
    public final /* synthetic */ InterfaceC0139Bi0 a;
    public final /* synthetic */ C6170mw0 b;
    public final /* synthetic */ C5766lQ1 c;
    public final /* synthetic */ HK1 d;
    public final /* synthetic */ C9653zw0 e;

    public G32(K32 k32, C6170mw0 c6170mw0, C7526s00 c7526s00, C5766lQ1 c5766lQ1, HK1 hk1, C9653zw0 c9653zw0) {
        this.a = k32;
        this.b = c6170mw0;
        this.c = c5766lQ1;
        this.d = hk1;
        this.e = c9653zw0;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        this.a.k(null);
        C6170mw0 c6170mw0 = this.b;
        c6170mw0.C();
        try {
            C6014mL1 c6014mL1 = (C6014mL1) this.c.O;
            if (c6014mL1 != null) {
                c6014mL1.d(this.d, c6170mw0, this.e);
            }
        } catch (Throwable unused) {
        }
    }
}
