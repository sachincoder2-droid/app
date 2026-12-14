package defpackage;

/* JADX INFO: renamed from: yU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9266yU2 {
    public final String a;
    public final String b;

    public C9266yU2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9266yU2)) {
            return false;
        }
        C9266yU2 c9266yU2 = (C9266yU2) obj;
        return AbstractC2894ag3.b(this.a, c9266yU2.a) && AbstractC2894ag3.b(this.b, c9266yU2.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pick(text=");
        sb.append(this.a);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
