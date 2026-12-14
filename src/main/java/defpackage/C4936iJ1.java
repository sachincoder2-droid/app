package defpackage;

/* JADX INFO: renamed from: iJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4936iJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4936iJ1(long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4936iJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4936iJ1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        C0464El1 c0464El1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(3000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        synchronized (C7345rJ1.e) {
            RA0 ra0 = C7345rJ1.f;
            str = (ra0 == null || (c0464El1 = (C0464El1) ra0.P) == null) ? null : c0464El1.b;
        }
        C7345rJ1 c7345rJ1 = C7345rJ1.a;
        long jF = C7345rJ1.f(false);
        long j = this.T;
        if (str == null) {
            str = "none";
        }
        StringBuilder sbA = AbstractC2868ab2.a(jF, "TTS-LOCAL unloaded +3s rss_mb=", " before_mb=");
        sbA.append(j);
        sbA.append(" loaded=");
        sbA.append(str);
        C7345rJ1.g(sbA.toString());
        return UG2.a;
    }
}
