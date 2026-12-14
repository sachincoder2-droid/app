package defpackage;

/* JADX INFO: renamed from: gZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4464gZ1 extends AbstractC6647oh3 {
    public final String a;

    public C4464gZ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4464gZ1) && AbstractC2894ag3.b(this.a, ((C4464gZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unknown(raw="), this.a, ")");
    }
}
