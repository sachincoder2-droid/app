package defpackage;

/* JADX INFO: renamed from: Ko2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1101Ko2 extends L63 {
    public final String b;

    public C1101Ko2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1101Ko2) && AbstractC2894ag3.b(this.b, ((C1101Ko2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Personal(note="), this.b, ")");
    }
}
