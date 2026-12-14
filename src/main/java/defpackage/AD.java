package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class AD extends AbstractC9463zD {
    public final InterfaceC0555Fi0 R;

    public AD(InterfaceC0555Fi0 interfaceC0555Fi0, PU pu, int i, int i2) {
        super(pu, i, i2);
        this.R = interfaceC0555Fi0;
    }

    @Override // defpackage.AbstractC9463zD
    public Object c(AL1 al1, InterfaceC4174fU interfaceC4174fU) {
        Object objJ = this.R.j(al1, interfaceC4174fU);
        return objJ == XU.O ? objJ : UG2.a;
    }

    @Override // defpackage.AbstractC9463zD
    public AbstractC9463zD d(PU pu, int i, int i2) {
        return new AD(this.R, pu, i, i2);
    }

    @Override // defpackage.AbstractC9463zD
    public final String toString() {
        return "block[" + this.R + "] -> " + super.toString();
    }
}
