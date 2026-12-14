package defpackage;

/* JADX INFO: renamed from: Re, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1785Re {
    public final String a;

    public C1785Re(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1785Re) && AbstractC2894ag3.b(this.a, ((C1785Re) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotApk(path="), this.a, ")");
    }
}
