package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class EE0 extends BE0 {
    public final YN0 O = new YN0();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof EE0) && ((EE0) obj).O.equals(this.O));
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final void m(String str, BE0 be0) {
        if (be0 == null) {
            be0 = DE0.O;
        }
        this.O.put(str, be0);
    }

    public final void n(String str, Long l) {
        m(str, new GE0(l));
    }

    public final void o(String str, String str2) {
        m(str, str2 == null ? DE0.O : new GE0(str2));
    }

    @Override // defpackage.BE0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final EE0 d() {
        EE0 ee0 = new EE0();
        for (Map.Entry entry : (WN0) this.O.entrySet()) {
            ee0.m((String) entry.getKey(), ((BE0) entry.getValue()).d());
        }
        return ee0;
    }

    public final BE0 q(String str) {
        return (BE0) this.O.get(str);
    }
}
