package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Vj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2223Vj1 extends JU0 implements WE0 {
    public final GB1 Q;
    public Object R;

    public C2223Vj1(GB1 gb1, Object obj, Object obj2) {
        super(obj, obj2);
        this.Q = gb1;
        this.R = obj2;
    }

    @Override // defpackage.JU0, java.util.Map.Entry
    public final Object getValue() {
        return this.R;
    }

    @Override // defpackage.JU0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.R;
        this.R = obj;
        EB1 eb1 = (EB1) this.Q.P;
        DB1 db1 = eb1.R;
        Object obj3 = this.O;
        if (db1.containsKey(obj3)) {
            boolean z = eb1.Q;
            if (!z) {
                db1.put(obj3, obj);
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                AbstractC7063qF2 abstractC7063qF2 = eb1.O[eb1.P];
                Object obj4 = abstractC7063qF2.O[abstractC7063qF2.Q];
                db1.put(obj3, obj);
                eb1.c(obj4 != null ? obj4.hashCode() : 0, db1.Q, obj4, 0);
            }
            eb1.U = db1.S;
        }
        return obj2;
    }
}
