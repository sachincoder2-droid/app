package defpackage;

/* JADX INFO: renamed from: gw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4563gw extends Hf3 {
    public final Object d;
    public final String e;
    public final String f;
    public final C6437nw g;
    public final KV1 h;

    public C4563gw(Object obj, String str, String str2, C6437nw c6437nw, KV1 kv1) {
        this.d = obj;
        this.e = str;
        this.f = str2;
        this.g = c6437nw;
        this.h = kv1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4563gw)) {
            return false;
        }
        C4563gw c4563gw = (C4563gw) obj;
        return AbstractC2894ag3.b(this.d, c4563gw.d) && AbstractC2894ag3.b(this.e, c4563gw.e) && AbstractC2894ag3.b(this.f, c4563gw.f) && AbstractC2894ag3.b(this.g, c4563gw.g) && AbstractC2894ag3.b(this.h, c4563gw.h);
    }

    public final int hashCode() {
        Object obj = this.d;
        int iHashCode = (this.g.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.e, 31), this.f, 31)) * 31;
        KV1 kv1 = this.h;
        return iHashCode + (kv1 != null ? kv1.hashCode() : 0);
    }

    public final String toString() {
        return "InviteIn(from=" + this.d + ", callId=" + this.e + ", mode=" + this.f + ", peer=" + this.g + ", ring=" + this.h + ")";
    }
}
