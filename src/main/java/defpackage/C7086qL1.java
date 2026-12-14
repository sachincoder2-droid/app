package defpackage;

import android.os.Handler;

/* JADX INFO: renamed from: qL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7086qL1 implements InterfaceC6289nN0 {
    public static final C7086qL1 W = new C7086qL1();
    public int O;
    public int P;
    public Handler S;
    public boolean Q = true;
    public boolean R = true;
    public final C6825pN0 T = new C6825pN0(this);
    public final RunnableC1963Sw1 U = new RunnableC1963Sw1(this, 2);
    public final RF0 V = new RF0(this, 7);

    public final void c() {
        int i = this.P + 1;
        this.P = i;
        if (i == 1) {
            if (!this.Q) {
                this.S.removeCallbacks(this.U);
            } else {
                this.T.d(EnumC3077bN0.ON_RESUME);
                this.Q = false;
            }
        }
    }

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return this.T;
    }
}
