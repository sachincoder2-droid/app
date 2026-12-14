package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class NU1 implements Serializable {
    public final Throwable O;

    public NU1(Throwable th) {
        this.O = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof NU1) {
            if (AbstractC2894ag3.b(this.O, ((NU1) obj).O)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.O + ')';
    }
}
