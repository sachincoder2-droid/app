package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class LD {
    public static final KD b = new KD();
    public final Object a;

    public static final Object a(Object obj) {
        if (obj instanceof KD) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LD) {
            return AbstractC2894ag3.b(this.a, ((LD) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof JD) {
            return ((JD) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
