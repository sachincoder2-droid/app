package defpackage;

/* JADX INFO: renamed from: ny2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6448ny2 extends J93 {
    public final String a;

    public C6448ny2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6448ny2) && AbstractC2894ag3.b(this.a, ((C6448ny2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(what="), this.a, ")");
    }
}
