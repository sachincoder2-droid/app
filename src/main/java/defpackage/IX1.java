package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class IX1 {
    public final Object a;
    public boolean b = true;
    public final MX1 c;

    public IX1(JX1 jx1, Object obj) {
        this.a = obj;
        Map map = (Map) jx1.a.get(obj);
        C8006tm1 c8006tm1 = new C8006tm1(jx1, 18);
        C7204qm2 c7204qm2 = NX1.a;
        this.c = new MX1(map, c8006tm1);
    }
}
