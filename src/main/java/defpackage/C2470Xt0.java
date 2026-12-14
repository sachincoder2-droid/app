package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Xt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2470Xt0 implements InterfaceC2574Yt0 {
    public final Map a;

    public C2470Xt0(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2470Xt0) && AbstractC2894ag3.b(this.a, ((C2470Xt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(all=" + this.a + ")";
    }
}
