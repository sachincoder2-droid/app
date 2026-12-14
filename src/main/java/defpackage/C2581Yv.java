package defpackage;

/* JADX INFO: renamed from: Yv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2581Yv extends AbstractC2957aw {
    public final Object a;
    public final String b;

    public C2581Yv(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2581Yv)) {
            return false;
        }
        C2581Yv c2581Yv = (C2581Yv) obj;
        return AbstractC2894ag3.b(this.a, c2581Yv.a) && AbstractC2894ag3.b(this.b, c2581Yv.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "SendRinging(to=" + this.a + ", callId=" + this.b + ")";
    }
}
