package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OD implements Iterable, TE0 {
    public final char O;
    public final char P;
    public final int Q = 1;

    public OD(char c, char c2) {
        this.O = c;
        this.P = (char) AbstractC3157bf3.e(c, c2, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new PD(this.O, this.P, this.Q);
    }
}
