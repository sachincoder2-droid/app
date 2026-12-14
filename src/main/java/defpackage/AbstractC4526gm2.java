package defpackage;

/* JADX INFO: renamed from: gm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4526gm2 implements InterfaceC4258fm2 {
    public final C3173bj O = new C3173bj(0);

    public final boolean c(int i) {
        return (i & this.O.get()) != 0;
    }

    public final void g(int i) {
        C3173bj c3173bj;
        int i2;
        do {
            c3173bj = this.O;
            i2 = c3173bj.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!c3173bj.compareAndSet(i2, i2 | i));
    }
}
