package defpackage;

/* JADX INFO: renamed from: Sm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1924Sm2 {
    public final String a;
    public final EnumC2132Um2 b;

    public C1924Sm2(String str, EnumC2132Um2 enumC2132Um2) {
        this.a = str;
        this.b = enumC2132Um2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1924Sm2)) {
            return false;
        }
        C1924Sm2 c1924Sm2 = (C1924Sm2) obj;
        return AbstractC2894ag3.b(this.a, c1924Sm2.a) && this.b == c1924Sm2.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Filled(text=" + this.a + ", theme=" + this.b + ")";
    }
}
