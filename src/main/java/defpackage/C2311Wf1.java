package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: Wf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2311Wf1 extends AbstractC4839hy {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2311Wf1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.AbstractC4839hy
    public final void b(InterfaceC5909ly interfaceC5909ly) {
        switch (this.a) {
            case 0:
                C2415Xf1 c2415Xf1 = (C2415Xf1) this.b;
                synchronized (c2415Xf1.O) {
                    try {
                        if (c2415Xf1.S) {
                            return;
                        }
                        c2415Xf1.W.put(interfaceC5909ly.d(), new C6177my(interfaceC5909ly));
                        c2415Xf1.i();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                Iterator it = ((C7894tM2) this.b).O.iterator();
                while (it.hasNext()) {
                    C6750p52 c6750p52 = ((NI2) it.next()).l;
                    Iterator it2 = c6750p52.f.e.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC4839hy) it2.next()).b(new N7(interfaceC5909ly, -1L, c6750p52.f.g));
                    }
                }
                return;
        }
    }
}
