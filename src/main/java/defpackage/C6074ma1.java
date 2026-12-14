package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: ma1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6074ma1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6074ma1(C3937eb1 c3937eb1, C3816e8 c3816e8, boolean z, C1563Pa1 c1563Pa1, C2862aa1 c2862aa1, String str, String str2, List list) {
        super(1);
        this.S = c3937eb1;
        this.T = c3816e8;
        this.Q = z;
        this.U = c1563Pa1;
        this.R = c2862aa1;
        this.V = str;
        this.W = str2;
        this.X = list;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C4084f8 c4084f8 = (C4084f8) obj;
                C2862aa1 c2862aa1 = (C2862aa1) this.R;
                C5412k6 c5412k6 = c4084f8.a;
                return new C8217ua1((C3937eb1) this.S, c4084f8.g(), c4084f8, (C3816e8) this.T, c5412k6, this.Q, (C1563Pa1) this.U, c2862aa1, (String) this.V, (String) this.W, (List) this.X);
            default:
                C7526s00 c7526s00 = (C7526s00) obj;
                final C5766lQ1 c5766lQ1 = new C5766lQ1();
                final HK1 hk1D = new C8849ww0(1).d();
                C7575sA c7575sA = new C7575sA(1);
                c7575sA.e();
                c7575sA.f();
                final C6170mw0 c6170mw0C = c7575sA.c();
                C8849ww0 c8849ww0 = new C8849ww0(0);
                c8849ww0.b.p(C0091Aw0.P, 1);
                final C9653zw0 c9653zw0C = c8849ww0.c();
                boolean z = this.Q;
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
                if (z) {
                    final RunnableC6784pD runnableC6784pDB = C6014mL1.b((Context) this.S);
                    final K32 k32 = (K32) interfaceC0139Bi0;
                    final K32 k33 = (K32) ((InterfaceC0139Bi0) this.W);
                    final C5891lt1 c5891lt1 = (C5891lt1) ((InterfaceC0139Bi0) this.X);
                    final WK1 wk1 = (WK1) this.T;
                    final ExecutorService executorService = (ExecutorService) this.U;
                    final InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.V;
                    final Context context = (Context) this.S;
                    runnableC6784pDB.a(new Runnable() { // from class: F32
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = runnableC6784pDB;
                            C5766lQ1 c5766lQ2 = c5766lQ1;
                            HK1 hk1 = hk1D;
                            WK1 wk2 = wk1;
                            C6170mw0 c6170mw0 = c6170mw0C;
                            ExecutorService executorService2 = executorService;
                            C9653zw0 c9653zw0 = c9653zw0C;
                            InterfaceC6289nN0 interfaceC6289nN1 = interfaceC6289nN0;
                            InterfaceC0139Bi0 interfaceC0139Bi1 = k32;
                            InterfaceC0139Bi0 interfaceC0139Bi2 = c5891lt1;
                            try {
                                C6014mL1 c6014mL1 = (C6014mL1) interfaceFutureC7364rO0.get();
                                c5766lQ2.O = c6014mL1;
                                hk1.E(wk2.getSurfaceProvider());
                                c6170mw0.F(executorService2, new C7571s90((C5891lt1) interfaceC0139Bi2, 3));
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                linkedHashSet.add(new C4947iM0(0));
                                C7520rz c7520rz = new C7520rz();
                                c7520rz.a = linkedHashSet;
                                c6014mL1.d(hk1, c6170mw0, c9653zw0);
                                c6014mL1.a(interfaceC6289nN1, c7520rz, hk1, c6170mw0, c9653zw0);
                                interfaceC0139Bi1.k(c9653zw0);
                            } catch (Exception e) {
                                k33.k(AbstractC8765wc3.h(context, R.string.settings_safety_capture_camera_busy, new Object[0]));
                                File file = AbstractC3806e6.a;
                                String simpleName = e.getClass().getSimpleName();
                                String message = e.getMessage();
                                AbstractC7896tN0.l("SELFIE bind failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(120, message) : null);
                            }
                        }
                    }, AbstractC4986iW.i(context));
                }
                return new G32((K32) interfaceC0139Bi0, c6170mw0C, c7526s00, c5766lQ1, hk1D, c9653zw0C);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6074ma1(boolean z, Context context, WK1 wk1, ExecutorService executorService, InterfaceC6289nN0 interfaceC6289nN0, K32 k32, K32 k33, C5891lt1 c5891lt1) {
        super(1);
        this.Q = z;
        this.S = context;
        this.T = wk1;
        this.U = executorService;
        this.V = interfaceC6289nN0;
        this.R = k32;
        this.W = k33;
        this.X = c5891lt1;
    }
}
