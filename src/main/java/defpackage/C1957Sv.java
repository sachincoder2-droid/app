package defpackage;

/* JADX INFO: renamed from: Sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1957Sv extends AbstractC2957aw {
    public final Object a;

    public C1957Sv(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1957Sv) && AbstractC2894ag3.b(this.a, ((C1957Sv) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "ResolveTrust(device=" + this.a + ")";
    }
}
