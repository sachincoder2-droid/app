package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: u90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8107u90 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ WK1 R;
    public final /* synthetic */ ExecutorService S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC6289nN0 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8107u90(boolean z, Context context, WK1 wk1, ExecutorService executorService, int i, InterfaceC6289nN0 interfaceC6289nN0, I i2, C1 c1) {
        super(1);
        this.P = z;
        this.Q = context;
        this.R = wk1;
        this.S = executorService;
        this.T = i;
        this.U = interfaceC6289nN0;
        this.V = i2;
        this.W = c1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C7526s00 c7526s00 = (C7526s00) obj;
        final C5766lQ1 c5766lQ1 = new C5766lQ1();
        final HK1 hk1D = new C8849ww0(1).d();
        C7575sA c7575sA = new C7575sA(1);
        c7575sA.e();
        c7575sA.f();
        final C6170mw0 c6170mw0C = c7575sA.c();
        if (this.P) {
            final RunnableC6784pD runnableC6784pDB = C6014mL1.b(this.Q);
            final I i = (I) this.V;
            final C1 c1 = (C1) this.W;
            final WK1 wk1 = this.R;
            final ExecutorService executorService = this.S;
            final int i2 = this.T;
            final InterfaceC6289nN0 interfaceC6289nN0 = this.U;
            final Context context = this.Q;
            runnableC6784pDB.a(new Runnable() { // from class: r90
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = runnableC6784pDB;
                    C5766lQ1 c5766lQ2 = c5766lQ1;
                    HK1 hk1 = hk1D;
                    WK1 wk2 = wk1;
                    C6170mw0 c6170mw0 = c6170mw0C;
                    ExecutorService executorService2 = executorService;
                    InterfaceC6289nN0 interfaceC6289nN1 = interfaceC6289nN0;
                    InterfaceC0139Bi0 interfaceC0139Bi0 = c1;
                    try {
                        C6014mL1 c6014mL1 = (C6014mL1) interfaceFutureC7364rO0.get();
                        c5766lQ2.O = c6014mL1;
                        hk1.E(wk2.getSurfaceProvider());
                        c6170mw0.F(executorService2, new C7571s90((C1) interfaceC0139Bi0, 0));
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int i3 = i2;
                        Re3.f("The specified lens facing is invalid.", i3 != -1);
                        linkedHashSet.add(new C4947iM0(i3));
                        C7520rz c7520rz = new C7520rz();
                        c7520rz.a = linkedHashSet;
                        c6014mL1.d(hk1, c6170mw0);
                        c6014mL1.a(interfaceC6289nN1, c7520rz, hk1, c6170mw0);
                    } catch (Exception e) {
                        i.k(AbstractC8765wc3.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]));
                        File file = AbstractC3806e6.a;
                        String simpleName = e.getClass().getSimpleName();
                        String message = e.getMessage();
                        AbstractC7896tN0.l("FACE capture bind failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(120, message) : null);
                    }
                }
            }, AbstractC4986iW.i(context));
        }
        return new C7839t90(c6170mw0C, c7526s00, c5766lQ1, hk1D, 0);
    }
}
