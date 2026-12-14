package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K60 implements M60 {
    public final Object a;

    public K60(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K60) && AbstractC2894ag3.b(this.a, ((K60) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Done(value=" + this.a + ")";
    }
}
