package defpackage;

/* JADX INFO: renamed from: xS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8990xS2 extends AbstractC9258yS2 {
    public final String a;

    public C8990xS2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8990xS2) && AbstractC2894ag3.b(this.a, ((C8990xS2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreachable(reason="), this.a, ")");
    }
}
