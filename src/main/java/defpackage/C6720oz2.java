package defpackage;

/* JADX INFO: renamed from: oz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6720oz2 extends Q93 {
    public final int a;
    public final EnumC7256qz2 b;

    public C6720oz2(int i, EnumC7256qz2 enumC7256qz2) {
        this.a = i;
        this.b = enumC7256qz2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6720oz2)) {
            return false;
        }
        C6720oz2 c6720oz2 = (C6720oz2) obj;
        return this.a == c6720oz2.a && this.b == c6720oz2.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Exited(code=" + this.a + ", port=" + this.b + ")";
    }
}
