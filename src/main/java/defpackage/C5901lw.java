package defpackage;

/* JADX INFO: renamed from: lw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5901lw extends Hf3 {
    public final String d;
    public final int e;

    public C5901lw(String str, int i) {
        this.d = str;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5901lw)) {
            return false;
        }
        C5901lw c5901lw = (C5901lw) obj;
        return AbstractC2894ag3.b(this.d, c5901lw.d) && this.e == c5901lw.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + (this.d.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaitIn(callId=");
        sb.append(this.d);
        sb.append(", etaSec=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
