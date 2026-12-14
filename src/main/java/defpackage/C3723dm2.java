package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: dm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3723dm2 implements Map.Entry, WE0 {
    public final Object O;
    public Object P;
    public final /* synthetic */ C3990em2 Q;

    public C3723dm2(C3990em2 c3990em2) {
        this.Q = c3990em2;
        this.O = c3990em2.R.getKey();
        this.P = c3990em2.R.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C3990em2 c3990em2 = this.Q;
        if (c3990em2.O.a().d != c3990em2.Q) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.P;
        c3990em2.O.put(this.O, obj);
        this.P = obj;
        return obj2;
    }
}
