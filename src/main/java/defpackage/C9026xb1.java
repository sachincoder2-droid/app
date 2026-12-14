package defpackage;

/* JADX INFO: renamed from: xb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9026xb1 extends N03 {
    public final String d;

    public C9026xb1(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9026xb1) && AbstractC2894ag3.b(this.d, ((C9026xb1) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Pinned(note="), this.d, ")");
    }
}
