package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class D13 {
    public transient C4589h13 O;
    public transient C3785e13 P;

    public final Map a() {
        C3785e13 c3785e13 = this.P;
        if (c3785e13 != null) {
            return c3785e13;
        }
        F13 f13 = (F13) this;
        C3785e13 c3785e14 = new C3785e13(f13, f13.Q);
        this.P = c3785e14;
        return c3785e14;
    }

    public final Set b() {
        C4589h13 c4589h13 = this.O;
        if (c4589h13 != null) {
            return c4589h13;
        }
        F13 f13 = (F13) this;
        C4589h13 c4589h14 = new C4589h13(f13, (C4326g23) f13.Q);
        this.O = c4589h14;
        return c4589h14;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof D13) {
            return a().equals(((D13) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}
