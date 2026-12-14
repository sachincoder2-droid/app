package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B50 implements A50 {
    public final int O;
    public int P = -1;
    public int Q = -1;

    public B50(int i) {
        this.O = i;
    }

    @Override // defpackage.A50
    public final Object a() {
        return this;
    }

    @Override // defpackage.A50
    public final boolean b(CharSequence charSequence, int i, int i2, C4389gG2 c4389gG2) {
        int i3 = this.O;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.P = i;
        this.Q = i2;
        return false;
    }
}
