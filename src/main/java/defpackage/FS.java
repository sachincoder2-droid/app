package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FS {
    public final String a;
    public final String b;

    public FS(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FS)) {
            return false;
        }
        FS fs = (FS) obj;
        return AbstractC2894ag3.b(this.a, fs.a) && AbstractC2894ag3.b(this.b, fs.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Contact(name=");
        sb.append(this.a);
        sb.append(", number=");
        return NK.h(sb, this.b, ")");
    }
}
