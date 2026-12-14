package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: zX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9545zX1 extends CX1 implements Iterator {
    public AX1 O;
    public AX1 P;
    public final /* synthetic */ int Q;

    public C9545zX1(AX1 ax1, AX1 ax2, int i) {
        this.Q = i;
        this.O = ax2;
        this.P = ax1;
    }

    @Override // defpackage.CX1
    public final void a(AX1 ax1) {
        AX1 ax1C = null;
        if (this.O == ax1 && ax1 == this.P) {
            this.P = null;
            this.O = null;
        }
        AX1 ax2 = this.O;
        if (ax2 == ax1) {
            this.O = b(ax2);
        }
        AX1 ax3 = this.P;
        if (ax3 == ax1) {
            AX1 ax4 = this.O;
            if (ax3 != ax4 && ax4 != null) {
                ax1C = c(ax3);
            }
            this.P = ax1C;
        }
    }

    public final AX1 b(AX1 ax1) {
        switch (this.Q) {
            case 0:
                return ax1.R;
            default:
                return ax1.Q;
        }
    }

    public final AX1 c(AX1 ax1) {
        switch (this.Q) {
            case 0:
                return ax1.Q;
            default:
                return ax1.R;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        AX1 ax1 = this.P;
        AX1 ax2 = this.O;
        this.P = (ax1 == ax2 || ax2 == null) ? null : c(ax1);
        return ax1;
    }
}
