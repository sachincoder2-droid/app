package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class YB0 extends TB0 {
    public final int O;
    public final int P;
    public boolean Q;
    public int R;

    public YB0(int i, int i2, int i3) {
        this.O = i3;
        this.P = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.Q = z;
        this.R = z ? i : i2;
    }

    @Override // defpackage.TB0
    public final int a() {
        int i = this.R;
        if (i != this.P) {
            this.R = this.O + i;
        } else {
            if (!this.Q) {
                throw new NoSuchElementException();
            }
            this.Q = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q;
    }
}
