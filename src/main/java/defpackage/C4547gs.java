package defpackage;

/* JADX INFO: renamed from: gs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4547gs extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2630Zh0 S;
    public final /* synthetic */ C4815hs T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4547gs(C2630Zh0 c2630Zh0, C4815hs c4815hs, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2630Zh0;
        this.T = c4815hs;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4547gs) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4547gs(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2422Xh0 c2422Xh0C;
        boolean zContains;
        Gg3.i(obj);
        C2630Zh0 c2630Zh0 = this.S;
        c2630Zh0.getClass();
        synchronized (C2630Zh0.h) {
            c2422Xh0C = c2630Zh0.c(false);
        }
        C4815hs c4815hs = this.T;
        c4815hs.getClass();
        c4815hs.l = c2422Xh0C.b;
        if (c4815hs.i != 1) {
            C2221Vj c2221Vj = c2422Xh0C.a;
            if (c2221Vj == null || !(true ^ AbstractC8011tn2.o(c2221Vj.a))) {
                c2221Vj = null;
            }
            X7 x7 = c4815hs.j;
            String str = x7 != null ? x7.b : null;
            if (c2221Vj == null) {
                if (str != null) {
                    c4815hs.f.k("AGENTIC brain free model " + str + " is not usable any more (" + c2422Xh0C.b + ") and none took its place");
                }
                c4815hs.j = null;
            } else if (AbstractC2894ag3.b(c2221Vj.a, str)) {
                c4815hs.k = Boolean.valueOf(c2221Vj.c);
            } else {
                synchronized (c4815hs) {
                    zContains = c4815hs.o.contains(c2221Vj.a);
                }
                if (!zContains || str == null) {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = c4815hs.f;
                    String str2 = c2221Vj.a;
                    if (str == null) {
                        str = "none";
                    }
                    interfaceC0139Bi0.k(AbstractC6079mb1.f("AGENTIC brain auto model=", str2, " was=", str, " - from the next round"));
                    c4815hs.j = (X7) c4815hs.c.j(c2221Vj.a, Boolean.TRUE);
                    c4815hs.k = Boolean.valueOf(c2221Vj.c);
                } else {
                    c4815hs.f.k(AbstractC6079mb1.f("AGENTIC brain keeping ", str, " - the list's pick ", c2221Vj.a, " failed in this session"));
                }
            }
        }
        return c2422Xh0C;
    }
}
