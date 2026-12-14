package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class OU1 implements Serializable {
    public final Object O;

    public static final Throwable a(Object obj) {
        if (obj instanceof NU1) {
            return ((NU1) obj).O;
        }
        return null;
    }

    public static final boolean b(Serializable serializable) {
        return serializable instanceof NU1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OU1) {
            return AbstractC2894ag3.b(this.O, ((OU1) obj).O);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.O;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.O;
        if (obj instanceof NU1) {
            return ((NU1) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
