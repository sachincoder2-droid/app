package defpackage;

/* JADX INFO: renamed from: io1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5068io1 {
    public final String a;
    public final String b;

    public C5068io1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5068io1)) {
            return false;
        }
        C5068io1 c5068io1 = (C5068io1) obj;
        return AbstractC2894ag3.b(this.a, c5068io1.a) && AbstractC2894ag3.b(this.b, c5068io1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotesApp(pkg=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}
