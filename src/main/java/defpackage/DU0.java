package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class DU0 extends AbstractC5212jM implements Iterator, TE0 {
    public final /* synthetic */ int S;

    public DU0(FU0 fu0, int i) {
        this.S = i;
        this.R = fu0;
        this.P = -1;
        this.Q = fu0.V;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.S) {
            case 0:
                b();
                int i = this.O;
                FU0 fu0 = (FU0) this.R;
                if (i >= fu0.T) {
                    throw new NoSuchElementException();
                }
                this.O = i + 1;
                this.P = i;
                EU0 eu0 = new EU0(fu0, i);
                e();
                return eu0;
            case 1:
                b();
                int i2 = this.O;
                FU0 fu1 = (FU0) this.R;
                if (i2 >= fu1.T) {
                    throw new NoSuchElementException();
                }
                this.O = i2 + 1;
                this.P = i2;
                Object obj = fu1.O[i2];
                e();
                return obj;
            default:
                b();
                int i3 = this.O;
                FU0 fu2 = (FU0) this.R;
                if (i3 >= fu2.T) {
                    throw new NoSuchElementException();
                }
                this.O = i3 + 1;
                this.P = i3;
                Object obj2 = fu2.P[i3];
                e();
                return obj2;
        }
    }
}
