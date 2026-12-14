package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class RJ0 {
    public final HX1 a;
    public final InterfaceC0035Ai0 b;
    public final LinkedHashMap c = new LinkedHashMap();

    public RJ0(HX1 hx1, C3480ct c3480ct) {
        this.a = hx1;
        this.b = c3480ct;
    }

    public final InterfaceC0555Fi0 a(int i, Object obj, Object obj2) {
        JN jn;
        LinkedHashMap linkedHashMap = this.c;
        QJ0 qj0 = (QJ0) linkedHashMap.get(obj);
        if (qj0 != null && qj0.c == i && AbstractC2894ag3.b(qj0.b, obj2)) {
            InterfaceC0555Fi0 interfaceC0555Fi0 = qj0.d;
            if (interfaceC0555Fi0 != null) {
                return interfaceC0555Fi0;
            }
            jn = new JN(new S8(14, qj0.e, qj0), true, 1403994769);
            qj0.d = jn;
        } else {
            QJ0 qj1 = new QJ0(this, i, obj, obj2);
            linkedHashMap.put(obj, qj1);
            InterfaceC0555Fi0 interfaceC0555Fi1 = qj1.d;
            if (interfaceC0555Fi1 != null) {
                return interfaceC0555Fi1;
            }
            jn = new JN(new S8(14, this, qj1), true, 1403994769);
            qj1.d = jn;
        }
        return jn;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        QJ0 qj0 = (QJ0) this.c.get(obj);
        if (qj0 != null) {
            return qj0.b;
        }
        SJ0 sj0 = (SJ0) this.b.a();
        int iB = sj0.b(obj);
        if (iB != -1) {
            return sj0.d(iB);
        }
        return null;
    }
}
