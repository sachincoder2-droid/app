package defpackage;

/* JADX INFO: renamed from: Ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2125Ul {
    public final String a;
    public final String b;

    public C2125Ul(String str, String str2) {
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2125Ul)) {
            return false;
        }
        C2125Ul c2125Ul = (C2125Ul) obj;
        return this.a.equals(c2125Ul.a) && this.b.equals(c2125Ul.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.a);
        sb.append(", version=");
        return NK.h(sb, this.b, "}");
    }
}
