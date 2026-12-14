package defpackage;

/* JADX INFO: renamed from: ge1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4488ge1 extends AbstractC4857i13 {
    public final String b;
    public final boolean c;

    public C4488ge1(String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4488ge1)) {
            return false;
        }
        C4488ge1 c4488ge1 = (C4488ge1) obj;
        return AbstractC2894ag3.b(this.b, c4488ge1.b) && this.c == c4488ge1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Block(reason=" + this.b + ", credential=" + this.c + ")";
    }
}
