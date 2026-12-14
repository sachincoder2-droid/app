package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L02 implements InterfaceC0139Bi0, InterfaceC1282Mi0, Serializable {
    public final Object O;

    public L02(C8266uk1 c8266uk1) {
        this.O = c8266uk1;
    }

    @Override // defpackage.InterfaceC1282Mi0
    public final int b() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L02)) {
            return false;
        }
        L02 l02 = (L02) obj;
        l02.getClass();
        return AbstractC2894ag3.b(this.O, l02.O) && C8266uk1.class.equals(C8266uk1.class);
    }

    public final int hashCode() {
        Object obj = this.O;
        return ((((((((((C8266uk1.class.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        ((C8266uk1) this.O).c((N02) obj);
        return UG2.a;
    }

    public final String toString() {
        DQ1.a.getClass();
        return EQ1.a(this);
    }
}
