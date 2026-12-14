package defpackage;

/* JADX INFO: renamed from: Eq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0484Eq1 extends W73 {
    public final String a;

    public C0484Eq1(String str) {
        this.a = str;
    }

    @Override // defpackage.W73
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0484Eq1) && AbstractC2894ag3.b(this.a, ((C0484Eq1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Kept(text="), this.a, ")");
    }
}
