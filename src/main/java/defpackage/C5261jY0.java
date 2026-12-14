package defpackage;

/* JADX INFO: renamed from: jY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5261jY0 extends AbstractC6065mY0 {
    public final String a;
    public final String b;

    public C5261jY0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5261jY0)) {
            return false;
        }
        C5261jY0 c5261jY0 = (C5261jY0) obj;
        return AbstractC2894ag3.b(this.a, c5261jY0.a) && AbstractC2894ag3.b(this.b, c5261jY0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Matched(game=");
        sb.append(this.a);
        sb.append(", room=");
        return NK.h(sb, this.b, ")");
    }
}
