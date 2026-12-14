package defpackage;

/* JADX INFO: renamed from: vz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8594vz1 extends AbstractC9398yz1 {
    public final String a;

    public C8594vz1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8594vz1) && AbstractC2894ag3.b(this.a, ((C8594vz1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Stopped(text="), this.a, ")");
    }
}
