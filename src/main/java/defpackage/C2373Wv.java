package defpackage;

/* JADX INFO: renamed from: Wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2373Wv extends AbstractC2957aw {
    public final Object a;
    public final String b;
    public final int c;

    public C2373Wv(String str, int i, Object obj) {
        this.a = obj;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2373Wv)) {
            return false;
        }
        C2373Wv c2373Wv = (C2373Wv) obj;
        return AbstractC2894ag3.b(this.a, c2373Wv.a) && AbstractC2894ag3.b(this.b, c2373Wv.b) && this.c == c2373Wv.c;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Integer.hashCode(this.c) + AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendHeartbeat(to=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", seq=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
