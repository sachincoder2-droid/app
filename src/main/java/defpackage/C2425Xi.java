package defpackage;

/* JADX INFO: renamed from: Xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2425Xi {
    public final Object a;

    public /* synthetic */ C2425Xi(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2425Xi) {
            return AbstractC2894ag3.b(this.a, ((C2425Xi) obj).a);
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
        return "AsyncTypefaceResult(result=" + this.a + ')';
    }
}
