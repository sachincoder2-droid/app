package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Yf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2518Yf0 implements InterfaceC2622Zf0 {
    public final List a;

    public C2518Yf0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2518Yf0) && AbstractC2894ag3.b(this.a, ((C2518Yf0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Several(options="), this.a, ")");
    }
}
