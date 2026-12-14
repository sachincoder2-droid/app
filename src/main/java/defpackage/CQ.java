package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public abstract class CQ {
    public static final C7204qm2 a = new C7204qm2(C2921an.q0);
    public static final C7204qm2 b = new C7204qm2(C2921an.r0);
    public static final C7204qm2 c = new C7204qm2(C2921an.s0);
    public static final C7204qm2 d = new C7204qm2(C2921an.t0);
    public static final C7204qm2 e = new C7204qm2(BQ.U);
    public static final C7204qm2 f = new C7204qm2(BQ.Q);
    public static final C7204qm2 g = new C7204qm2(BQ.R);
    public static final C7204qm2 h = new C7204qm2(BQ.T);
    public static final C7204qm2 i = new C7204qm2(BQ.S);
    public static final C7204qm2 j = new C7204qm2(BQ.V);
    public static final C7204qm2 k = new C7204qm2(BQ.W);
    public static final C7204qm2 l = new C7204qm2(BQ.X);
    public static final C7204qm2 m = new C7204qm2(BQ.b0);
    public static final C7204qm2 n = new C7204qm2(BQ.a0);
    public static final C7204qm2 o = new C7204qm2(BQ.c0);
    public static final C7204qm2 p = new C7204qm2(BQ.d0);
    public static final C7204qm2 q = new C7204qm2(BQ.e0);
    public static final C7204qm2 r = new C7204qm2(BQ.f0);
    public static final C7204qm2 s = new C7204qm2(BQ.Y);
    public static final EQ t = AbstractC4242fi3.d(BQ.Z);

    public static final void a(InterfaceC1443Nw1 interfaceC1443Nw1, C0426Ec c0426Ec, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(874662829);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? c7639sQ.g(interfaceC1443Nw1) : c7639sQ.i(interfaceC1443Nw1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? c7639sQ.g(c0426Ec) : c7639sQ.i(c0426Ec) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C6608oa c6608oa = (C6608oa) interfaceC1443Nw1;
            JM1 jm1A = a.a(c6608oa.m5getAccessibilityManager());
            JM1 jm1A2 = b.a(c6608oa.getAutofill());
            JM1 jm1A3 = c.a(c6608oa.getAutofillTree());
            JM1 jm1A4 = d.a(c6608oa.m6getClipboardManager());
            JM1 jm1A5 = f.a(c6608oa.getDensity());
            JM1 jm1A6 = g.a(c6608oa.getFocusOwner());
            JM1 jm1A7 = h.a(c6608oa.getFontLoader());
            jm1A7.f = false;
            JM1 jm1A8 = i.a(c6608oa.getFontFamilyResolver());
            jm1A8.f = false;
            AbstractC4242fi3.b(new JM1[]{jm1A, jm1A2, jm1A3, jm1A4, jm1A5, jm1A6, jm1A7, jm1A8, j.a(c6608oa.getHapticFeedBack()), k.a(c6608oa.getInputModeManager()), l.a(c6608oa.getLayoutDirection()), m.a(c6608oa.getTextInputService()), n.a(c6608oa.getSoftwareKeyboardController()), o.a(c6608oa.getTextToolbar()), p.a(c0426Ec), q.a(c6608oa.getViewConfiguration()), r.a(c6608oa.getWindowInfo()), s.a(c6608oa.getPointerIconService()), e.a(c6608oa.getGraphicsContext())}, interfaceC0555Fi0, c7639sQ, ((i3 >> 3) & 112) | 8);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) interfaceC1443Nw1, (Object) c0426Ec, (Object) interfaceC0555Fi0, i2, 14);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
