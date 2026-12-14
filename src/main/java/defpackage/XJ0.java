package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XJ0 implements InterfaceC2232Vl2 {
    public final int O;
    public final int P;
    public final C9126xy1 Q;
    public int R;

    public XJ0(int i, int i2, int i3) {
        this.O = i2;
        this.P = i3;
        int i4 = (i / i2) * i2;
        this.Q = T03.h(AbstractC9316yf3.o(Math.max(i4 - i3, 0), i4 + i2 + i3), H53.Y);
        this.R = i;
    }

    public final void c(int i) {
        if (i != this.R) {
            this.R = i;
            int i2 = this.O;
            int i3 = (i / i2) * i2;
            int i4 = this.P;
            this.Q.setValue(AbstractC9316yf3.o(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return (ZB0) this.Q.getValue();
    }
}
