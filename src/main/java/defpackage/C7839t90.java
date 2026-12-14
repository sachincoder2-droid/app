package defpackage;

/* JADX INFO: renamed from: t90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7839t90 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C6170mw0 b;
    public final /* synthetic */ C5766lQ1 c;
    public final /* synthetic */ HK1 d;

    public /* synthetic */ C7839t90(C6170mw0 c6170mw0, C7526s00 c7526s00, C5766lQ1 c5766lQ1, HK1 hk1, int i) {
        this.a = i;
        this.b = c6170mw0;
        this.c = c5766lQ1;
        this.d = hk1;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        HK1 hk1 = this.d;
        C5766lQ1 c5766lQ1 = this.c;
        C6170mw0 c6170mw0 = this.b;
        switch (this.a) {
            case 0:
                c6170mw0.C();
                try {
                    C6014mL1 c6014mL1 = (C6014mL1) c5766lQ1.O;
                    if (c6014mL1 != null) {
                        c6014mL1.d(hk1, c6170mw0);
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                c6170mw0.C();
                try {
                    C6014mL1 c6014mL2 = (C6014mL1) c5766lQ1.O;
                    if (c6014mL2 != null) {
                        c6014mL2.d(hk1, c6170mw0);
                    }
                } catch (Throwable unused2) {
                    return;
                }
                break;
        }
    }
}
