package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class QU extends N implements InterfaceC4978iU {
    static {
        Ki3 ki3 = Ki3.S;
    }

    public QU() {
        super(Ki3.S);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.N, defpackage.PU
    public final NU N(OU ou) {
        boolean z;
        if (!(ou instanceof O)) {
            if (Ki3.S == ou) {
                return this;
            }
            return null;
        }
        O o = (O) ou;
        OU ou2 = this.O;
        if (ou2 != o) {
            o.getClass();
            if (ou2 != null) {
                z = false;
            }
            if (!z) {
                return null;
            }
            o.getClass();
            throw null;
        }
        o.getClass();
        z = true;
        if (!z) {
            return null;
        }
        o.getClass();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    @Override // defpackage.N, defpackage.PU
    public final PU f0(OU ou) {
        boolean z;
        boolean z2 = ou instanceof O;
        O50 o50 = O50.O;
        if (z2) {
            O o = (O) ou;
            OU ou2 = this.O;
            if (ou2 != o) {
                o.getClass();
                if (ou2 != null) {
                    z = false;
                }
                if (z) {
                    o.getClass();
                    throw null;
                }
            } else {
                o.getClass();
            }
            z = true;
            if (z) {
                o.getClass();
                throw null;
            }
        } else if (Ki3.S == ou) {
            return o50;
        }
        return this;
    }

    public abstract void s0(PU pu, Runnable runnable);

    public void t0(PU pu, Runnable runnable) {
        s0(pu, runnable);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + WW.f(this);
    }

    public boolean u0() {
        return !(this instanceof LG2);
    }
}
