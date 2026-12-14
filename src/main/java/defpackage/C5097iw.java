package defpackage;

/* JADX INFO: renamed from: iw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5097iw extends Hf3 {
    public final String d;

    public C5097iw(String str) {
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5097iw) && AbstractC2894ag3.b(this.d, ((C5097iw) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("RingFailed(why="), this.d, ")");
    }
}
