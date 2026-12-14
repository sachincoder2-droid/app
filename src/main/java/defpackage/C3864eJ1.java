package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;

/* JADX INFO: renamed from: eJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3864eJ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ S60 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3864eJ1(S60 s60, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = s60;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3864eJ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3864eJ1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        RA0 ra0;
        Object nu1;
        Gg3.i(obj);
        C7345rJ1 c7345rJ1 = C7345rJ1.a;
        S60 s60 = this.S;
        synchronized (C7345rJ1.e) {
            ra0 = C7345rJ1.f;
        }
        if (ra0 != null) {
            if (AbstractC2894ag3.b((String) ra0.Q, s60.d())) {
                return C2794aJ1.a;
            }
            C7345rJ1.i("another pack");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            nu1 = AbstractC0984Jl1.c(s60);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = new C0568Fl1(new C1627Pq1(thA.getClass().getSimpleName()));
        }
        InterfaceC0776Hl1 interfaceC0776Hl1 = (InterfaceC0776Hl1) nu1;
        if (!(interfaceC0776Hl1 instanceof C0672Gl1)) {
            if (!(interfaceC0776Hl1 instanceof C0568Fl1)) {
                throw new C6288nN();
            }
            String strB = s60.b();
            C0568Fl1 c0568Fl1 = (C0568Fl1) interfaceC0776Hl1;
            String strB2 = c0568Fl1.a.b();
            String strP0 = AbstractC5868ln2.p0(160, c0568Fl1.a.c());
            StringBuilder sbN = AbstractC0094Ax.n("TTS-LOCAL load failed pack=", strB, " fault=", strB2, " ");
            sbN.append(strP0);
            C7345rJ1.g(sbN.toString());
            return new ZI1(c0568Fl1.a);
        }
        synchronized (C7345rJ1.e) {
            C7345rJ1.f = new RA0(((C0672Gl1) interfaceC0776Hl1).a, s60.d(), false, 14);
        }
        C7345rJ1.k = System.currentTimeMillis() - jCurrentTimeMillis;
        String strB3 = s60.b();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jF = C7345rJ1.f(false);
        long jF2 = C7345rJ1.f(true);
        String strNativeInfo = PocketTtsNative.nativeInfo(((C0672Gl1) interfaceC0776Hl1).a.a);
        if (strNativeInfo == null) {
            strNativeInfo = "";
        }
        StringBuilder sbM = AbstractC0094Ax.m("TTS-LOCAL loaded pack=", strB3, " ms=", jCurrentTimeMillis2);
        PU1.h(sbM, " rss_mb=", jF, " peak_mb=");
        sbM.append(jF2);
        sbM.append(" ");
        sbM.append(strNativeInfo);
        C7345rJ1.g(sbM.toString());
        C7345rJ1.c(20000L);
        return C2794aJ1.a;
    }
}
