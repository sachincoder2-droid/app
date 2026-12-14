package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class MB1 extends AbstractC8597w0 implements NB1 {
    public static final MB1 R;
    public final Object O;
    public final Object P;
    public final BB1 Q;

    static {
        Ki3 ki3 = Ki3.T;
        R = new MB1(ki3, ki3, BB1.Q);
    }

    public MB1(Object obj, Object obj2, BB1 bb1) {
        this.O = obj;
        this.P = obj2;
        this.Q = bb1;
    }

    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Q.containsKey(obj);
    }

    @Override // defpackage.J
    public final int d() {
        BB1 bb1 = this.Q;
        bb1.getClass();
        return bb1.P;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1083Kk0(this.O, this.Q);
    }
}
