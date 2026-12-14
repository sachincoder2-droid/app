package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class YG extends VD0 implements XG {
    public final ZG S;

    public YG(C5181jE0 c5181jE0) {
        this.S = c5181jE0;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 == null) {
            c5181jE0 = null;
        }
        ((C5181jE0) this.S).B(c5181jE0);
    }

    @Override // defpackage.XG
    public final boolean d(Throwable th) {
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 == null) {
            c5181jE0 = null;
        }
        return c5181jE0.K(th);
    }

    @Override // defpackage.XG
    public final SD0 getParent() {
        C5181jE0 c5181jE0 = this.R;
        if (c5181jE0 != null) {
            return c5181jE0;
        }
        return null;
    }
}
