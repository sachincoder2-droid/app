package defpackage;

/* JADX INFO: renamed from: vb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8490vb1 extends N03 {
    public final String d = "Normal (Maya Swift)";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8490vb1) && AbstractC2894ag3.b(this.d, ((C8490vb1) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotDefault(label="), this.d, ")");
    }
}
