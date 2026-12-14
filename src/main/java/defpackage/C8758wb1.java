package defpackage;

/* JADX INFO: renamed from: wb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8758wb1 extends N03 {
    public final String d;

    public C8758wb1(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8758wb1) && AbstractC2894ag3.b(this.d, ((C8758wb1) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("OtherTool(tool="), this.d, ")");
    }
}
