package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class F23 extends AbstractC6200n23 implements Set {
    public transient AbstractC9415z23 P;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC4505gh3.f(this);
    }
}
