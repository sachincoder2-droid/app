package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class W73 {
    public static int h(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((EnumC0635Gc0) it.next()).O;
        }
        return i;
    }

    public abstract boolean a(AbstractC8061u0 abstractC8061u0, C6990q0 c6990q0, C6990q0 c6990q1);

    public abstract boolean b(AbstractC8061u0 abstractC8061u0, Object obj, Object obj2);

    public abstract boolean c(AbstractC8061u0 abstractC8061u0, C7793t0 c7793t0, C7793t0 c7793t1);

    public abstract K73 d();

    public abstract String e();

    public abstract void f(C7793t0 c7793t0, C7793t0 c7793t1);

    public abstract void g(C7793t0 c7793t0, Thread thread);
}
