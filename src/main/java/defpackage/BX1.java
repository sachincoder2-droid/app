package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class BX1 extends CX1 implements Iterator {
    public AX1 O;
    public boolean P = true;
    public final /* synthetic */ DX1 Q;

    public BX1(DX1 dx1) {
        this.Q = dx1;
    }

    @Override // defpackage.CX1
    public final void a(AX1 ax1) {
        AX1 ax2 = this.O;
        if (ax1 == ax2) {
            AX1 ax3 = ax2.R;
            this.O = ax3;
            this.P = ax3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.P) {
            return this.Q.O != null;
        }
        AX1 ax1 = this.O;
        return (ax1 == null || ax1.Q == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.P) {
            this.P = false;
            this.O = this.Q.O;
        } else {
            AX1 ax1 = this.O;
            this.O = ax1 != null ? ax1.Q : null;
        }
        return this.O;
    }
}
