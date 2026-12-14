package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VH0 extends Kg3 {
    public final int a;

    public VH0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VH0) {
            return this.a == ((VH0) obj).a && "stale".equals("stale");
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.a) * 31) + 109757337;
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Dropped(n="), this.a, ", why=stale)");
    }
}
